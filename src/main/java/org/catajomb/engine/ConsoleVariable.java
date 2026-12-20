package org.catajomb.engine;

public class ConsoleVariable {
    protected final String nameInMenu;
    protected final String nameInConfigFile;

    public ConsoleVariable() {
        this("", "");
    }

    public ConsoleVariable(String nameInMenu, String nameInConfigFile) {
        this.nameInMenu = nameInMenu;
        this.nameInConfigFile = nameInConfigFile;
    }

    public String getNameInMenu() {
        return nameInMenu;
    }

    public String getNameInConfigFile() {
        return nameInConfigFile;
    }

    public String serialize() {
        return "";
    }

    public void deserialize(String str) {
    }

    public void setToDefault() {
    }
}
