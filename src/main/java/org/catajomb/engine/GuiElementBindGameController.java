package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Game controller button / trigger binding widget.
 */
public class GuiElementBindGameController extends GuiElementClickable {
    protected final ControlsMap controlsMap;
    protected final ControlAction controlAction;
    protected final int offsetXValue;
    protected final RenderableText renderableText;
    protected boolean waitingForGameController = false;

    public GuiElementBindGameController(
            PlayerInput playerInput,
            int elementWidth,
            int elementHeight,
            ControlsMap controlsMap,
            ControlAction controlAction,
            int offsetXValue,
            RenderableText renderableText) {
        super(playerInput, elementWidth, elementHeight);
        this.controlsMap = controlsMap;
        this.controlAction = controlAction;
        this.offsetXValue = offsetXValue;
        this.renderableText = renderableText;
    }

    @Override
    public GuiEvent processInput() {
        if (enabled) {
            if (waitingForGameController) {
                GamepadButton button = playerInput.getFirstGameControllerButtonPressed();
                if (button != null && controlsMap.assignActionToGameControllerButton(controlAction, button)) {
                    waitingForGameController = false;
                } else {
                    GamepadAxis axis = playerInput.getFirstGameControllerAxisPressed();
                    if (axis != null && controlsMap.assignActionToGameControllerAxis(controlAction, axis)) {
                        waitingForGameController = false;
                    }
                }
            } else {
                if (playerInput.isKeyJustPressed(KeyCode.RETURN)
                        || isClicked()
                        || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)) {
                    waitingForGameController = true;
                    setEvent(GuiEvent.GUI_ACTION_KEY_BINDING, 0);
                } else {
                    setEvent(GuiEvent.GUI_ACTION_NONE, 0);
                }
            }
        } else {
            setEvent(GuiEvent.GUI_ACTION_NONE, 0);
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        String actionLabel = controlAction.getLabel();
        int color = getMenuItemColor(selected, enabled);
        renderableText.leftAligned(actionLabel, color, originX, originY);
        if (waitingForGameController && selected) {
            renderableText.leftAligned("< Press button to bind >", EgaColor.EGA_BRIGHT_CYAN,
                    originX + offsetXValue, originY);
        } else {
            renderableText.leftAligned(controlsMap.getGameControllerStringFromAction(controlAction), color,
                    originX + offsetXValue, originY);
        }
    }

    @Override
    public String getLabel() {
        return controlAction.getLabel();
    }
}
