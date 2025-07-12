package fw.connection.game.serverpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class CharCreateOk extends L2GameServerPacket {
    int result;

    @Override
    public void read() {
        result = readD();
    }

    @Override
    public void excecute() {
        _client.sendPacket(new RequestGotoLobby());
    }
}
