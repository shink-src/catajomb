package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Clickable / selectable button emitting a GuiEvent on activation.
 */
public class GuiElementButton extends GuiElementClickable {
    protected String buttonLabel;
    protected final GuiEvent guiEventWhenActivated;
    protected final RenderableText renderableText;

    public GuiElementButton(
            PlayerInput playerInput,
            String buttonLabel,
            int buttonWidth,
            int buttonHeight,
            GuiEvent guiEventWhenActivated,
            RenderableText renderableText) {
        super(playerInput, buttonWidth, buttonHeight);
        this.buttonLabel = buttonLabel;
        this.guiEventWhenActivated = guiEventWhenActivated;
        this.renderableText = renderableText;
    }

    @Override
    public GuiEvent processInput() {
        boolean isJustActivated = playerInput.isKeyJustPressed(KeyCode.RETURN)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)
                || isClicked();
        return (enabled && isJustActivated) ? guiEventWhenActivated : getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        renderableText.leftAligned(buttonLabel, getMenuItemColor(selected, enabled), originX, originY);
    }

    public void setLabel(String buttonLabel) {
        this.buttonLabel = buttonLabel;
    }

    @Override
    public String getLabel() {
        return buttonLabel;
    }
}
