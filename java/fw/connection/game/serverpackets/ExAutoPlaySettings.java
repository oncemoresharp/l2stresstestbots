package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.ExAutoPlaySetting;
import fw.game.model.L2Player;

public class ExAutoPlaySettings extends L2GameServerPacket{
    boolean _active = false;
    @Override
    public void read() {
        readH();
        _active = readC() == 1;
        while (_buf.hasRemaining()) {
            readC();
        }
    }

    @Override
    public void excecute() {
        if (!getPlayer().isAutoPlayEnabled()) {
            getPlayer().sendPacket(new ExAutoPlaySetting(true));
            getPlayer().setAutoPlayEnabled(true);
        }
    }
}
