package fw.connection.game.clientpackets;

import fw.game.StressTestBot;
import fw.game.model.L2Player;

public class ExAutoPlaySetting extends L2GameClientPacket {

    boolean _isEnabled;

    public ExAutoPlaySetting(boolean _isEnabled) {
        this._isEnabled = _isEnabled;
        if (getClient() != null && getClient().getGameEngine() != null) {
            L2Player player = getClient().getGameEngine().getActiveChar();
            if (player != null) {
                player.setAutoPlayEnabled(_isEnabled);
            }
        }
    }

    @Override
    public void excecute() {
        int i = (byte) 208 & 0xff;
        this.writeC(i);
        this.writeH(StressTestBot.SERVER_PROTOCOL == ProtocolVersion.PROTOCOL_VERSION_TARGET ? 0x177 : 0x176);

        this.writeH(17); //_options
        this.writeC(_isEnabled ? 1 : 0); // _active
        this.writeC(0); // _pickUp
        this.writeH(1); // _nextTargetMode
        this.writeC(0); // _longRange
        this.writeD(80); // _potionPercent
        this.writeD(80); // _potionPercentPet
        this.writeC(0); // _respectfulHunting
        this.writeC(0); // _macroIndex
    }

}
