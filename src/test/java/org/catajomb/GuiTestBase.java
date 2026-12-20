package org.catajomb;

import org.catajomb.engine.DefaultFont;
import org.catajomb.engine.Font;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.input.KeyCode;

/**
 * Shared helper methods for GUI widget unit tests.
 */
public abstract class GuiTestBase {
    protected static Font getDefaultFont() {
        RendererStub rendererStub = new RendererStub();
        return DefaultFont.get(rendererStub, 10);
    }

    protected static String renderableTextToString(RenderableText renderableText) {
        StringBuilder sb = new StringBuilder();
        for (RenderableText.RenderableCharacter ch : renderableText.getText()) {
            sb.append((char) (ch.imageIndex() & 0xFF));
        }
        return sb.toString();
    }

    protected static void pressKey(PlayerInput playerInput, KeyCode key) {
        playerInput.clearAll();
        playerInput.setKeyPressed(key, true);
    }
}
