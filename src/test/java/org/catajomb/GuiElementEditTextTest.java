package org.catajomb;

import org.catajomb.engine.GuiElementEditText;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.input.KeyCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GuiElementEditTextTest extends GuiTestBase {
    @Test
    void enterTextAndPressEnter() {
        PlayerInput playerInput = new PlayerInput();
        StringBuilder outputText = new StringBuilder();
        GuiEvent completeEvent = new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, 2);
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());
        GuiElementEditText editText = new GuiElementEditText(
                playerInput, 100, 10, outputText, "Type text ...", 5, renderableText, completeEvent);

        assertEquals(GuiEvent.GUI_ACTION_NONE, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("Type text ...", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.C);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("C", outputText.toString());
        assertEquals("C_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.A);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("CA", outputText.toString());
        assertEquals("CA_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.T);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("CAT", outputText.toString());
        assertEquals("CAT_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.RETURN);
        GuiEvent finalEvent = editText.processInput();
        editText.draw(rendererStub);

        assertEquals("CAT", outputText.toString());
        assertEquals("Type text ...", renderableTextToString(renderableText));
        assertEquals(completeEvent.guiAction, finalEvent.guiAction);
        assertEquals(completeEvent.guiParameter, finalEvent.guiParameter);
    }

    @Test
    void clearTextWithBackspace() {
        PlayerInput playerInput = new PlayerInput();
        StringBuilder outputText = new StringBuilder();
        GuiEvent completeEvent = new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, 2);
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());
        GuiElementEditText editText = new GuiElementEditText(
                playerInput, 100, 10, outputText, "Type text ...", 5, renderableText, completeEvent);

        renderableText.reset();
        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.KEY_3);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("3", outputText.toString());
        assertEquals("3_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.D);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("3D", outputText.toString());
        assertEquals("3D_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.BACKSPACE);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("3", outputText.toString());
        assertEquals("3_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.BACKSPACE);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.BACKSPACE);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("_", renderableTextToString(renderableText));
    }

    @Test
    void cancelEditWithEsc() {
        PlayerInput playerInput = new PlayerInput();
        StringBuilder outputText = new StringBuilder();
        GuiEvent completeEvent = new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, 2);
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());
        GuiElementEditText editText = new GuiElementEditText(
                playerInput, 100, 10, outputText, "Type text ...", 5, renderableText, completeEvent);

        renderableText.reset();
        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);

        renderableText.reset();
        pressKey(playerInput, KeyCode.Z);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("Z", outputText.toString());
        assertEquals("Z_", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.ESCAPE);
        assertEquals(GuiEvent.GUI_ACTION_NONE, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("Type text ...", renderableTextToString(renderableText));
    }

    @Test
    void checkOtherKeysAreIgnored() {
        PlayerInput playerInput = new PlayerInput();
        StringBuilder outputText = new StringBuilder();
        GuiEvent completeEvent = new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, 2);
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());
        GuiElementEditText editText = new GuiElementEditText(
                playerInput, 100, 10, outputText, "Type text ...", 5, renderableText, completeEvent);

        renderableText.reset();
        pressKey(playerInput, KeyCode.UP);
        assertEquals(GuiEvent.GUI_ACTION_NONE, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("Type text ...", renderableTextToString(renderableText));

        renderableText.reset();
        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);

        renderableText.reset();
        pressKey(playerInput, KeyCode.RIGHT);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("_", renderableTextToString(renderableText));
    }

    @Test
    void checkMaxTextLength() {
        int maxTextLength = 5;
        PlayerInput playerInput = new PlayerInput();
        StringBuilder outputText = new StringBuilder();
        GuiEvent completeEvent = new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, 2);
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());
        GuiElementEditText editText = new GuiElementEditText(
                playerInput, 100, 10, outputText, "Type text ...", maxTextLength, renderableText, completeEvent);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);

        for (int i = 0; i < maxTextLength; i++) {
            pressKey(playerInput, KeyCode.A);
            assertEquals(GuiEvent.GUI_ACTION_BUSY, editText.processInput().guiAction);
            playerInput.clearAll();
        }

        renderableText.reset();
        editText.draw(rendererStub);
        assertEquals("AAAAA", outputText.toString());
        assertEquals("AAAAA_", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.B);
        editText.processInput();

        renderableText.reset();
        editText.draw(rendererStub);
        assertEquals("AAAAA", outputText.toString());
        assertEquals("AAAAA_", renderableTextToString(renderableText));
    }

    @Test
    void checkDisabled() {
        PlayerInput playerInput = new PlayerInput();
        StringBuilder outputText = new StringBuilder();
        GuiEvent completeEvent = new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, 2);
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());
        GuiElementEditText editText = new GuiElementEditText(
                playerInput, 100, 10, outputText, "Type text ...", 5, renderableText, completeEvent);

        editText.setEnabled(false);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_NONE, editText.processInput().guiAction);

        pressKey(playerInput, KeyCode.B);
        assertEquals(GuiEvent.GUI_ACTION_NONE, editText.processInput().guiAction);

        renderableText.reset();
        editText.draw(rendererStub);
        assertEquals("", outputText.toString());
        assertEquals("Type text ...", renderableTextToString(renderableText));
    }
}
