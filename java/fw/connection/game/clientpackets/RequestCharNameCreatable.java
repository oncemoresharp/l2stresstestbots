package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RequestCharNameCreatable extends L2GameClientPacket {
    private String _name;

    public RequestCharNameCreatable(String _name) {
        this._name = _name;
    }

    @Override
    public void excecute() {
        writeC(0xA9);
        writeS(_name);
    }
}
