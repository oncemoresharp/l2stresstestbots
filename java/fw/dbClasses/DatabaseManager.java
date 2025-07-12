package fw.dbClasses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

public class DatabaseManager {
    private static final Logger _log = Logger.getLogger(DatabaseManager.class.getName());
    private static DatabaseManager _instance = null;
    private final Map<Integer, DBItem> _items = new ConcurrentHashMap<>();
    private final Map<Integer, DBSkill> _skills = new ConcurrentHashMap<>();
    private Connection _con;

    public DatabaseManager() {
        try {
            Class.forName("org.sqlite.JDBC");
            _con = DriverManager.getConnection("jdbc:sqlite:./data/db/db.sqlite");
            load();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static DatabaseManager getInstance() {
        if (_instance == null)
            _instance = new DatabaseManager();
        return _instance;
    }

    public static void main(String[] args) throws ClassNotFoundException {
        // load the sqlite-JDBC driver using the current class loader

        DBItem _item = DatabaseManager.getInstance().getItem(6529);
        _log.info(_item + " BodyPart: " + _item.getBodypart() + " " + (_item.isWeapon()));
    }

    private void load() {
        loadItems();
        loadSkills();
    }

    private void loadSkills() {
        try (ResultSet rs = exSQL("select * from skills")) {
            while (rs != null && rs.next()) {
                DBSkill skill = new DBSkill();
                int id = rs.getInt("skill_id");
                skill.setName(rs.getString("name"));
                skill.setIcon(rs.getString("icon"));
                skill.setAutoUseType(rs.getInt("auto_use_type"));
                _skills.put(id, skill);
            }
            _log.info("Loaded " + _skills.size() + " skills");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadItems() {
        try (ResultSet rs = exSQL("select * from etcitem")) {
            while (rs != null && rs.next()) {
                DBItem object = new DBItem();
                int id = rs.getInt("item_id");
                object.setName(rs.getString("name"));
                object.setType(rs.getString("item_type"));
                object.setPrice(rs.getInt("price"));
                object.setDestroyable(rs.getBoolean("destroyable"));
                object.setSellable(rs.getBoolean("sellable"));
                object.setDropable(rs.getBoolean("dropable"));
                object.setTradeable(rs.getBoolean("tradeable"));
                object.setIcon(rs.getString("icon"));
                object.setBodypart(rs.getString("bodypart"));
                _items.put(id, object);
            }
            _log.info("Loaded " + _items.size() + " items");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized DBItem getItem(int id) {
        return _items.getOrDefault(id, new DBItem());
    }

    public synchronized DBSkill getSkill(int id) {
        return _skills.getOrDefault(id, new DBSkill());
    }

    private ResultSet exSQL(String q) {
        ResultSet rs = null;
        Statement stmt;
        try {
            stmt = _con.createStatement();
            rs = stmt.executeQuery(q);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

}
