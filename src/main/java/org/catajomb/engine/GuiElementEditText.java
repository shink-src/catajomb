package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Editable save-name text field widget.
 */
public class GuiElementEditText extends GuiElementClickable {
    private static final GuiEvent BUSY_ACTION = new GuiEvent(GuiEvent.GUI_ACTION_BUSY, 0);

    protected final StringBuilder outputText;
    protected final String initialText;
    protected final RenderableText renderableText;
    protected final GuiEvent textCompleteAction;
    protected final int maxTextLength;
    protected boolean enteringText = false;

    public GuiElementEditText(
            PlayerInput playerInput,
            int elementWidth,
            int elementHeight,
            StringBuilder outputText,
            String initialText,
            int maxTextLength,
            RenderableText renderableText,
            GuiEvent textCompleteAction) {
        super(playerInput, elementWidth, elementHeight);
        this.outputText = outputText;
        this.initialText = initialText;
        this.renderableText = renderableText;
        this.textCompleteAction = textCompleteAction;
        this.maxTextLength = maxTextLength;
    }

    @Override
    public GuiEvent processInput() {
        boolean isTextComplete = false;
        if (enabled) {
            KeyCode keyCode = playerInput.getFirstKeyPressed();
            GamepadButton buttonCode = playerInput.getFirstGameControllerButtonPressed();
            if (keyCode == KeyCode.RETURN || buttonCode == GamepadButton.SOUTH || isClicked()) {
                if (enteringText) {
                    if (outputText.length() > 0) {
                        isTextComplete = true;
                        enteringText = false;
                    }
                } else {
                    enteringText = true;
                    outputText.setLength(0);
                }
            } else {
                if (keyCode != KeyCode.UNKNOWN && keyCode.isSuitableForText() && outputText.length() < maxTextLength) {
                    outputText.append(keyCode.getKeyName());
                } else if (keyCode == KeyCode.BACKSPACE && outputText.length() > 0) {
                    outputText.setLength(outputText.length() - 1);
                } else if (keyCode == KeyCode.ESCAPE || buttonCode == GamepadButton.EAST) {
                    outputText.setLength(0);
                    enteringText = false;
                }
            }
        }

        return isTextComplete ? textCompleteAction : (enteringText ? BUSY_ACTION : getEvent());
    }

    @Override
    public void draw(IRenderer renderer) {
        int color = getMenuItemColor(selected, true);
        if (enteringText) {
            renderableText.leftAligned(outputText + "_", color, originX, originY);
        } else {
            renderableText.leftAligned(initialText, color, originX, originY);
        }
    }
}
