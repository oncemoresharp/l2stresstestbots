package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.L2GameClientPacket;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RequestGotoLobby extends L2GameClientPacket {
    @Override
    public void excecute() {
        int i = (byte) 208 & 0xff;
        writeC(i);
        writeH(0x33);
    }
}
