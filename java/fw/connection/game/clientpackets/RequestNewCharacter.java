package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RequestNewCharacter extends L2GameClientPacket {
    @Override
    public void excecute() {
        writeC(0x13);
    }
}
