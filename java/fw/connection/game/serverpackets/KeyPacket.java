package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.AuthLogin;

public class KeyPacket extends L2GameServerPacket {

	private byte[] _key = new byte[16];
	private int status, useEncryption, serverId = 0;

	@Override
	public void read() {
		status = readC();
		for (int i = 0; i < 8; i++) {
			_key[i] = (byte) readC();
		}
		useEncryption = readD();
		serverId = readD();
		readC();
		readD();
		readC();

		_key[8] = (byte) 0xc8;
		_key[9] = (byte) 0x27;
		_key[10] = (byte) 0x93;
		_key[11] = (byte) 0x01;
		_key[12] = (byte) 0xa1;
		_key[13] = (byte) 0x6c;
		_key[14] = (byte) 0x31;
		_key[15] = (byte) 0x97;
	}

	@Override
	public void excecute() {
		if (status == 0) {
			_log.info("Error: status = 0 in " + this.getClass().getCanonicalName());
			return;
		}
		getClient().setCryptKey(_key);		
		getClient().sendPacket(new AuthLogin());
	}

}
