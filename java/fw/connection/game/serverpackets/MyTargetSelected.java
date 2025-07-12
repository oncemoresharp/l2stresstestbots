package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.L2GameClientPacket;
import fw.game.model.L2Object;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class MyTargetSelected extends L2GameClientPacket {

    private L2Object _target;

    public MyTargetSelected(L2Object _target) {
        this._target = _target;
    }

    @Override
    public void excecute() {
      writeC(0xB9);
      writeD(0x01);
      writeD(_target.getObjectId());
      writeH(0x00);
      writeD(0x00);
    }
}
