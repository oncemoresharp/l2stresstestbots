package fw.connection.game.serverpackets;

import fw.connection.game.clientpackets.RequestAcquireSkill;
import fw.connection.game.clientpackets.Say2;
import fw.game.model.L2Player;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class AcquireSkillList extends L2GameServerPacket {

    long[][] _skills = null;

    @Override
    public void read() {
        int size = readH();
        _skills = new long[size][4];
        for (int i = 0; i < size; i++) {
            int skillId = readD();
            int skillLevel = readD();
            long skillSp = readQ();
            int getLevel = readC();

            _skills[i][0] = skillId;
            _skills[i][1] = skillLevel;
            _skills[i][2] = skillSp;
            _skills[i][3] = getLevel;

            int dualClass = readC();
            int isNew = readC();

            int itemSize = readC();
            for (int j = 0; j < itemSize; j++) {
                int itemId = readD();
                long itemCount = readQ();
            }

            int removeSize = readC();
            for (int j = 0; j < removeSize; j++) {
                int removeId = readD();
                int removeLvl = readD();
            }
        }
    }

    @Override
    public void excecute() {

        L2Player player = getPlayer();
        if (player == null) {
            return;
        }


        for (int i = 0; i < _skills.length; i++) {
            int skillId = (int) _skills[i][0];
            int skillLevel = (int) _skills[i][1];
            long skillSp = _skills[i][2];
            int getLevel = (int) _skills[i][3];

            if (player.getLevel() >= getLevel && player.getSp() >= skillSp) {
                player.sendPacket(new RequestAcquireSkill(skillId, skillLevel));
            }
        }
    }
}
