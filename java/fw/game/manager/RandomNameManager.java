package fw.game.manager;

import org.apache.commons.lang3.RandomStringUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RandomNameManager {

    private static final Map<Integer, String> _femaleNames = new ConcurrentHashMap<>();
    private static final Map<Integer, String> _maleNames = new ConcurrentHashMap<>();

    private static final String FEMALE_NAMES_FILE_NAME = "female_names.txt";
    private static final String MALE_NAMES_FILE_NAME = "male_names.txt";
    private static final Logger _log = Logger.getLogger(RandomNameManager.class.getSimpleName());

    public RandomNameManager() {
        load();
    }

    public static RandomNameManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    // Parse txt file with male and female names
    private void load() {
        File femaleNames = new File("./data/strings/" + FEMALE_NAMES_FILE_NAME);
        File maleNames = new File("./data/strings/" + MALE_NAMES_FILE_NAME);

        LineNumberReader lnr = null;
        try {
            lnr = new LineNumberReader(new BufferedReader(new FileReader(femaleNames)));

            String line = null;
            while ((line = lnr.readLine()) != null) {
                _femaleNames.put(_femaleNames.size(), line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        _log.info("Loaded " + _femaleNames.size() + " female names");

        try {
            lnr = new LineNumberReader(new BufferedReader(new FileReader(maleNames)));

            String line = null;
            while ((line = lnr.readLine()) != null) {
                _maleNames.put(_maleNames.size(), line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        _log.info("Loaded " + _maleNames.size() + " male names");
    }

    public String getFemaleName() {
        String name = _femaleNames.remove(_femaleNames.size() - 1);
        if (name != null) {
            return name;
        }
        return RandomStringUtils.randomAlphabetic(5, 16);
    }

    public String getMaleName() {
        String name = _maleNames.remove(_maleNames.size() - 1);
        if (name != null) {
            return name;
        }
        return RandomStringUtils.randomAlphabetic(5, 16);
    }

    public String getRandomName(boolean isFemale) {
        if (isFemale) {
            return getFemaleName();
        } else {
            return getMaleName();
        }
    }

    private static class SingletonHolder {
        protected static RandomNameManager INSTANCE = new RandomNameManager();
    }
}
