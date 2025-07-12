package fw.connection.game.serverpackets;

import fw.game.manager.CharCreationManager;

import java.util.HashMap;
import java.util.Map;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class NewCharacterSuccess extends L2GameServerPacket {

    @Override
    public void read() {

        int tplSize = readD();

        for (int i = 0; i < tplSize; i++) {

            int race = readD();
            int classId = readD();

//            System.out.println("race, classId = " + race + ", " + classId);

            for (int j = 0; j < 6; j++) {
                int maxLvl = readD();
                int baseStr = readD();
                int minLvl = readD();
            }
        }
    }

    @Override
    public void excecute() {
        getClient().sendPacket(CharCreationManager.getInstance().generateNewCharacter(getClient().getLogin()));
    }

}
