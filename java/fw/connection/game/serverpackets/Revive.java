package fw.connection.game.serverpackets;

import fw.game.manager.BotThinkingManager;
import fw.game.model.L2Player;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class Revive extends L2GameServerPacket {
    private int objId;
    @Override
    public void read() {
        objId = readD();
    }

    @Override
    public void excecute() {
        L2Player player = getPlayer();
        if (player != null && player.getObjectId() == objId) {
            player.setIsTeleporting(false);
            if (BotThinkingManager.getInstance().isDead(getPlayer())) {
                BotThinkingManager.getInstance().removeDeadPlayer(getPlayer());
            }
        }
    }
}
