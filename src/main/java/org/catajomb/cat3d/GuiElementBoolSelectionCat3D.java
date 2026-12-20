package org.catajomb.cat3d;

import java.util.function.BooleanSupplier;
import org.catajomb.engine.ConsoleVariableBool;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementBoolSelection;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;

public class GuiElementBoolSelectionCat3D extends GuiElementBoolSelection {
    private final RenderableTiles renderableTiles;
    private final BooleanSupplier flashIcon;

    public GuiElementBoolSelectionCat3D(
            PlayerInput playerInput,
            ConsoleVariableBool cvarBool,
            int offsetXValue,
            int elementWidth,
            int elementHeight,
            RenderableText renderableText,
            RenderableTiles renderableTiles,
            BooleanSupplier flashIcon) {
        super(playerInput, cvarBool, offsetXValue, elementWidth, elementHeight, renderableText);
        this.renderableTiles = renderableTiles;
        this.flashIcon = flashIcon;
    }

    @Override
    public void draw(IRenderer renderer) {
        renderableTiles.drawListBullet(originX, originY, enabled, selected && flashIcon.getAsBoolean());
        renderableText.leftAligned(cvarBool.getNameInMenu(), selected ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED,
                originX + 8, originY + 1);
        String str = enabled ? cvarBool.getValueInMenu() : "Not support.";
        renderableText.leftAligned(str, selected ? EgaColor.EGA_LIGHT_GRAY : EgaColor.EGA_DARK_GRAY,
                originX + offsetXValue, originY + 1);
    }
}
