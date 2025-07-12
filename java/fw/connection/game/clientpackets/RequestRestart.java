package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RequestRestart extends L2GameClientPacket {
    @Override
    public void excecute() {
        writeC(0x57);
    }
}
