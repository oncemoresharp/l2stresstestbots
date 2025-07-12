package fw.game.model;

public enum Race
{
    HUMAN(0),
    ELF(1),
    DARK_ELF(2),
    ORC(3),
    DWARF(4),
    KAMAEL(5),
    SYLPH(30);

    Race(int clientId) {
        _clientId = clientId;
    }

    private final int _clientId;
    public int getClientId() {
        return _clientId;
    }
}