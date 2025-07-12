package fw.connection.game.serverpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class LoginFail extends L2GameServerPacket {

    private int _reason;
    private int _success;

    @Override
    public void read() {
        _success = readD();
        _reason = readD();
    }

    @Override
    public void excecute() {
        if (_success != -1) {
            _log.info("LoginFail: " + _reason + ", disconnecting " + getClient().getLogin());
        }
    }
}
