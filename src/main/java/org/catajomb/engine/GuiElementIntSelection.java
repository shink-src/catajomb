package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Integer slider widget backed by a ConsoleVariableInt.
 */
public class GuiElementIntSelection extends GuiElementClickable {
    protected final ConsoleVariableInt cvarInt;
    protected final int offsetXValue;
    protected final RenderableText renderableText;

    public GuiElementIntSelection(
            PlayerInput playerInput,
            ConsoleVariableInt cvarInt,
            int offsetXValue,
            int elementWidth,
            int elementHeight,
            RenderableText renderableText) {
        super(playerInput, elementWidth, elementHeight);
        this.cvarInt = cvarInt;
        this.offsetXValue = offsetXValue;
        this.renderableText = renderableText;
    }

    @Override
    public GuiEvent processInput() {
        if (enabled) {
            boolean isLeftJustActivated = playerInput.isKeyJustPressed(KeyCode.LEFT)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_LEFT)
                    || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.LEFTX)
                    || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.RIGHTX);
            boolean isRightJustActivated = playerInput.isKeyJustPressed(KeyCode.RIGHT)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_RIGHT)
                    || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.LEFTX)
                    || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.RIGHTX)
                    || isClicked();
            if (isLeftJustActivated) {
                cvarInt.decrease();
            } else if (isRightJustActivated) {
                cvarInt.increase();
            }
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        int color = getMenuItemColor(selected, enabled);
        renderableText.leftAligned(cvarInt.getNameInMenu(), color, originX, originY);
        String valueStr = enabled ? Integer.toString(cvarInt.getValue()) : "Not supported";
        renderableText.leftAligned(valueStr, color, originX + offsetXValue, originY);
    }

    @Override
    public String getLabel() {
        return cvarInt.getNameInMenu();
    }
}
