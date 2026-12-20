package org.catajomb.engine;

import org.catajomb.input.MouseButton;

/**
 * Base class for clickable GUI widgets with bounding-box hit testing.
 */
public class GuiElementClickable extends GuiElementBase {
    protected final int elementWidth;
    protected final int elementHeight;

    public GuiElementClickable(PlayerInput playerInput, int elementWidth, int elementHeight) {
        super(playerInput);
        this.elementWidth = elementWidth;
        this.elementHeight = elementHeight;
    }

    protected boolean isClicked() {
        int mouseX = playerInput.getMouseXPos();
        int mouseY = playerInput.getMouseYPos();
        return playerInput.isMouseButtonJustPressed(MouseButton.LEFT)
                && mouseX >= originX
                && mouseX < originX + elementWidth
                && mouseY >= originY
                && mouseY < originY + elementHeight;
    }

    protected boolean isMouseHoveringAboveHorizontalArea(int y, int height) {
        int mouseX = playerInput.getMouseXPos();
        int mouseY = playerInput.getMouseYPos();
        return mouseX >= originX
                && mouseX < originX + elementWidth
                && mouseY >= y
                && mouseY < y + height;
    }
}
