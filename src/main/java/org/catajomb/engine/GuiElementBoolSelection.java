package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Toggle widget backed by a ConsoleVariableBool.
 */
public class GuiElementBoolSelection extends GuiElementClickable {
    private final ConsoleVariableBool cvarBool;
    private final int offsetXValue;
    private final RenderableText renderableText;

    public GuiElementBoolSelection(
            PlayerInput playerInput,
            ConsoleVariableBool cvarBool,
            int offsetXValue,
            int elementWidth,
            int elementHeight,
            RenderableText renderableText) {
        super(playerInput, elementWidth, elementHeight);
        this.cvarBool = cvarBool;
        this.offsetXValue = offsetXValue;
        this.renderableText = renderableText;
    }

    @Override
    public GuiEvent processInput() {
        boolean isJustActivated = playerInput.isKeyJustPressed(KeyCode.RETURN)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)
                || isClicked();
        if (enabled && isJustActivated) {
            cvarBool.toggle();
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        int color = getMenuItemColor(selected, enabled);
        renderableText.leftAligned(cvarBool.getNameInMenu(), color, originX, originY);
        String valueStr = enabled ? cvarBool.getValueInMenu() : "Not supported";
        renderableText.leftAligned(valueStr, color, originX + offsetXValue, originY);
    }

    @Override
    public String getLabel() {
        return cvarBool.getNameInMenu();
    }
}
