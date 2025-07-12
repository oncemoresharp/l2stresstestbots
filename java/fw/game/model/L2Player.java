package fw.game.model;

import fw.connection.game.clientpackets.Appearing;
import fw.connection.game.clientpackets.ExRequestTeleport;
import fw.connection.game.clientpackets.L2GameClientPacket;
import fw.connection.game.clientpackets.RequestMagicSkillUse;
import fw.connection.game.clientpackets.RequestRestartPoint;
import fw.connection.game.clientpackets.UseItem;
import fw.extensions.util.Rnd;
import fw.extensions.util.SArrayList;
import fw.game.GameEngine;
import fw.game.engines.FishingEngine;
import fw.game.model.ai.L2FishingInfo;
import fw.game.model.instances.L2NpcInstance;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class L2Player extends L2Playable {

    private final PlayerListeners _listeners = new PlayerListeners(this);
    private String _accountName;
    private int _karma, _pkKills, _pvpKills;
    private int _race, _face, _hairStyle, _hairColor;
    private int _recomHave, _recomLeft, _fame, clanId;
    private ClassId _classId;
    private boolean _hero, _tpRequested = false;
    private int _lvl = 1;

    private int _curWeightPenalty = 0;

    private int sp, curLoad, maxLoad;
    private long exp;
    private long lastActionRequested = 0;

    private GameEngine _gameEngine = null;
    private L2PlayerInventory _inventory = null;
    private ArrayList<L2Skill> _skills = new ArrayList<>();
    private Map<Integer, L2Skill> _autoSkills = new ConcurrentHashMap<>();
    private SArrayList<L2Skill> _buffs = new SArrayList<>();

    // AI
    private Runnable _curAction = null;
    private ArrayList<L2PlayerEventListener> _eventListeners = new ArrayList<>();
    //Fishing
    private FishingEngine _fishingEngine = null;
    private L2FishingInfo _fishingInfo = new L2FishingInfo();
    private boolean _autoPlayEnabled;
    private int locationId = 0;

    public L2Player(int objectId) {
        super(objectId);
    }

    public GameEngine getGameEngine() {
        return _gameEngine;
    }

    public void setGameEngine(GameEngine gameEngine) {
        _gameEngine = gameEngine;
    }

    @Override
    public synchronized void sendPacket(L2GameClientPacket... mov) {
        for (L2GameClientPacket packet : mov)
            getGameEngine().getGameConnection().sendPacket(packet);
    }

    public synchronized void useSkill(int id) {
        if (_skills == null)
            return;
        for (L2Skill sk : _skills) {
            if (sk.getSkillId() == id) {
                sendPacket(new RequestMagicSkillUse(id));
                return;
            }
        }
    }

    public synchronized void useItemId(int id) {
        L2Item _item = getInventory().getById(id);
        if (_item == null) return;
        if (_item.getCount() > 0)
            sendPacket(new UseItem(_item.getObjectId()));
    }


    public synchronized void onEvent(L2PlayerEvent evt) {
        for (L2PlayerEventListener _l : _eventListeners)
            _l.onPlayerEvent(evt);
    }

    public synchronized void onEvent(L2PlayerEvent evt, int objId) {

        for (L2PlayerEventListener _l : _eventListeners)
            _l.onPlayerEvent(evt, objId);
    }

    public synchronized void onEvent(L2PlayerEvent evt, L2Object objId) {
        for (L2PlayerEventListener _l : _eventListeners)
            _l.onPlayerEvent(evt, objId);
    }

    public synchronized void addListener(L2PlayerEventListener eventListener) {
        if (!_eventListeners.contains(eventListener))
            _eventListeners.add(eventListener);
    }

    public synchronized void removeListener(L2PlayerEventListener eventListener) {
        _eventListeners.remove(eventListener);
    }

    public synchronized void clearListeners() {
        _eventListeners.clear();
    }

    @Override
    public byte getLevel() {
        return (byte) _lvl;
    }

    public final void setLevel(final int lvl) {
        _lvl = lvl;
    }

    public int getFace() {
        return _face;
    }

    public void setRace(int race) {
        _race = race;
    }

    public int getRace() {
        return _race;
    }

    public void setFace(int face) {
        _face = face;
    }

    public int getHairColor() {
        return _hairColor;
    }

    public void setHairColor(int hairColor) {
        _hairColor = hairColor;
    }

    public int getHairStyle() {
        return _hairStyle;
    }

    public void setHairStyle(int hairStyle) {
        _hairStyle = hairStyle;
    }

    public int getPkKills() {
        return _pkKills;
    }

    public void setPkKills(final int pkKills) {
        _pkKills = pkKills;
    }

    public int getRecomHave() {
        return _recomHave;
    }

    public void setRecomHave(int value) {
        if (value > 255)
            _recomHave = 255;
        else if (value < 0)
            _recomHave = 0;
        else
            _recomHave = value;
    }

    public L2NpcInstance findNearestNpc() {
        return getGameEngine().getWorld().getMobInRadius(getLoc(), 3000);
    }

    public int getRecomLeft() {
        return _recomLeft;
    }

    public void setRecomLeft(final int value) {
        _recomLeft = value;
    }

    @Override
    public int getKarma() {
        return _karma;
    }

    public void setKarma(int karma) {
        if (karma < 0)
            karma = 0;

        if (_karma == karma)
            return;

        _karma = karma;
    }

    public int getWeightPenalty() {
        return _curWeightPenalty;
    }

    public int getPvpKills() {
        return _pvpKills;
    }

    public void setPvpKills(int pvpKills) {
        _pvpKills = pvpKills;
    }

    public ClassId getClassId() {
        return _classId;
    }

    public void setClassId(int classId) {
        _classId = ClassId.getClassId(classId);
    }

    public int getClanId() {
        return clanId;
    }

    public void setClanId(int clanId) {
        this.clanId = clanId;
    }

    public int getSp() {
        return sp;
    }

    public void setSp(int sp) {
        this.sp = sp;
    }

    public long getExp() {
        return exp;
    }

    public void setExp(long exp) {
        this.exp = exp;
    }

    public int getCurLoad() {
        return curLoad;
    }

    public void setCurLoad(int curLoad) {
        this.curLoad = curLoad;
    }

    public int getMaxLoad() {
        return maxLoad;
    }

    public void setMaxLoad(int maxLoad) {
        this.maxLoad = maxLoad;
    }

    public L2PlayerInventory getInventory() {
        if (_inventory == null)
            _inventory = new L2PlayerInventory(this);
        return _inventory;
    }

    public ArrayList<L2Skill> getSkills() {
        return _skills;
    }

    public void setSkills(ArrayList<L2Skill> _skills) {
        this._skills = _skills;
    }

    public Collection<L2Skill> getAutoSkills() {
        return _autoSkills.values();
    }

    public boolean isAutoSkill(int id) {
        return _autoSkills.containsKey(id);
    }

    public void addAutoSkill(L2Skill _skill) {
        _autoSkills.putIfAbsent(_skill.getSkillId(), _skill);
    }

    public Runnable getCurAction() {
        return _curAction;
    }

    public boolean isCurAction() {
        return (_curAction != null);
    }

    public void setCurAction(Runnable _curAction) {
        this._curAction = _curAction;
    }

    public L2FishingInfo getFishingInfo() {
        return _fishingInfo;
    }

    public SArrayList<L2Skill> getBuffs() {
        return _buffs;
    }

    public L2GameClientPacket requestTeleport(int tpLocId) {
        setIsTeleporting(true);
        List<Integer> tps = new ArrayList<>();
        tps.add(436); // dragon wally east
        tps.add(119); // War-Torn Plains
        tps.add(118); // Fields of Massacre
        tps.add(117); // Plains of Glory
        int randomNum = Rnd.get(0, tps.size() - 1);
        if (tpLocId == -1) {
            tpLocId = tps.get(randomNum);
        }
        return new ExRequestTeleport(tpLocId);
    }

    public boolean isResRequested() {
        return _tpRequested;
    }

    public void setResRequested(boolean b) {
        _tpRequested = b;
    }

    public void initListeners() {
        clearListeners();
        addListener(_listeners);
    }

    public void setLastAction() {
        lastActionRequested = System.currentTimeMillis();
    }

    public long getLastAction() {
        return lastActionRequested;
    }

    public boolean isAutoPlayEnabled() {
        return _autoPlayEnabled;
    }

    public void setAutoPlayEnabled(boolean b) {
        _autoPlayEnabled = b;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int i) {
        locationId = i;
    }

    private boolean _areSkillsRequested;
    public boolean areSkillsRequested() {
        return _areSkillsRequested;
    }

    public void setSkillsRequested(boolean b) {
        _areSkillsRequested = b;
    }

    private final class PlayerListeners implements L2PlayerEventListener {

        private final L2Player _owner;

        public PlayerListeners(L2Player _owner) {
            this._owner = _owner;
        }

        @Override
        public void onPlayerEvent(L2PlayerEvent evt) {

        }

        @Override
        public void onPlayerEvent(L2PlayerEvent evt, int objId) {
            if (evt == L2PlayerEvent.Die) {
            } else if (evt == L2PlayerEvent.UserInfo) {
            } else if (evt == L2PlayerEvent.StatusUpdate) {
            }
        }

        @Override
        public void onPlayerEvent(L2PlayerEvent evt, L2Object objId) {
            if (evt == L2PlayerEvent.Die) {

            } else if (evt == L2PlayerEvent.UserInfo) {

            } else if (evt == L2PlayerEvent.StatusUpdate) {

            }
        }
    }
}
