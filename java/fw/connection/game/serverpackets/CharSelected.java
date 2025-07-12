package fw.connection.game.serverpackets;

import fw.common.ThreadPoolManager;
import fw.connection.game.clientpackets.CC_EnterWorld;
import fw.connection.game.clientpackets.EnterWorld;
import fw.connection.game.clientpackets.ExActivateAutoShortcut;
import fw.connection.game.clientpackets.ProtocolVersion;
import fw.connection.game.clientpackets.RequestAutoSoulShot;
import fw.connection.game.clientpackets.RequestShortCutReg;
import fw.game.manager.BotThinkingManager;
import fw.game.model.ClassId;
import fw.game.model.L2Player;

public class CharSelected extends L2GameServerPacket {

    private String name;
    private int objectId;
    private L2Player _char = null;

    @Override
    public void read() {

        name = readS();
        objectId = readD();
        _char = getClient().getGameEngine().getWorld().getOrCreatePlayer(objectId);
        _char.setName(name);
        readS(); // title
        readD();//session id
        _char.setClanId(readD());
        readD();
        readD();
        readD();
        readD();
        readD();
        _char.setXYZ(readD(), readD(), readD());
        _char.setCurrentHp(readF());
        _char.setCurrentMp(readF());
        _char.setSp(readD());
        _char.setExp(readQ());

        _char.setLevel(readD());
        _char.setKarma(readD());

        for (int i = 0; i < _buf.remaining(); i++) {
            readC();
        }
    }

    @Override
    public void excecute() {

        if (_char == null) {
            _log.info("CharSelected: Char not found: " + name);
            return;
        }

        _char.setGameEngine(getClient().getGameEngine());
        _char.initListeners();
        getClient().getGameEngine().setActiveChar(_char);
        getClient().sendPacket(new EnterWorld());
        if (getClient().getProtocolVersion() == ProtocolVersion.PROTOCOL_VERSION_TARGET) {
            getClient().sendPacket(new CC_EnterWorld());
        }

        ThreadPoolManager.getInstance().scheduleGeneral(() ->
        {
            if (_char.getCurrentHp() <= 0.5)
            {
                BotThinkingManager.getInstance().addDeadPlayer(_char);
            }
            BotThinkingManager.getInstance().addPlayer(_char);
            getClient().sendPacket(new RequestShortCutReg(3, 0, true, 2, 0, 0, 1));
        }, 1500);

        ThreadPoolManager.getInstance().scheduleGeneral(() ->
        {
            getClient().sendPacket(new ExActivateAutoShortcut(0, true));
            getClient().sendPacket(new RequestAutoSoulShot(91930), new RequestAutoSoulShot(91927));
        }, 2000);

    }
}
