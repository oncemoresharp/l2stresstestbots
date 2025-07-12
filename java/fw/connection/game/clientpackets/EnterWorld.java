package fw.connection.game.clientpackets;

import fw.connection.game.CLIENT_STATE;

public class EnterWorld extends L2GameClientPacket {

    @Override
    public void excecute() {
        writeC(0x11);
        writeB(new byte[32]);
        writeD(0);
        writeD(0);
        writeD(0);
        writeD(0);
        writeB(new byte[32]);
        writeD(0);
        for (int i = 0; i < 5; i++) {
            for (int o = 0; o < 4; o++) {
                this.writeC(0);
            }
        }
    }

}
