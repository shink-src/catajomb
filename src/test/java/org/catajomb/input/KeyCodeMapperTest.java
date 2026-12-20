package org.catajomb.input;

import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

import static org.junit.jupiter.api.Assertions.*;

class KeyCodeMapperTest {
    @Test
    void roundTripGlfwKeyCodes() {
        for (KeyCode code : KeyCode.values()) {
            if (code == KeyCode.UNKNOWN) {
                continue;
            }
            int glfw = GlfwKeyMapper.toGlfwKey(code);
            assertNotEquals(GLFW.GLFW_KEY_UNKNOWN, glfw, "Missing GLFW mapping for " + code);
            assertEquals(code, GlfwKeyMapper.toKeyCode(glfw), "Round-trip failed for " + code);
        }
    }

    @Test
    void sdlCompatibleKeyNames() {
        assertEquals(KeyCode.UP, KeyCode.fromName("Up"));
        assertEquals(KeyCode.RCTRL, KeyCode.fromName("Right Ctrl"));
        assertEquals(KeyCode.RSHIFT, KeyCode.fromName("Right Shift"));
        assertEquals(KeyCode.RALT, KeyCode.fromName("Right Alt"));
        assertEquals(KeyCode.SPACE, KeyCode.fromName("space"));
        assertEquals(KeyCode.A, KeyCode.fromName("A"));
        assertEquals(KeyCode.KEY_0, KeyCode.fromName("0"));
        assertEquals(KeyCode.F10, KeyCode.fromName("F10"));
        assertEquals(KeyCode.UNKNOWN, KeyCode.fromName("NonExistentKey"));
        assertEquals("Right Ctrl", KeyCode.RCTRL.getKeyName());
    }
}
