package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class ExRequestGotoLobby extends L2GameClientPacket{
    @Override
    public void excecute() {
        int i = (byte) 208 & 0xff;
        this.writeC(i);
        this.writeH(0x33);
    }
}
