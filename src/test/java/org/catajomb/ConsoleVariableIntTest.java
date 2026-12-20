package org.catajomb;

import org.catajomb.engine.ConsoleVariableInt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleVariableIntTest {
    @Test
    void checkNaming() {
        ConsoleVariableInt var = new ConsoleVariableInt("MenuName", "ConfigFileName", -2, 6, 5);
        assertEquals("MenuName", var.getNameInMenu());
        assertEquals("ConfigFileName", var.getNameInConfigFile());
    }

    @Test
    void checkAssignment() {
        ConsoleVariableInt var = new ConsoleVariableInt("MenuName", "ConfigFileName", -2, 6, 5);
        assertEquals(5, var.getValue());
        var.increase();
        assertEquals(6, var.getValue());
        var.increase();
        assertEquals(6, var.getValue());
        var.setValue(-2);
        assertEquals(-2, var.getValue());
        var.decrease();
        assertEquals(-2, var.getValue());
        var.setValue(-3);
        assertEquals(-2, var.getValue());
        var.setValue(7);
        assertEquals(6, var.getValue());
        var.setToDefault();
        assertEquals(5, var.getValue());
    }

    @Test
    void checkSerialization() {
        ConsoleVariableInt var = new ConsoleVariableInt("MenuName", "ConfigFileName", -30, 200, 5);
        assertEquals("5", var.serialize());
        var.setValue(-27);
        assertEquals("-27", var.serialize());
        var.setValue(189);
        assertEquals("189", var.serialize());
    }

    @Test
    void checkDeserialization() {
        ConsoleVariableInt var = new ConsoleVariableInt("MenuName", "ConfigFileName", -2, 50, 5);
        var.deserialize("-1");
        assertEquals(-1, var.getValue());
        var.deserialize("-3");
        assertEquals(-2, var.getValue());
        var.deserialize("44");
        assertEquals(44, var.getValue());
        var.deserialize("51");
        assertEquals(50, var.getValue());
        var.deserialize("abc");
        assertEquals(0, var.getValue());
        var.deserialize("10000000000000");
        assertEquals(0, var.getValue());
    }
}
