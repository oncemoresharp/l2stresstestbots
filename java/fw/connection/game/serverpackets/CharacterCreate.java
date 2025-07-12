package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.L2GameClientPacket;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class CharacterCreate extends L2GameClientPacket {

    private String _name;
    private int _race;
    private int _sex;
    private int _classId;
    private int _int;
    private int _str;
    private int _con;
    private int _men;
    private int _dex;
    private int _wit;
    private byte _hairStyle;
    private byte _hairColor;
    private byte _face;


    public CharacterCreate(String _name, int _race, int _sex, int _classId, byte _face) {
        this._name = _name;
        this._race = _race;
        this._sex = _sex;
        this._classId = _classId;
        this._face = _face;
    }

    @Override
    public void excecute() {
        writeC(0x0C);

        writeS(_name);
        writeD(_race);
        writeD(_sex);
        writeD(_classId);
        writeD(_int);
        writeD(_str);
        writeD(_con);
        writeD(_men);
        writeD(_dex);
        writeD(_wit);
        writeD(_hairStyle);
        writeD(_hairColor);
        writeD(_face);
    }

    @Override
    public String toString() {
        return "CharacterCreate{" +
                "_name='" + _name + '\'' +
                ", _race=" + _race +
                ", _sex=" + _sex +
                ", _classId=" + _classId +
                ", _int=" + _int +
                ", _str=" + _str +
                ", _con=" + _con +
                ", _men=" + _men +
                ", _dex=" + _dex +
                ", _wit=" + _wit +
                ", _hairStyle=" + _hairStyle +
                ", _hairColor=" + _hairColor +
                ", _face=" + _face +
                '}';
    }

    public void reverseName() {
        this._name = new StringBuilder(_name).reverse().toString();
    }
}
