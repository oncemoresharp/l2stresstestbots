package fw.connection;

import com.sun.org.apache.bcel.internal.generic.IF_ACMPEQ;
import fw.common.ThreadPoolManager;
import fw.connection.crypt.GameCrypt;
import fw.connection.game.CLIENT_STATE;
import fw.connection.game.IGameConnectionLitener;
import fw.connection.game.IncomingPacketHandler;
import fw.connection.game.clientpackets.L2GameClientPacket;
import fw.connection.game.clientpackets.ProtocolVersion;
import fw.game.GameEngine;
import fw.game.StressTestBot;
import fw.game.manager.BotThinkingManager;
import xmlex.jsc.BaseReceivablePacket;
import xmlex.jsc.ISocketClientListener;
import xmlex.jsc.SocketClient;

import java.nio.ByteBuffer;
import java.util.logging.Logger;

public class GameConnection implements ISocketClientListener {
    private static final Logger _log = Logger.getLogger(GameConnection.class.getName());
    private final IncomingPacketHandler _packetHandler = new IncomingPacketHandler();
    private final IGameConnectionLitener _listener;
    // NETWORK
    private SocketClient _socket = new SocketClient();
    private GameCrypt _crypt = new GameCrypt();
    private CLIENT_STATE _state = CLIENT_STATE.CONNECTED;

    public GameConnection(IGameConnectionLitener listener) {
        this._listener = listener;
        if (this._listener == null) {
            _log.warning("GameConnection listener == null");
            return;
        }
        _socket = new SocketClient();
        _socket.setListener(this);
        _socket.setHostPort(_listener.getLoginResult().host.Addr, _listener.getLoginResult().host.port);
    }

    public LoginResult getLoginResult() {
        return _listener.getLoginResult();
    }

    public void sendPacket(L2GameClientPacket pkt) {
        pkt.setClient(this);
        if (StressTestBot.ENABLE_PACKET_LOG) {
            _log.info("[C->GS]: " + pkt.getClass().getSimpleName());
        }
        ThreadPoolManager.getInstance().executePacket(pkt);
    }

    public void sendPacket(L2GameClientPacket... pkt) {
        for (L2GameClientPacket packet : pkt) {
            if (packet == null) {
                continue;
            }
            packet.setClient(this);
            ThreadPoolManager.getInstance().executePacket(packet);
        }
    }

    public void onConnected() {
        _crypt = new GameCrypt();
        _state = CLIENT_STATE.CONNECTED;
        _listener.GameConnectionOnConnect();
        sendPacket(new ProtocolVersion());
    }

    public void onDisconnected() {
        _log.info(getLogin() + " just disconnected..");
        _state = CLIENT_STATE.DISCONNECTED;
        BotThinkingManager.getInstance().removeDeadPlayer(getGameEngine().getActiveChar());
        BotThinkingManager.getInstance().removePlayer(getGameEngine().getActiveChar());
        _listener.GameConnectionOnDisconnect();
        if (_socket != null) {
            _log.info(getLogin() + " shutting down socket..");
            _socket.disconnect();
        }
    }

    public void onDataRead(ByteBuffer buf) {
        _crypt.decrypt(buf.array(), 0, buf.array().length);
        BaseReceivablePacket<GameConnection> pkt = _packetHandler.handlePacket(buf, this);
        if (pkt != null) {

            pkt.setClient(this);
            pkt.setByteBuffer(buf);
            pkt.read();
            ThreadPoolManager.getInstance().executePacket(pkt);
        }
    }

    public void onDataWrite(ByteBuffer buf) {
        _crypt.encrypt(buf.array(), 0, buf.array().length);
    }

    public void start() {
        _socket.connect();
    }

    public void stop() {
        _socket.disconnect();
    }

    public SocketClient getSocket() {
        return _socket;
    }

    public int getProtocolVersion() {
        return _listener.GameConnectionGetProtocolVersion();
    }

    public void setCryptKey(byte[] _key) {
        _crypt.setKey(_key);
    }

    public String getLogin() {
        return _listener.getLoginResult().login;
    }

    public GameEngine getGameEngine() {
        return _listener.getGameEngine();
    }

    public CLIENT_STATE getState() {
        return _state;
    }

    public void setState(CLIENT_STATE _state) {
        this._state = _state;
    }
}