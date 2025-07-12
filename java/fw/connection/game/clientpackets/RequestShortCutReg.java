package fw.connection.game.clientpackets;

import fw.connection.game.serverpackets.L2GameServerPacket;

/**
 * @author sharp
 * t.me/sharp1que
 */
public class RequestShortCutReg extends L2GameClientPacket {

    int type;
    int slot;
    boolean isAutoUse;
    int id;
    int level;
    int subLevel;
    int characterType;

    public RequestShortCutReg(int type, int slot, boolean isAutoUse, int id, int level, int subLevel, int characterType) {
        this.type = type;
        this.slot = slot;
        this.isAutoUse = isAutoUse;
        this.id = id;
        this.level = level;
        this.subLevel = subLevel;
        this.characterType = characterType;
    }

    @Override
    public void excecute() {
        writeC(0x3D);

         writeD(type);
         writeD(slot);
         writeC(isAutoUse ? 1 : 0);
         writeD(id);
         writeH(level);
         writeH(subLevel);
         writeD(characterType);
    }
}
