package fw.connection.game.clientpackets;

import fw.game.StressTestBot;

public class ProtocolVersion extends L2GameClientPacket {

    public static final int PROTOCOL_VERSION_TARGET = 388;
    public static final int PROTOCOL_VERSION_LOCAL = 447;

    @Override
    public void excecute() {
        writeC(0x0E);
        writeH(StressTestBot.SERVER_PROTOCOL);
        writeB(new byte[260]);
    }

}
