package org.catajomb.cat3d;

import java.util.function.BooleanSupplier;
import org.catajomb.engine.ControlAction;
import org.catajomb.engine.ControlsMap;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementBindGameController;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;

public class GuiElementBindGameControllerCat3D extends GuiElementBindGameController {
    private final RenderableTiles renderableTiles;
    private final BooleanSupplier flashIcon;

    public GuiElementBindGameControllerCat3D(
            PlayerInput playerInput,
            int elementWidth,
            int elementHeight,
            ControlsMap controlsMap,
            ControlAction controlAction,
            int offsetXValue,
            RenderableText renderableText,
            RenderableTiles renderableTiles,
            BooleanSupplier flashIcon) {
        super(playerInput, elementWidth, elementHeight, controlsMap, controlAction, offsetXValue, renderableText);
        this.renderableTiles = renderableTiles;
        this.flashIcon = flashIcon;
    }

    @Override
    public void draw(IRenderer renderer) {
        renderableTiles.drawListBullet(originX, originY, enabled, selected && flashIcon.getAsBoolean());
        String actionLabel = controlAction.getLabel();
        renderableText.leftAligned(actionLabel, selected ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED,
                originX + 8, originY + 1);
        if (waitingForGameController && selected) {
            renderableText.leftAligned("< Press key to bind >", EgaColor.EGA_LIGHT_GRAY,
                    originX + offsetXValue, originY + 1);
        } else {
            renderableText.leftAligned(controlsMap.getGameControllerStringFromAction(controlAction),
                    selected ? EgaColor.EGA_LIGHT_GRAY : EgaColor.EGA_DARK_GRAY,
                    originX + offsetXValue, originY + 1);
        }
    }
}
