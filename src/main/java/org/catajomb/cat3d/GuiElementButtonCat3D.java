package org.catajomb.cat3d;

import java.util.function.BooleanSupplier;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementButton;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;

public class GuiElementButtonCat3D extends GuiElementButton {
    private final RenderableTiles renderableTiles;
    private final BooleanSupplier flashIcon;

    public GuiElementButtonCat3D(
            PlayerInput playerInput,
            String buttonLabel,
            int buttonWidth,
            int buttonHeight,
            GuiEvent guiEventWhenActivated,
            RenderableText renderableText,
            RenderableTiles renderableTiles,
            BooleanSupplier flashIcon) {
        super(playerInput, buttonLabel, buttonWidth, buttonHeight, guiEventWhenActivated, renderableText);
        this.renderableTiles = renderableTiles;
        this.flashIcon = flashIcon;
    }

    @Override
    public void draw(IRenderer renderer) {
        renderableTiles.drawListBullet(originX, originY, enabled, selected && flashIcon.getAsBoolean());
        renderableText.leftAligned(buttonLabel, selected ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED,
                originX + 8, originY + 1);
    }
}
