package org.catajomb.engine;

public class ConsoleVariableBool extends ConsoleVariable {
    private static final String ENABLED_STR = "Enabled";
    private static final String DISABLED_STR = "Disabled";

    private boolean enabled;
    private final boolean defaultValue;

    public ConsoleVariableBool(String nameInMenu, String nameInConfigFile, boolean defaultValue) {
        super(nameInMenu, nameInConfigFile);
        this.enabled = defaultValue;
        this.defaultValue = defaultValue;
    }

    @Override
    public String serialize() {
        return enabled ? ENABLED_STR : DISABLED_STR;
    }

    @Override
    public void deserialize(String str) {
        enabled = "true".equals(str) || ENABLED_STR.equals(str);
    }

    @Override
    public void setToDefault() {
        enabled = defaultValue;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void toggle() {
        enabled = !enabled;
    }

    public String getValueInMenu() {
        return enabled ? ENABLED_STR : DISABLED_STR;
    }
}
