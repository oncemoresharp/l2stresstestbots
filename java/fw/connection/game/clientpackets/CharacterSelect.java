package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class CharacterSelect extends L2GameClientPacket{

    private int _charSlot;

    public CharacterSelect(int _charSlot) {
        this._charSlot = _charSlot;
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
