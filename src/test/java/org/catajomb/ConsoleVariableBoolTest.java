package org.catajomb;

import org.catajomb.engine.ConsoleVariableBool;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleVariableBoolTest {
    @Test
    void checkNaming() {
        ConsoleVariableBool var = new ConsoleVariableBool("MenuName", "ConfigFileName", true);
        assertEquals("MenuName", var.getNameInMenu());
        assertEquals("ConfigFileName", var.getNameInConfigFile());
    }

    @Test
    void checkAssignment() {
        ConsoleVariableBool var = new ConsoleVariableBool("MenuName", "ConfigFileName", true);
        assertTrue(var.isEnabled());
        var.toggle();
        assertFalse(var.isEnabled());
        var.toggle();
        assertTrue(var.isEnabled());
        var.setEnabled(false);
        assertFalse(var.isEnabled());
        var.setToDefault();
        assertTrue(var.isEnabled());
    }

    @Test
    void checkSerialization() {
        ConsoleVariableBool var = new ConsoleVariableBool("MenuName", "ConfigFileName", true);
        assertEquals("Enabled", var.serialize());
        var.toggle();
        assertEquals("Disabled", var.serialize());
        var.deserialize("Disabled");
        assertFalse(var.isEnabled());
    }

    @Test
    void checkDeserialization() {
        ConsoleVariableBool var = new ConsoleVariableBool("MenuName", "ConfigFileName", true);
        var.deserialize("Disabled");
        assertFalse(var.isEnabled());
        var.deserialize("false");
        assertFalse(var.isEnabled());
        var.deserialize("Enabled");
        assertTrue(var.isEnabled());
        var.deserialize("true");
        assertTrue(var.isEnabled());
    }
}
