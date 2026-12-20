package org.catajomb;

import org.catajomb.engine.StringUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringUtilityTest {
    @Test
    void intToHexadecimal() {
        assertEquals("0x0", StringUtility.intToHexadecimal(0));
        assertEquals("0xA", StringUtility.intToHexadecimal(10));
        assertEquals("0xFFFF", StringUtility.intToHexadecimal(65535));
        assertEquals("0x10000", StringUtility.intToHexadecimal(65536));
    }
}
