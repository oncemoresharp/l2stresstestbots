package fw.connection.game.clientpackets;

public class AuthLogin extends L2GameClientPacket {

    @Override
    public void excecute()
    {
        writeC(0x2b);
        writeS(getClient().getLogin());
        writeD(getClient().getLoginResult().playId2);
        writeD(getClient().getLoginResult().playId1);
        writeD(getClient().getLoginResult().loginId1);
        writeD(getClient().getLoginResult().loginId2);
        writeD(1);
        writeD(1);
        writeB(new byte[]{0x3c, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00});
    }

}
