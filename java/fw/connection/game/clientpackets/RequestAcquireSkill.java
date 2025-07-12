package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RequestAcquireSkill extends L2GameClientPacket {

    private int id;
    private int level;


    public RequestAcquireSkill(int id, int level) {
        this.id = id;
        this.level = level;
    }

    @Override
    public void excecute() {
        writeC(0x7C);

        writeD(id);
        writeD(level);
        writeD(0);
    }
}
