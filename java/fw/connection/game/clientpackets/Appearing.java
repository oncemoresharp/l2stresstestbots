package fw.connection.game.clientpackets;

import fw.game.model.L2Player;

public class Appearing extends L2GameClientPacket {

    L2Player _char;

    public Appearing(L2Player _char) {
        this._char = _char;
    }

    @Override
    public void excecute() {
        writeC(0x3A);

        _char.setAutoPlayEnabled(false);
        _char.setIsTeleporting(false);
//        System.out.println("Appearing excecuted for " + _char.getName());
    }

}
