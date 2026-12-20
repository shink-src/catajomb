package org.catajomb;

import java.util.List;
import org.catajomb.engine.ConsoleVariableEnum;
import org.catajomb.engine.ConsoleVariableEnum.EnumItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleVariableEnumTest {
    private static final int ITEM_ID_FIRST = 0;
    private static final int ITEM_ID_SECOND = 1;
    private static final int ITEM_ID_THIRD = 2;

    private static final List<EnumItem> TEST_ITEMS = List.of(
            new EnumItem("FirstItemNameInMenu", "FirstItemNameInConfig", "FirstItemNameInConfigAlt"),
            new EnumItem("SecondItemNameInMenu", "SecondItemNameInConfig", "SecondItemNameInConfigAlt"),
            new EnumItem("ThirdItemNameInMenu", "ThirdItemNameInConfig", "ThirdItemNameInConfigAlt"));

    @Test
    void checkNaming() {
        ConsoleVariableEnum var = new ConsoleVariableEnum("MenuName", "ConfigFileName", TEST_ITEMS, ITEM_ID_THIRD);
        assertEquals("MenuName", var.getNameInMenu());
        assertEquals("ConfigFileName", var.getNameInConfigFile());
        assertEquals(TEST_ITEMS.get(ITEM_ID_THIRD).itemNameInMenu(), var.getValueInMenu());
    }

    @Test
    void checkAssignment() {
        ConsoleVariableEnum var = new ConsoleVariableEnum("MenuName", "ConfigFileName", TEST_ITEMS, ITEM_ID_THIRD);
        var.next();
        assertEquals(ITEM_ID_FIRST, var.getItemIndex());
        assertEquals(TEST_ITEMS.get(ITEM_ID_FIRST).itemNameInMenu(), var.getValueInMenu());
        var.next();
        assertEquals(ITEM_ID_SECOND, var.getItemIndex());
        assertEquals(TEST_ITEMS.get(ITEM_ID_SECOND).itemNameInMenu(), var.getValueInMenu());
        var.setItemIndex(ITEM_ID_THIRD);
        assertEquals(ITEM_ID_THIRD, var.getItemIndex());
        assertEquals(TEST_ITEMS.get(ITEM_ID_THIRD).itemNameInMenu(), var.getValueInMenu());
        var.setItemIndex(ITEM_ID_THIRD + 1);
        assertEquals(ITEM_ID_THIRD, var.getItemIndex());
        var.setItemIndex(ITEM_ID_FIRST);
        assertEquals(ITEM_ID_FIRST, var.getItemIndex());
        assertEquals(TEST_ITEMS.get(ITEM_ID_FIRST).itemNameInMenu(), var.getValueInMenu());
        var.setToDefault();
        assertEquals(ITEM_ID_THIRD, var.getItemIndex());
        assertEquals(TEST_ITEMS.get(ITEM_ID_THIRD).itemNameInMenu(), var.getValueInMenu());
    }

    @Test
    void checkSerialization() {
        ConsoleVariableEnum var = new ConsoleVariableEnum("MenuName", "ConfigFileName", TEST_ITEMS, ITEM_ID_THIRD);
        assertEquals(TEST_ITEMS.get(ITEM_ID_THIRD).itemNameInConfig(), var.serialize());
        var.setItemIndex(ITEM_ID_FIRST);
        assertEquals(TEST_ITEMS.get(ITEM_ID_FIRST).itemNameInConfig(), var.serialize());
    }

    @Test
    void checkDeserialization() {
        ConsoleVariableEnum var = new ConsoleVariableEnum("MenuName", "ConfigFileName", TEST_ITEMS, ITEM_ID_THIRD);
        var.deserialize(TEST_ITEMS.get(ITEM_ID_FIRST).itemNameInConfig());
        assertEquals(ITEM_ID_FIRST, var.getItemIndex());
        var.deserialize(TEST_ITEMS.get(ITEM_ID_THIRD).itemNameInConfigAlt());
        assertEquals(ITEM_ID_THIRD, var.getItemIndex());
        var.deserialize("Garbage");
        assertEquals(ITEM_ID_THIRD, var.getItemIndex());
    }
}
