package org.catajomb.cat3d;

import java.util.function.BooleanSupplier;
import org.catajomb.engine.ConsoleVariableInt;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementIntSelection;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;

public class GuiElementIntSelectionCat3D extends GuiElementIntSelection {
    private final RenderableTiles renderableTiles;
    private final BooleanSupplier flashIcon;

    public GuiElementIntSelectionCat3D(
            PlayerInput playerInput,
            ConsoleVariableInt cvarInt,
            int offsetXValue,
            int elementWidth,
            int elementHeight,
            RenderableText renderableText,
            RenderableTiles renderableTiles,
            BooleanSupplier flashIcon) {
        super(playerInput, cvarInt, offsetXValue, elementWidth, elementHeight, renderableText);
        this.renderableTiles = renderableTiles;
        this.flashIcon = flashIcon;
    }

    @Override
    public void draw(IRenderer renderer) {
        renderableTiles.drawListBullet(originX, originY, enabled, selected && flashIcon.getAsBoolean());
        renderableText.leftAligned(cvarInt.getNameInMenu(), selected ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED,
                originX + 8, originY + 1);
        String str = enabled ? Integer.toString(cvarInt.getValue()) : "Not support.";
        renderableText.leftAligned(str, selected ? EgaColor.EGA_LIGHT_GRAY : EgaColor.EGA_DARK_GRAY,
                originX + offsetXValue, originY + 1);
    }
}
