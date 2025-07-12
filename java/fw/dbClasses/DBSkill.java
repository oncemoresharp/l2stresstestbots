package fw.dbClasses;

public class DBSkill {
    private String name = "none", icon = "none";
    private int auto_use_type = 0;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getAutoUseType() {
        return auto_use_type;
    }

    public void setAutoUseType(int auto_use_type) {
        this.auto_use_type = auto_use_type;
    }

    @Override
    public String toString() {
        return "DBSkill{" +
                "name='" + name + '\'' +
                ", icon='" + icon + '\'' +
                ", auto_use_type=" + auto_use_type +
                '}';
    }
}
