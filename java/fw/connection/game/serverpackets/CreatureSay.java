package fw.connection.game.serverpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class CreatureSay extends L2GameServerPacket {

    private int _objectId;
    private int _type;
    private String _name;
    private String _text;

    @Override
    public void read() {
        while (_buf.remaining() > 0) {
            _buf.get();
        }
    }

    @Override
    public void excecute() {
//        System.out.println("CreatureSay: excecute()");
    }
}
