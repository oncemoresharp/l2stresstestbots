package fw.connection.game.clientpackets;

public class RequestRestartPoint extends L2GameClientPacket {

    private final int PointType = 0;

    @Override
    public void excecute() {
        writeC(0x7D);
        writeD(PointType);
    }

}
