package fw.connection;

public class GameServerInfo {
    public String _ip = "127.0.0.1";
    public int _port = 7777;
    public boolean _pvp = false;
    public int _currentPlayers = -1;
    public int _maxPlayers = -1, _ageLimit = 0;
    public boolean _testServer = false;
    public boolean _brackets = false;
    public boolean _clock = false;
    public boolean _isPVP = false;
    public boolean _isLastServer = false;
    public int _status = -1;
    public int serverId = -1;

    @Override
    public String toString() {
        return "GameServerInfo{" +
                "_ip='" + _ip + '\'' +
                ", _port=" + _port +
                ", _pvp=" + _pvp +
                ", _currentPlayers=" + _currentPlayers +
                ", _maxPlayers=" + _maxPlayers +
                ", _ageLimit=" + _ageLimit +
                ", _testServer=" + _testServer +
                ", _brackets=" + _brackets +
                ", _clock=" + _clock +
                ", _isPVP=" + _isPVP +
                ", _isLastServer=" + _isLastServer +
                ", _status=" + _status +
                ", serverId=" + serverId +
                '}';
    }
}
