package fw.connection.game.clientpackets;

import fw.game.GameEngine;

public class CharacterSelected extends L2GameClientPacket {

    private int _charSlot = 0;

    public CharacterSelected(int charSlot) {
        super();
        _charSlot = charSlot;
    }

    @Override
    public void excecute() {
        writeC(0x12);
        writeD(_charSlot);
        writeH(0);
        writeD(0);
        writeD(0);
        writeD(0);
    }

}
