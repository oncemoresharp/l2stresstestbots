package fw.connection.game.clientpackets;

public class ValidatePosition extends L2GameClientPacket {

    @Override
    public void excecute() {
        writeC(0x48);
        writeLoc(getClient().getGameEngine().getActiveChar().getLoc());
        writeD(getClient().getGameEngine().getActiveChar().getHeading());
        writeD(0);
    }

}
