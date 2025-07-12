package fw.connection.game.clientpackets;

public class RequestSaveInventoryOrder extends L2GameClientPacket {

    @Override
    public void excecute() {
//        System.out.println("->> RequestSaveInventoryOrder");
        writeH(0x24d0);
        writeC(0);
        writeD(0);
    }

}
