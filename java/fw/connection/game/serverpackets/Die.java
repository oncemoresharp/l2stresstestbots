package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.Appearing;
import fw.connection.game.clientpackets.RequestRestartPoint;
import fw.game.manager.BotThinkingManager;
import fw.game.model.L2Character;
import fw.game.model.L2Player;

public class Die extends L2GameServerPacket {

    private L2Character _char;

    @Override
    public void read() {
        int objId = readD();
        if (_char != null && _char.getObjectId() != objId) {
            while (_buf.hasRemaining()) {
                readC();
            }
            return;
        }

        _char = (L2Character) getClient().getGameEngine().getWorld().getObject(objId);
        if (_char == null)
            return;

        for (int i = 0; i < _buf.remaining(); i++) {
            _buf.get();
        }
    }

    @Override
    public void excecute() {
        if (_char == null || getPlayer() == null)
            return;

        if (_char.getObjectId() != getPlayer().getObjectId()) {
            return;
        }

//        System.out.println("I DIED! " + getPlayer().getName());
    }

}
