package fw.connection.game.serverpackets;

import fw.extensions.util.Location;
import fw.game.model.L2Character;
import fw.game.model.L2Object;

public class TargetSelected extends L2GameServerPacket {

    private int objectId, targetId;
    private Location loc;

    @Override
    public void read() {
        objectId = readD();
        targetId = readD();
        loc = new Location(readD(), readD(), readD());
        while (_buf.remaining() > 0) {
            _buf.get();
        }
    }

    @Override
    public void excecute() {

    }

}
