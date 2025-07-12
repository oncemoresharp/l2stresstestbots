package fw.connection.game.clientpackets;

public class RequestItemList extends L2GameClientPacket {

    @Override
    public void excecute() {
//        System.out.println("->> RequestItemList");
        writeC(0x14);
    }

}
