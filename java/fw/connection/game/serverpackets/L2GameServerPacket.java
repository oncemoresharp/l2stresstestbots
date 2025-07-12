package fw.connection.game.serverpackets;

import java.util.logging.Logger;

import fw.connection.GameConnection;
import fw.game.model.L2Player;
import xmlex.jsc.BaseReceivablePacket;

public abstract class L2GameServerPacket extends BaseReceivablePacket<GameConnection>{
	protected static Logger _log = Logger.getLogger(L2GameServerPacket.class.getName());
	protected L2Player getPlayer(){
		return getClient().getGameEngine().getActiveChar();
	}

	private final byte[] _masks = new byte[]
	{
		(byte) 0x00,
		(byte) 0x00,
		(byte) 0x00,
		(byte) 0x00
	};

	protected static final byte[] DEFAULT_FLAG_ARRAY =
	{
			(byte) 0x80,
			0x40,
			0x20,
			0x10,
			0x08,
			0x04,
			0x02,
			0x01
	};

	public boolean containsMask(int mask)
	{
		return (_masks[mask >> 3] & DEFAULT_FLAG_ARRAY[mask & 7]) != 0;
	}
}
