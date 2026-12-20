package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

/**
 * Key / mouse button binding widget.
 */
public class GuiElementBindKey extends GuiElementClickable {
    protected final ControlsMap controlsMap;
    protected final ControlAction controlAction;
    protected final int offsetXValue;
    protected final RenderableText renderableText;
    protected boolean waitingForKey = false;

    public GuiElementBindKey(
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
            if (waitingForKey) {
                KeyCode keyCode = playerInput.getFirstKeyPressed();
                if (keyCode != KeyCode.UNKNOWN && controlsMap.assignActionToKey(controlAction, keyCode)) {
                    waitingForKey = false;
                } else {
                    int buttonCode = playerInput.getFirstMouseButtonPressed();
                    if (buttonCode != MouseButton.NONE && controlsMap.assignActionToMouseButton(controlAction, buttonCode)) {
                        waitingForKey = false;
                    }
                }
            } else {
                if (playerInput.isKeyJustPressed(KeyCode.RETURN)
                        || isClicked()
                        || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)) {
                    waitingForKey = true;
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
        if (waitingForKey && selected) {
            renderableText.leftAligned("< Press key to bind >", EgaColor.EGA_BRIGHT_CYAN,
                    originX + offsetXValue, originY);
        } else {
            renderableText.leftAligned(controlsMap.getKeyStringFromAction(controlAction), color,
                    originX + offsetXValue, originY);
        }
    }

    @Override
    public String getLabel() {
        return controlAction.getLabel();
    }
}
