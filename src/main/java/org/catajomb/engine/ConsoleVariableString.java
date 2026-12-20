package org.catajomb.engine;

public class ConsoleVariableString extends ConsoleVariable {
    private String value;
    private final String defaultValue;

    public ConsoleVariableString(String nameInMenu, String nameInConfigFile, String defaultValue) {
        super(nameInMenu, nameInConfigFile);
        this.value = defaultValue;
        this.defaultValue = defaultValue;
    }

    @Override
    public String serialize() {
        return value;
    }

    @Override
    public void deserialize(String str) {
        value = str;
    }

    @Override
    public void setToDefault() {
        value = defaultValue;
    }

    public String get() {
        return value;
    }

    public void set(String value) {
        this.value = value;
    }
}
