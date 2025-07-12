package fw.game;

import fw.dbClasses.DatabaseManager;
import fw.game.manager.BotThinkingManager;
import fw.game.manager.RandomNameManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class StressTestBot
{
    private static final Logger _log = Logger.getLogger(StressTestBot.class.getName());
    public static boolean ENABLE_PACKET_LOG;
    public static boolean ENABLE_PACKET_ENCRYPTION;
    public static int SERVER_PROTOCOL;

    public static void main(String[] args)
    {
        try {
            InputStream is = new FileInputStream("./log.properties");
            LogManager.getLogManager().readConfiguration(is);
            is.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            _log.info("Have arg[" + i + "] = " + arg);
        }

        /*
        15:46:14.813  Have arg[0] = 1TEST
        15:46:14.861  Have arg[1] = 1000
        15:46:14.861  Have arg[2] = 444
        15:46:14.861  Have arg[3] = 116.202.81.156
        15:46:14.861  Have arg[4] = 2
        15:46:14.861  Have arg[5] = 388
        15:46:14.861  Have arg[6] = true
        15:46:14.861  Have arg[7] = true
         */

        final String accountPrefix = args[0];
        final int botCnt = Integer.parseInt(args[1]);
        final int spawnDelay = Integer.parseInt(args[2]);
        final String serverAddress = args[3];
        final int serverId = Integer.parseInt(args[4]);
        SERVER_PROTOCOL = Integer.parseInt(args[5]);
        ENABLE_PACKET_LOG = args.length > 6 && args[6] != null && Boolean.parseBoolean(args[6]);
        ENABLE_PACKET_ENCRYPTION = args.length > 7 && args[7] != null && Boolean.parseBoolean(args[7]);

        _log.info("===============");
        _log.info("accountPrefix: " + accountPrefix);
        _log.info("botCnt: " + botCnt);
        _log.info("spawnDelay: " + spawnDelay);
        _log.info("serverAddress: " + serverAddress);
        _log.info("serverId: " + serverId);
        _log.info("SERVER_PROTOCOL: " + SERVER_PROTOCOL);
        _log.info("ENABLE_PACKET_LOG: " + ENABLE_PACKET_LOG);
        _log.info("ENABLE_PACKET_ENCRYPTION: " + ENABLE_PACKET_ENCRYPTION);
        _log.info("===============");

        BotThinkingManager.getInstance();
        DatabaseManager.getInstance();
        RandomNameManager.getInstance();

        long lastSpawn = 0;

        // load
        for (int i = 1; i <= botCnt;) {
            if (System.currentTimeMillis() - lastSpawn > spawnDelay) {
                new GameEngine(accountPrefix + i, "1234", serverAddress, 2106, SERVER_PROTOCOL, serverId, 1);
                lastSpawn = System.currentTimeMillis();
                if (i % 10 == 0) {
                    _log.info("Loaded " + i + " accounts");
                }
                i++;
            }
        }
    }
}
