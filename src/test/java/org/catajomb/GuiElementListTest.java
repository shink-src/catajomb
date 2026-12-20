package org.catajomb;

import org.catajomb.engine.GuiElementButton;
import org.catajomb.engine.GuiElementList;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.input.KeyCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GuiElementListTest extends GuiTestBase {
    @Test
    void scrollThroughListThatFitsOnScreen() {
        int actionFirst = 1;
        int actionSecond = 2;
        int actionThird = 3;
        int soundWhenBrowsing = 13;

        PlayerInput playerInput = new PlayerInput();
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());

        GuiElementList list = new GuiElementList(playerInput, 4, 120, 16, null, soundWhenBrowsing);
        list.addChild(new GuiElementButton(playerInput, "First button", 30, 10, new GuiEvent(actionFirst, 0), renderableText));
        list.addChild(new GuiElementButton(playerInput, "Second button", 30, 10, new GuiEvent(actionSecond, 0), renderableText));
        list.addChild(new GuiElementButton(playerInput, "Third button", 30, 10, new GuiEvent(actionThird, 0), renderableText));

        assertEquals(GuiEvent.GUI_ACTION_NONE, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("First buttonSecond buttonThird button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionFirst, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionSecond, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionThird, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("First buttonSecond buttonThird button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionFirst, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.UP);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionThird, list.processInput().guiAction);
    }

    @Test
    void scrollThroughListThatDoesNotFitOnScreen() {
        int actionFirst = 1;
        int actionSecond = 2;
        int actionThird = 3;
        int actionFourth = 4;
        int soundWhenBrowsing = 13;

        PlayerInput playerInput = new PlayerInput();
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());

        GuiElementList list = new GuiElementList(playerInput, 3, 120, 16, null, soundWhenBrowsing);
        list.addChild(new GuiElementButton(playerInput, "First button", 30, 10, new GuiEvent(actionFirst, 0), renderableText));
        list.addChild(new GuiElementButton(playerInput, "Second button", 30, 10, new GuiEvent(actionSecond, 0), renderableText));
        list.addChild(new GuiElementButton(playerInput, "Third button", 30, 10, new GuiEvent(actionThird, 0), renderableText));
        list.addChild(new GuiElementButton(playerInput, "Fourth button", 30, 10, new GuiEvent(actionFourth, 0), renderableText));

        assertEquals(GuiEvent.GUI_ACTION_NONE, list.processInput().guiAction);

        list.draw(rendererStub);
        assertEquals("First buttonSecond buttonThird button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionFirst, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.UP);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("Second buttonThird buttonFourth button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionFourth, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("First buttonSecond buttonThird button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionSecond, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(actionThird, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("First buttonSecond buttonThird button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.DOWN);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("Second buttonThird buttonFourth button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.UP);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        pressKey(playerInput, KeyCode.UP);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("Second buttonThird buttonFourth button", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.UP);
        assertEquals(GuiEvent.GUI_ACTION_PLAY_SOUND, list.processInput().guiAction);

        renderableText.reset();
        list.draw(rendererStub);
        assertEquals("First buttonSecond buttonThird button", renderableTextToString(renderableText));
    }
}
