package fw.connection.game.clientpackets;

import fw.connection.GameConnection;
import xmlex.jsc.BaseSendablePacket;

import java.util.logging.Logger;

public abstract class L2GameClientPacket extends BaseSendablePacket<GameConnection> {
    protected static Logger _log = Logger.getLogger(L2GameClientPacket.class.getName());
}
