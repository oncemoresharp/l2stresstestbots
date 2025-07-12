package fw.connection.game.serverpackets;

import fw.game.model.L2Skill;

import java.util.ArrayList;

public class AbnormalStatusUpdate extends L2GameServerPacket {

    private ArrayList<L2Skill> _list = new ArrayList<L2Skill>();

    @Override
    public void read() {
        int size = readH();
        for (int i = 0; i < size; i++) {
            L2Skill _skill = new L2Skill();

            _skill.setSkillId(readD());
            _skill.setLevel(readH());
            readH();
            int abnormalType = readD();
            int remainingTime = readH();
            if (remainingTime == Short.MAX_VALUE) {
                remainingTime = readD();
            }
            _skill.setAbnormalType(abnormalType);
            _skill.setInitBuff(remainingTime);
            _list.add(_skill);
        }

        while (_buf.remaining() > 0) {
            _buf.get();
        }
    }

    @Override
    public void excecute() {
        getPlayer().getBuffs().clear();

        if (_list.isEmpty())
            return;

        for (L2Skill _s : _list)
            getPlayer().getBuffs().add(_s);
    }

}
