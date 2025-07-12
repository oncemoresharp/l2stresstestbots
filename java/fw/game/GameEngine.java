package fw.game;

import fw.common.ThreadPoolManager;
import fw.connection.GameConnection;
import fw.connection.LoginConnection;
import fw.connection.LoginResult;
import fw.connection.game.IGameConnectionLitener;
import fw.connection.game.clientpackets.LogoutRequest;
import fw.connection.game.clientpackets.RequestSkillCoolTime;
import fw.connection.game.clientpackets.RequestSkillList;
import fw.connection.login.clientpackets.ILoginConnectionListener;
import fw.dbClasses.DbObjects;
import fw.game.manager.BotThinkingManager;
import fw.game.model.L2Player;

import java.util.logging.Logger;

public class GameEngine implements IGameConnectionLitener, ILoginConnectionListener, Runnable {
    private static final Logger _log = Logger.getLogger(GameEngine.class.getName());
    private DbObjects dbObjects = null;
    private boolean logout = false;

    // NETWORK
    private LoginConnection loginConnection = null;
    private GameConnection gameConnection = null;
    private LoginResult _loginResult = null;
    private String _login, _password, _loginHost;
    private int _loginPort, _loginServerId, _protocolVersion, _charNum;
    // GAME
    private boolean _enabled = false;
    private L2World _world = new L2World();
    private L2Player activeChar;

    public GameEngine(final String login, final String password, final String host, final int port, int protocol, final int serverNum, int charNum) {

        _login = login;
        _password = password;
        _loginHost = host;
        _loginPort = port;
        _protocolVersion = protocol;
        _charNum = charNum;
        _loginServerId = serverNum;

        // check for valid connection
        ThreadPoolManager.getInstance().scheduleGeneralAtFixedRate(this, 1000, 1000);

        loginConnection = new LoginConnection(this);
        loginConnection.start();
    }

    private void logoutEvent() {

        BotThinkingManager.getInstance().removePlayer(getActiveChar());

        if (loginConnection != null) {
            loginConnection.getSocket().disconnect();
        }
        if (gameConnection != null) {
            gameConnection.getSocket().disconnect();
        }

        loginConnection = null;
        gameConnection = null;

        setActiveChar(null);

        _world.clear();
    }

    private void connectToGameHost() {
        gameConnection = new GameConnection(this);
        gameConnection.start();
    }

    public GameConnection getGameConnection() {
        return gameConnection;
    }

    public void sendRequestSkillList() {
        if (gameConnection == null)
            return;
        getGameConnection().sendPacket(new RequestSkillList());
        getGameConnection().sendPacket(new RequestSkillCoolTime());
    }

    public void GameConnectionOnConnect() {

    }

    public void GameConnectionOnDisconnect() {
        logoutEvent();
        getWorld().clear();
    }

    public void GameConnectionMessage(String msg) {

    }

    public void GameConnectionError(String msg) {

    }

    public int GameConnectionGetCharNum() {
        return _charNum;
    }

    public int GameConnectionGetProtocolVersion() {
        return _protocolVersion;
    }

    public LoginResult getLoginResult() {
        return _loginResult;
    }

    public void setLoginResult(LoginResult res) {
        _loginResult = res;
        if (res.ok) {
            connectToGameHost();
        } else {
            LoginConnectionMessage(res.motivo);
            logoutEvent();
        }
    }

    public String getLoginHost() {
        return _loginHost;
    }

    public int getLoginPort() {
        return _loginPort;
    }

    public String getLogin() {
        return _login;
    }

    public String getPassword() {
        return _password;
    }

    public int getLoginServerId() {
        return _loginServerId;
    }

    public void LoginConnectionMessage(String msg) {

    }

    public void LoginConnectionOnConnected() {

    }

    public void LoginConnectionOnDisconnect() {

    }

    @Override
    public void run() {
        if (logout) {
            if (loginConnection != null)
                loginConnection.getSocket().disconnect();
            if (gameConnection != null)
                gameConnection.sendPacket(new LogoutRequest());
            logout = false;
        }
    }

    public GameEngine getGameEngine() {
        return this;
    }

    public L2World getWorld() {
        return _world;
    }

    public L2Player getActiveChar() {
        return activeChar;
    }

    public void setActiveChar(L2Player activeChar) {
        this.activeChar = activeChar;
    }

    public boolean isEnabled() {
        return _enabled;
    }

    public void setEnabled(boolean _enabled) {
        this._enabled = _enabled;
    }

    public boolean isReady() {
        return (this.activeChar != null);
    }
}
