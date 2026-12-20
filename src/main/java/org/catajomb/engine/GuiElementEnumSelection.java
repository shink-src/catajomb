package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Multi-choice widget backed by a ConsoleVariableEnum.
 */
public class GuiElementEnumSelection extends GuiElementClickable {
    private final ConsoleVariableEnum cvarEnum;
    private final int offsetXValue;
    private final RenderableText renderableText;

    public GuiElementEnumSelection(
            PlayerInput playerInput,
            ConsoleVariableEnum cvarEnum,
            int offsetXValue,
            int elementWidth,
            int elementHeight,
            RenderableText renderableText) {
        super(playerInput, elementWidth, elementHeight);
        this.cvarEnum = cvarEnum;
        this.offsetXValue = offsetXValue;
        this.renderableText = renderableText;
    }

    @Override
    public GuiEvent processInput() {
        boolean isJustActivated = playerInput.isKeyJustPressed(KeyCode.RETURN)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)
                || isClicked();
        if (enabled && isJustActivated) {
            cvarEnum.next();
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        int color = getMenuItemColor(selected, enabled);
        renderableText.leftAligned(cvarEnum.getNameInMenu(), color, originX, originY);
        String valueStr = enabled ? cvarEnum.getValueInMenu() : "Not supported";
        renderableText.leftAligned(valueStr, color, originX + offsetXValue, originY);
    }

    @Override
    public String getLabel() {
        return cvarEnum.getNameInMenu();
    }
}
