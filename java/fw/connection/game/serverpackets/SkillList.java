package fw.connection.game.serverpackets;

import java.util.ArrayList;

import fw.connection.game.clientpackets.ExActivateAutoShortcut;
import fw.connection.game.clientpackets.RequestShortCutReg;
import fw.connection.game.clientpackets.RequestSkillCoolTime;
import fw.game.model.L2Player;
import fw.game.model.L2Skill;

public class SkillList extends L2GameServerPacket {
	
	private ArrayList<L2Skill> _skills;

	@Override
	public void read() {
		int size = readD();

		_skills = new ArrayList<>();

		for (int i = 0; i < size; i++) {
			boolean passive = (readD() == 1);
			int skillLevel = readH();
			int skillSubLevel = readH();
			int skillId = readD();
			int skilLReuseGroup = readD();
			boolean isDisabled = (readC() == 1);
			boolean canEnchant = (readC() == 1);


			L2Skill _c = new L2Skill();
			_c.setPassive(passive);
			_c.setLevel(skillLevel);
			_c.setSkillId(skillId);
			_skills.add(_c);
		}
		int lastLearnedSkill = readD();
		while (_buf.remaining() > 0) {
			_buf.get();
		}

//		System.out.println("SkillList: " + _buf.remaining()	+ " bytes left");
	}

	@Override
	public void excecute() {
		if (!getClient().getGameEngine().isReady()) {
			return;
		}

		L2Player player = getClient().getGameEngine().getActiveChar();
		if (player == null) {
			_log.info("SkillList: player == null, client: " + getClient().getGameEngine().getLogin());
			return;
		}
		player.setSkills(_skills);
		int skillsDone = 0;
		int perPage = 12;
		int page = 4; // (10 - 1) == 10 клиенте, старт с 0
		if (player.isDead()) {
//			System.out.println("Char is dead, skip auto skills");
			return;
		}
		for (L2Skill skill : _skills) {
			if (!skill.isPassive() && skill.isAutoCastable() && !player.isAutoSkill(skill.getSkillId())) {
				if (skill.getSkillId() == 1216 || skill.getName().toLowerCase().contains("лечение")) {
					continue;
				}
				skillsDone++;
				player.sendPacket(new RequestShortCutReg(2, (page * perPage) + skillsDone, true, skill.getSkillId(), skill.getLevel(), 0, 1));
				player.sendPacket(new ExActivateAutoShortcut((page * perPage) + skillsDone, true));
				player.addAutoSkill(skill);
			}
		}
		getClient().sendPacket(new RequestSkillCoolTime());
	}

}
