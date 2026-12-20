package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Container page of positioned GUI elements handling back/close navigation.
 */
public class GuiPage extends GuiElementBase {
    private record PageElement(GuiElementBase element, int offsetX, int offsetY) {
    }

    private static final GuiEvent CLOSE_EVENT = new GuiEvent(GuiEvent.GUI_ACTION_CLOSE, 0);

    private final List<PageElement> elements = new ArrayList<>();

    public GuiPage(PlayerInput playerInput) {
        super(playerInput);
    }

    @Override
    public GuiEvent processInput() {
        for (PageElement pageElement : elements) {
            GuiEvent elementGuiEvent = pageElement.element().processInput();
            if (elementGuiEvent.guiAction != GuiEvent.GUI_ACTION_NONE) {
                return elementGuiEvent;
            }
        }

        boolean isJustClosed = playerInput.isKeyJustPressed(KeyCode.ESCAPE)
                || playerInput.isMouseButtonJustPressed(MouseButton.RIGHT)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.EAST)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.START);
        if (isJustClosed) {
            return CLOSE_EVENT;
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        for (PageElement pageElement : elements) {
            pageElement.element().draw(renderer);
        }
    }

    @Override
    public void addChild(GuiElementBase child, int offsetX, int offsetY, int parentId) {
        if (parentId == getId() || parentId == 0) {
            elements.add(new PageElement(child, offsetX, offsetY));
            child.setOrigin(offsetX, offsetY);
        } else {
            for (PageElement pageElement : elements) {
                pageElement.element().addChild(child, offsetX, offsetY, parentId);
            }
        }
    }

    @Override
    public void setEnabled(boolean enabled, int id) {
        if (id == getId() || id == 0) {
            this.enabled = enabled;
        } else {
            for (PageElement pageElement : elements) {
                pageElement.element().setEnabled(enabled, id);
            }
        }
    }
}
