package fw.connection.game.serverpackets;

import fw.connection.game.CLIENT_STATE;
import fw.connection.game.clientpackets.CharacterSelected;
import fw.connection.game.clientpackets.RequestNewCharacter;
import fw.game.model.CharSelectInfoPackage;

public class CharSelectInfo extends L2GameServerPacket {

    private CharSelectInfoPackage[] charSelectInfoPackages;

    @Override
    public void read() {
        int size = readD(), oid;
        String name;
        charSelectInfoPackages = new CharSelectInfoPackage[size];

		readD();
		readC();
		readC();
		readD();
		readC();
		readC();

        for (int i = 0; i < size; i++) {
            name = readS();
            oid = readD();
            charSelectInfoPackages[i] = new CharSelectInfoPackage(oid, name);

            readS();//_loginName
            charSelectInfoPackages[i].setSessionId(readD());
            charSelectInfoPackages[i].setClanId(readD());
            readD(); // ??

            charSelectInfoPackages[i].setSex(readD());
            charSelectInfoPackages[i].setRace(readD());

            charSelectInfoPackages[i].setClassId(readD());

            readD(); // active ??

            readD(); // x
            readD(); // y
            readD(); // z

            charSelectInfoPackages[i].setCurrentHp(readF()); // hp cur
            charSelectInfoPackages[i].setCurrentMp(readF()); // mp cur

            charSelectInfoPackages[i].setSp(readD());
            charSelectInfoPackages[i].setExp(readQ());
            charSelectInfoPackages[i].setLevel(readD());

            charSelectInfoPackages[i].setKarma(readD()); // karma
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();

            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();

            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();
            readD();

            charSelectInfoPackages[i].setHairStyle(readD());
            charSelectInfoPackages[i].setHairColor(readD());
            charSelectInfoPackages[i].setFace(readD());

            charSelectInfoPackages[i].setMaxHp((int) readF()); // hp max
            charSelectInfoPackages[i].setMaxMp((int) readF()); // mp max

            charSelectInfoPackages[i].setDeleteTimer(readD());

            charSelectInfoPackages[i].setClassId(readD());

            readD(); // c3 auto-select char

            readC();//EnchantEffect

            charSelectInfoPackages[i].setAugmentationId(readD());

        }

        for (int i = 0; i < _buf.remaining(); i++) {
            readC();
        }
    }

    @Override
    public void excecute() {
        int characterCount = charSelectInfoPackages.length;

        if (characterCount == 0) {
            getClient().sendPacket(new RequestNewCharacter());
        } else {
            getClient().sendPacket(new CharacterSelected(characterCount - 1));
        }
    }

}
