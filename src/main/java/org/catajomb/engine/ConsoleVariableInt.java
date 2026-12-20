package org.catajomb.engine;

public class ConsoleVariableInt extends ConsoleVariable {
    private final int minValue;
    private final int maxValue;
    private int value;
    private final int defaultValue;

    public ConsoleVariableInt(String nameInMenu, String nameInConfigFile, int minValue, int maxValue, int defaultValue) {
        super(nameInMenu, nameInConfigFile);
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.value = defaultValue;
        this.defaultValue = defaultValue;
    }

    @Override
    public String serialize() {
        return Integer.toString(value);
    }

    @Override
    public void deserialize(String str) {
        try {
            value = Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            value = 0;
        }
        clipValueToRange();
    }

    @Override
    public void setToDefault() {
        value = defaultValue;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
        clipValueToRange();
    }

    public void increase() {
        value++;
        clipValueToRange();
    }

    public void decrease() {
        value--;
        clipValueToRange();
    }

    private void clipValueToRange() {
        if (value < minValue) {
            value = minValue;
        }
        if (value > maxValue) {
            value = maxValue;
        }
    }
}
