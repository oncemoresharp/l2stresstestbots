package fw.connection.game.clientpackets;

public class Say2 extends L2GameClientPacket {

    private String _text;
    private int _type;

    public Say2(String _text) {
        this._text = _text;
    }

    public Say2(String _text, int type) {
        this._text = _text;
        this._type = type;
    }

    @Override
    public void excecute() {
        this.writeC(0x49);
        this.writeS(_text);
        this.writeD(_type);
        this.writeC(0);
        this.writeS("");
    }

}
