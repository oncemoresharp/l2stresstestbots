package fw.connection.game.clientpackets;

public class RequestAutoSoulShot extends L2GameClientPacket {

    int itemId;

    public RequestAutoSoulShot(int itemId) {
        this.itemId = itemId;
    }

    @Override
    public void excecute() {
        int i = (byte) 208 & 0xff;
        this.writeC(i);
        this.writeH(0x0D);

        this.writeD(this.itemId); // _itemId
        this.writeD(1); // _enable
        this.writeD(0); // _type
    }
}
