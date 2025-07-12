package fw.connection.game.clientpackets;

import fw.game.StressTestBot;

public class ExRequestTeleport extends L2GameClientPacket {

    // aden 321
    // dragon wally east 436

    int tpId;

    public ExRequestTeleport(int tpId) {
        this.tpId = tpId;
    }

    @Override
    public void excecute() {
        int i = (byte) 208 & 0xff;
        this.writeC(i);
        this.writeH(StressTestBot.SERVER_PROTOCOL == ProtocolVersion.PROTOCOL_VERSION_TARGET ? 0x167 : 0x166);
        this.writeD(tpId);
    }

}
