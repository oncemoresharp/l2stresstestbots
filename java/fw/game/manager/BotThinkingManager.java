package fw.game.manager;

import fw.common.ThreadPoolManager;
import fw.connection.game.clientpackets.Appearing;
import fw.connection.game.clientpackets.ExAutoPlaySetting;
import fw.connection.game.clientpackets.MoveBackwardToLocation;
import fw.connection.game.clientpackets.RequestAutoSoulShot;
import fw.connection.game.clientpackets.RequestRestart;
import fw.connection.game.clientpackets.RequestRestartPoint;
import fw.connection.game.clientpackets.Say2;
import fw.connection.game.serverpackets.CreatureSay;
import fw.connection.game.serverpackets.ExAutoPlaySettings;
import fw.connection.game.serverpackets.Revive;
import fw.extensions.util.Location;
import fw.extensions.util.Rnd;
import fw.game.model.L2Player;
import fw.loginserver.serverpackets.PlayFail;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class BotThinkingManager {
    private static final Logger _log = Logger.getLogger(BotThinkingManager.class.getName());
    private static final Set<L2Player> PLAYERS = ConcurrentHashMap.newKeySet();
    private static final Set<L2Player> DEAD_PLAYERS = ConcurrentHashMap.newKeySet();
    private static final Map<Integer, Boolean> WORKING = new ConcurrentHashMap<>();

    private static final Location RUINS_MOVE_LOC = new Location(-42727, 119587, -3497);
    private static final Location NULL_LOC = new Location(0, 0, 0);


    private BotThinkingManager() {
        ThreadPoolManager.getInstance().scheduleGeneralAtFixedRate(this::runAutoTask, 333L, 333L);
    }

    public static BotThinkingManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void addPlayer(L2Player player) {
        if (player == null) {
            return;
        }
        PLAYERS.add(player);
    }

    public void removePlayer(L2Player player) {
        if (player == null) {
            return;
        }
        PLAYERS.remove(player);
    }

    public boolean isDead(L2Player player) {
        return DEAD_PLAYERS.contains(player);
    }

    private void runAutoTask() {
        for (L2Player player : PLAYERS) {
            ThreadPoolManager.getInstance().executeGeneral(() -> run(player));
        }
    }

    private void run(L2Player player) {
        if (WORKING.getOrDefault(player.getObjectId(), false)) {
            return;
        }

        if (isDead(player))
        {

            _log.info(player.getName() + " is dead.. waiting...");
            if (!player.isResRequested())
            {
                player.setResRequested(true);
                // after 15 sec of combat
                ThreadPoolManager.getInstance().scheduleGeneral(() -> player.sendPacket(new RequestRestartPoint()), 20_000L);
            }
            WORKING.put(player.getObjectId(), false);
            return;
        }

        WORKING.put(player.getObjectId(), true);

        try
        {
            int level = player.getLevel();
            // check level
            if (!isDead(player) && (level >= 0 && level < 99) && (!player.isTeleporting() && player.getLocationId() == 0))
            {
                player.setLocationId(69);
                player.sendPacket(new Say2(".random_tp69", 0));
                ThreadPoolManager.getInstance().scheduleGeneral(() ->
                {
                    player.getGameEngine().getGameConnection().sendPacket(new ExAutoPlaySetting(true), new ExAutoPlaySetting(true));
                    _log.info("Enabled auto play for " + player.getName() + " after teleport.");
                    player.setAutoPlayEnabled(true);
                }, 1500);
            }

            if (Rnd.get(50) == 5)
            {
                player.sendPacket(new MoveBackwardToLocation(player.getX() + Rnd.get(-50, 50), player.getY() + Rnd.get(-50, 50), player.getZ()));
            }

            if (!player.isAutoPlayEnabled())
            {
                // player.sendPacket(new Say2("Auto attack is off", 0));
                player.setAutoPlayEnabled(true);
                player.sendPacket(new ExAutoPlaySetting(true));
            }



//            if (player.getGameEngine().isReady() && player.getLocationId() != 0 && !player.isAutoPlayEnabled())
//            {
//                if (!player.areSkillsRequested())
//                {
//                    player.getGameEngine().sendRequestSkillList();
//                    player.setSkillsRequested(true);
//                }
//                player.sendPacket(new RequestAutoSoulShot(91930), new RequestAutoSoulShot(91927));
//                player.sendPacket(new ExAutoPlaySetting(true));
//                player.setAutoPlayEnabled(true);
//            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        WORKING.remove(player.getObjectId());
    }

    public void addDeadPlayer(L2Player player) {
        DEAD_PLAYERS.add(player);
    }

    public void removeDeadPlayer(L2Player player) {
        DEAD_PLAYERS.remove(player);
    }

    private static class SingletonHolder {
        protected static BotThinkingManager INSTANCE = new BotThinkingManager();
    }
}
