package fw.connection.game.clientpackets;

public class RequestManorList extends L2GameClientPacket {

    @Override
    public void excecute() {
//		System.out.println("->> RequestManorList");
        writeH(0x01d0);
        writeC(0);
    }

}
