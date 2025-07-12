package fw.connection.game.serverpackets;

import fw.extensions.util.Location;
import fw.game.model.L2Char;

public class CharInfo extends L2GameServerPacket {

	private L2Char _char;
	
	@Override
	public void read() {
		while (_buf.remaining() > 0) {
			_buf.get();
		}
	}

	@Override
	public void excecute() {
//		System.out.println("CharInfo: " + _buf.remaining() + " bytes left");
	}

}
