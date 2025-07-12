package fw.connection.game.serverpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class ShortCutInit extends L2GameServerPacket {
    int _size;

    @Override
    public void read() {
        _size = readD();
        for (int i = 0; i < _size; i++) {
            int type = readD();
            int slot = readD();
            int isToggled = readC();

            switch (type) {
                case 1:
                    readD();
                    readD();
                    readD();
                    readD();
                    readD();
                    readQ();
                    readD();
                break;
                case 2:
                    int scId = readD();
                    int scLevel = readH();
                    int scSubLevel = readH();
                    int scSharedReuseGroup = readD();
                    readC();
                    readD();
                break;
                case 3:
                case 4:
                case 5:
                case 6:
                    readD();
                    readD();
                break;
            }
        }

        for (int i = 0; i < _buf.remaining(); i++) {
            readC();
        }
    }

    @Override
    public void excecute() {

    }
}
