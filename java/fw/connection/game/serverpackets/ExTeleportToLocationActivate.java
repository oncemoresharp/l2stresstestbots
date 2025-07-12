package fw.connection.game.serverpackets;

import fw.common.ThreadPoolManager;
import fw.connection.game.clientpackets.Appearing;
import fw.connection.game.clientpackets.ExAutoPlaySetting;
import fw.game.manager.BotThinkingManager;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class ExTeleportToLocationActivate extends L2GameServerPacket {

    @Override
    public void read() {

    }

    @Override
    public void excecute() {
        if (BotThinkingManager.getInstance().isDead(getPlayer()))
        {
            getPlayer().setLocationId(0);
            getPlayer().setResRequested(false);
            BotThinkingManager.getInstance().removeDeadPlayer(getPlayer());
            _log.info("Remove dead player: " + getPlayer());
        }
        getPlayer().setIsTeleporting(false);

        ThreadPoolManager.getInstance().scheduleGeneral(() ->
        {
            getClient().sendPacket(new Appearing(getPlayer()));
        }, 300L);
        ThreadPoolManager.getInstance().scheduleGeneral(() ->
        {
           getClient().sendPacket(new ExAutoPlaySetting(true));
        }, 500L);
    }
}
