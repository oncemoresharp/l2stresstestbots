package fw.connection.game.serverpackets;

import fw.common.ThreadPoolManager;
import fw.connection.game.clientpackets.RequestRestart;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RestartResponse extends L2GameServerPacket {

    private int result;
    @Override
    public void read() {
        result = readD();
    }

    @Override
    public void excecute() {
       if (result == 0) {
           ThreadPoolManager.getInstance().scheduleGeneral(() -> getPlayer().sendPacket(new RequestRestart()), 1500);
       }
    }
}
