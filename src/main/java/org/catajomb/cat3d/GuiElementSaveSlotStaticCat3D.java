package org.catajomb.cat3d;

import java.util.function.BooleanSupplier;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementButton;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;

public class GuiElementSaveSlotStaticCat3D extends GuiElementButton {
    private final BooleanSupplier flashIcon;

    public GuiElementSaveSlotStaticCat3D(
            PlayerInput playerInput,
            String buttonLabel,
            int buttonWidth,
            int buttonHeight,
            GuiEvent guiEventWhenActivated,
            RenderableText renderableText,
            BooleanSupplier flashIcon) {
        super(playerInput, buttonLabel, buttonWidth, buttonHeight, guiEventWhenActivated, renderableText);
        this.flashIcon = flashIcon;
    }

    @Override
    public void draw(IRenderer renderer) {
        boolean bright = selected && flashIcon.getAsBoolean();
        int color = bright ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED;
        renderableText.leftAligned(buttonLabel, color, originX + 2, originY + 2);
        renderer.render2DBar(originX, originY, 148, 1, color);
        renderer.render2DBar(originX, originY + 9, 148, 1, color);
        renderer.render2DBar(originX, originY + 1, 1, 8, color);
        renderer.render2DBar(originX + 147, originY + 1, 1, 8, color);
    }
}
