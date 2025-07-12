package fw.connection.game.serverpackets;

import fw.game.model.L2Item;
import fw.game.model.L2Player;

import java.util.ArrayList;
import java.util.List;

public class ItemList extends L2GameServerPacket {

	private int _sendType;
	private L2Player _player;
	private final List<L2Item> _items = new ArrayList<>();

	@Override
	public void read() {
		_sendType = readC();
		int size = readD();
		int itemSize2 = readD();
	}

	@Override
	public void excecute() {

	}

}
