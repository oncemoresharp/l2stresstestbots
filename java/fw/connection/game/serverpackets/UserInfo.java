package fw.connection.game.serverpackets;

import fw.extensions.util.Location;
import fw.game.manager.BotThinkingManager;
import fw.game.model.L2Player;
import fw.game.model.L2PlayerEvent;

public class UserInfo extends L2GameServerPacket {

    private L2Player _char;

    @Override
    public void read() {
        try {
            _char = getClient().getGameEngine().getWorld().getOrCreatePlayer(readD());

            int _initSize = readD();
            int _size = readH() + 1;

            boolean[] _masks = new boolean[_size + 1];
            byte[] _mask = new byte[4];
            readB(_mask);

            for (int i = 0; i < _size; i++) {
                _masks[i] = (_mask[i >> 3] & DEFAULT_FLAG_ARRAY[i & 7]) != 0;
//                System.out.println("masks[" + i + "]: " + _masks[i]);
            }

            if (_masks[0]) {
                int relation = readD();
            }

            if (_masks[1]) {
                int size = readH();
                String name = null;
                try {
                    name = readString();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                _char.setName(name);

                int isGm = readC();
                int race = readC();
                _char.setRace(race);
                int female = readC();

                int baseClass = readD();
                _char.setClassId(baseClass);
                int classId = readD();
                int level = readD();
                _char.setLevel(level);
                int dualClassId = readD();
            }


            if (_masks[2]) {
                int size = readH();
                int getSTR = readH();
                int getDEX = readH();
                int getCON = readH();
                int getINT = readH();
                int getWIT = readH();
                int getMEN = readH();
                int getLUC = readH(); // loc
                int getCHA = readH(); // cha
            }

            if (_masks[3]) {
                int size = readH(); // 14

                int maxHp = readD();
                int maxMp = readD();
                int maxCp = readD();

                _char.setMaxHp(maxHp);
                _char.setMaxMp(maxMp);
                _char.setMaxCp(maxCp);
            }


//
//        // current HPCPMP
            if (_masks[4]) {
                int size = readH(); // 38

                int currentHp = readD();
                int currentMp = readD();
                int currentCp = readD();
//
                _char.setCurrentHp(currentHp);
                _char.setCurrentMp(currentMp);
                _char.setCurrentCp(currentCp);
//
                long currentSp = readQ();
                long currentExp = readQ();
                double expPercent = readF();

                _char.setSp((int) currentSp);
                _char.setExp(currentExp);
            }

//
//        // ENCHANTLEVEL
            if (_masks[5]) {
                int size = readH(); // 5

                readC();
                readC();
                readC();
            }


//
//        // APPAREANCE
            if (_masks[6]) {
                int size = readH(); // 19
                readD();
                readD();
                readD();
                readC();
                readD();
            }


//
//        // STATUS
            if (_masks[7]) {
                int size = readH(); // 6
                readC();
                readC();
                readC();
                readC();
            }


//
//        // STATS
            if (_masks[8]) {
                int size = readH(); // 64
                int actriveWeapon = readH(); // getActiveWeaponItem

                for (int i = 0; i < 15; i++) {
                    readD();
                }
            }
//

//        // ELEMENTALS
            if (_masks[9]) {
                int size = readH(); // 14
                for (int i = 0; i < 6; i++) {
                    readH();
                }
            }

//
//        // POSITION
            if (_masks[10]) {
                int size = readH(); // 18

                int x = readD();
                int y = readD();
                int z = readD();
                int heading = readD(); // vehicle  getObjectId
                _char.setLoc(new Location(x, y, z, heading));
            }

            // SPEED
            if (_masks[11]) {
                int size = readH(); // 18
                for (int i = 0; i < 8; i++) {
                    readH();
                }
            }

            // MULTIPLIER
            if (_masks[12]) {
                int size = readH(); // 18
                double multiplier = readF();
                double attackMultiplier = readF();
            }

            // COL_RADIUS_HEIGHT
            if (_masks[13]) {
                int size = readH(); // 18
                double colRadius = readF();
                double colHeight = readF();
            }

            // ATK_ELEMENTAL
            if (_masks[14]) {
                int size = readH(); // 5
                readC();
                readH();
            }

            // CLAN
//            if (_masks[15]) {
//                int size = readH(); // 32 + (title.length * 2)
//                for (int i = 0; i < (size - 2); i++) {
//                    _buf.get();
//                }
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        while (_buf.remaining() > 0) {
            _buf.get();
        }
    }

    @Override
    public void excecute() {
        _char.setGameEngine(getClient().getGameEngine());
        getClient().getGameEngine().setActiveChar(_char);
        getPlayer().getInventory().updateSlots();
        getPlayer().onEvent(L2PlayerEvent.UserInfo);
        getClient().getGameEngine().setEnabled(true);

        if (_char.getCurrentHp() <= 0.5) {
            BotThinkingManager.getInstance().addDeadPlayer(getClient().getGameEngine().getActiveChar());
        }
        // Revive packet ?
        else if (BotThinkingManager.getInstance().isDead(getClient().getGameEngine().getActiveChar()) && _char.getCurrentHp() > 5) {
            BotThinkingManager.getInstance().removeDeadPlayer(getClient().getGameEngine().getActiveChar());
        }
    }
}
