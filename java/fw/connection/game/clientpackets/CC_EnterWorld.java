package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class CC_EnterWorld extends L2GameClientPacket {
    @Override
    public void excecute() {
        writeC((byte) 208 & 0xff);
        writeH(0xa3);
        writeC(0x00);
    }
}
