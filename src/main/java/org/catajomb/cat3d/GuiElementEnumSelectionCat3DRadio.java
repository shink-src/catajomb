package org.catajomb.cat3d;

import java.util.List;
import java.util.function.BooleanSupplier;
import org.catajomb.engine.ConsoleVariableEnum;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;
import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

public class GuiElementEnumSelectionCat3DRadio extends GuiElementEnumSelectionCat3D {
    private final List<String> enumNames;
    private int elementSelected = 0;

    public GuiElementEnumSelectionCat3DRadio(
            PlayerInput playerInput,
            ConsoleVariableEnum cvarEnum,
            int elementWidth,
            int elementHeight,
            RenderableText renderableText,
            RenderableTiles renderableTiles,
            BooleanSupplier flashIcon,
            List<String> enumNames) {
        super(playerInput, cvarEnum, 0, elementWidth, elementHeight, renderableText, renderableTiles, flashIcon);
        this.enumNames = enumNames;
    }

    @Override
    public GuiEvent processInput() {
        if (enabled) {
            if (playerInput.isKeyJustPressed(KeyCode.RETURN)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)) {
                cvarEnum.setItemIndex(elementSelected);
            } else if (playerInput.isKeyJustPressed(KeyCode.DOWN)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_DOWN)
                    || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.LEFTY)
                    || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.RIGHTY)) {
                elementSelected = (elementSelected == enumNames.size() - 1) ? 0 : (elementSelected + 1);
            } else if (playerInput.isKeyJustPressed(KeyCode.UP)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_UP)
                    || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.LEFTY)
                    || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.RIGHTY)) {
                elementSelected = (elementSelected == 0) ? (enumNames.size() - 1) : (elementSelected - 1);
            } else if (playerInput.isMouseButtonJustPressed(MouseButton.LEFT)) {
                cvarEnum.setItemIndex(elementSelected);
            } else {
                for (int element = 0; element < enumNames.size(); element++) {
                    if (isMouseHoveringAboveHorizontalArea(originY + (element * 8), 8)) {
                        elementSelected = element;
                    }
                }
            }
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        int settingActive = cvarEnum.getItemIndex();
        for (int element = 0; element < enumNames.size(); element++) {
            boolean elementIsSet = (settingActive == element);
            boolean elementIsSelected = (elementSelected == element);
            boolean elementIsFlashing = elementIsSelected && flashIcon.getAsBoolean();
            renderableTiles.drawRadioButton(originX, originY + (element * 8), elementIsSet, elementIsFlashing);
            renderableText.leftAligned(enumNames.get(element),
                    elementIsSelected ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED,
                    originX + 8, originY + 1 + (element * 8));
        }
    }
}
