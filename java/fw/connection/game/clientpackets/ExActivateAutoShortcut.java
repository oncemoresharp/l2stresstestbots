package fw.connection.game.clientpackets;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class ExActivateAutoShortcut extends L2GameClientPacket {

    int slot;
    boolean activate = false;

    public ExActivateAutoShortcut(int slot, boolean activate) {
        this.slot = slot;
        this.activate = activate;
    }

    @Override
    public void excecute()
    {
        int i = (byte) 208 & 0xff;
        writeC(i);
        writeH(getClient().getProtocolVersion() == ProtocolVersion.PROTOCOL_VERSION_LOCAL ? 0x170 : 0x171);
        writeH(slot);
        writeC(activate ? 1 : 0);
    }
}
