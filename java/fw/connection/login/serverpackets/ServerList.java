package fw.connection.login.serverpackets;

import fw.connection.GameServerInfo;
import fw.connection.login.clientpackets.RequestServerLogin;

public class ServerList extends LoginServerPacket {

    private int _lastServer;
    private int _servercount;

    @Override
    public void read() {
        _servercount = readC();
        _lastServer = readC();
        for (int i = 0; i < _servercount; i++) {
            GameServerInfo srv = new GameServerInfo();
            srv.serverId = readC();
            srv._isLastServer = srv.serverId == _lastServer;
            srv._ip = readC() + "." + readC() + "." + readC() + "." + readC();
            srv._port = readD();
            srv._ageLimit = readC();//age
            srv._isPVP = readC() == 0x01;//is pvp
            srv._currentPlayers = readH();
            srv._maxPlayers = readH();
            srv._status = readC();
            readD();
            srv._brackets = readC() == 0x01;
            getClient().addGameServer(srv);
        }
    }

    @Override
    public void excecute() {
        GameServerInfo gameServerInfo = null;
        for (GameServerInfo srv : getClient().getServerList())
            if (srv.serverId == getClient().getServerId())
                gameServerInfo = srv;
        if (gameServerInfo == null) {
            getClient().onErrorConnect("Server ID: " + getClient().getServerId() + " not found");
            System.out.println(("Server ID: " + getClient().getServerId() + " not found"));
            return;
        }
        getClient().sendPacket(new RequestServerLogin());
    }

}
