package org.catajomb;

import org.catajomb.engine.GuiElementButton;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.GuiMenu;
import org.catajomb.engine.GuiPage;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.input.KeyCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GuiMenuTest extends GuiTestBase {
    @Test
    void navigateThroughPages() {
        int pageId1 = 1;
        int pageId2 = 2;
        int pageId3 = 3;

        PlayerInput playerInput = new PlayerInput();
        RendererStub rendererStub = new RendererStub();
        RenderableText renderableText = new RenderableText(getDefaultFont());

        GuiMenu guiMenu = new GuiMenu(playerInput);

        GuiPage guiPage1 = new GuiPage(playerInput);
        guiPage1.setId(pageId1);
        guiPage1.addChild(new GuiElementButton(playerInput, "Button on first page", 30, 10,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, pageId2), renderableText), 0, 0, pageId1);
        guiMenu.addChild(guiPage1, 0, 0, 0);

        GuiPage guiPage2 = new GuiPage(playerInput);
        guiPage2.setId(pageId2);
        guiPage2.addChild(new GuiElementButton(playerInput, "Button on second page", 30, 10,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, pageId3), renderableText), 0, 0, pageId2);
        guiMenu.addChild(guiPage2, 0, 0, 0);

        GuiPage guiPage3 = new GuiPage(playerInput);
        guiPage3.setId(pageId3);
        guiPage3.addChild(new GuiElementButton(playerInput, "Button on third page", 30, 10,
                new GuiEvent(GuiEvent.GUI_ACTION_NONE, 0), renderableText), 0, 0, pageId3);
        guiMenu.addChild(guiPage3, 0, 0, 0);

        assertEquals(GuiEvent.GUI_ACTION_NONE, guiMenu.processInput().guiAction);

        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on first page", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_NONE, guiMenu.processInput().guiAction);
        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on second page", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.RETURN);
        assertEquals(GuiEvent.GUI_ACTION_NONE, guiMenu.processInput().guiAction);
        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on third page", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.ESCAPE);
        assertEquals(GuiEvent.GUI_ACTION_NONE, guiMenu.processInput().guiAction);
        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on second page", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.ESCAPE);
        assertEquals(GuiEvent.GUI_ACTION_NONE, guiMenu.processInput().guiAction);
        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on first page", renderableTextToString(renderableText));

        pressKey(playerInput, KeyCode.ESCAPE);
        assertEquals(GuiEvent.GUI_ACTION_CLOSE, guiMenu.processInput().guiAction);
        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on first page", renderableTextToString(renderableText));

        guiMenu.open(pageId2);
        renderableText.reset();
        guiMenu.draw(rendererStub);
        assertEquals("Button on second page", renderableTextToString(renderableText));
    }
}
