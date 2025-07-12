package fw.game.manager;

import fw.connection.game.serverpackets.CharacterCreate;
import fw.game.model.Race;
import fw.util.Rnd;

import java.util.HashMap;
import java.util.Map;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class CharCreationManager {
    private static final Map<Race, int[]> templates = new HashMap<>();

    // TODO: store somewhere created characters

    static
    {
        templates.put(Race.HUMAN, new int[]{0, 10, 196});
        templates.put(Race.ELF, new int[]{18, 25, 200});
        templates.put(Race.DARK_ELF, new int[]{31, 38, 204});
        templates.put(Race.ORC, new int[]{44, 49, 217});
        templates.put(Race.DWARF, new int[]{53});
        templates.put(Race.KAMAEL, new int[]{192});
        templates.put(Race.SYLPH, new int[]{208});
    }

    public static CharCreationManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public static String reverseString(String sampleStr) {
        String rightString = "";
        String leftString = "";
        int len = sampleStr.length();
        if (len <= 1) return sampleStr;
        leftString = sampleStr.substring(0, len / 2);
        rightString = sampleStr.substring(len / 2, len);
        return reverseString(rightString) + reverseString(leftString);
    }

    public CharacterCreate generateNewCharacter(String name) {
        Race race = Race.values()[Rnd.get(Race.values().length - 1)];
        int classId = templates.get(race)[Rnd.get(0, templates.get(race).length - 1)];
        int sex = 0;
        byte face = 0;
//        String name = RandomNameManager.getInstance().getRandomName(Rnd.get(0, 1) == 1);

        return new CharacterCreate(name, race.getClientId(), sex, classId, face);
    }


    private static class SingletonHolder {
        protected static CharCreationManager INSTANCE = new CharCreationManager();
    }
}
