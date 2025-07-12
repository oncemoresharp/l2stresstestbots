package fw.connection.game.clientpackets;

public class RequestKeyMapping extends L2GameClientPacket {

    @Override
    public void excecute() {
        this.writeH(0x21d0);
        this.writeC(0);
    }

}
