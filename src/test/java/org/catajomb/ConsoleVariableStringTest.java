package org.catajomb;

import org.catajomb.engine.ConsoleVariableString;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleVariableStringTest {
    @Test
    void checkNaming() {
        ConsoleVariableString var = new ConsoleVariableString("MenuName", "ConfigFileName", "DefaultValue");
        assertEquals("MenuName", var.getNameInMenu());
        assertEquals("ConfigFileName", var.getNameInConfigFile());
        assertEquals("DefaultValue", var.get());
    }

    @Test
    void checkAssignment() {
        ConsoleVariableString var = new ConsoleVariableString("MenuName", "ConfigFileName", "DefaultValue");
        assertEquals("DefaultValue", var.get());
        String newValue = "New value with \\ and spaces";
        var.set(newValue);
        assertEquals(newValue, var.get());
        var.setToDefault();
        assertEquals("DefaultValue", var.get());
    }

    @Test
    void checkSerialization() {
        ConsoleVariableString var = new ConsoleVariableString("MenuName", "ConfigFileName", "DefaultValue");
        assertEquals("DefaultValue", var.serialize());
    }

    @Test
    void checkDeserialization() {
        ConsoleVariableString var = new ConsoleVariableString("MenuName", "ConfigFileName", "DefaultValue");
        String newValue = "New value with \\ and spaces";
        var.deserialize(newValue);
        assertEquals(newValue, var.get());
    }
}
