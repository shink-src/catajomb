package org.catajomb.cat3d;

import java.util.function.BooleanSupplier;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementEditText;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;

public class GuiElementSaveSlotEditableCat3D extends GuiElementEditText {
    private final BooleanSupplier flashIcon;
    private final GuiPageFrameCat3D pageFrame;

    public GuiElementSaveSlotEditableCat3D(
            PlayerInput playerInput,
            int elementWidth,
            int elementHeight,
            StringBuilder outputText,
            String initialText,
            int maxTextLength,
            RenderableText renderableText,
            GuiEvent textCompleteAction,
            BooleanSupplier flashIcon,
            GuiPageFrameCat3D pageFrame) {
        super(playerInput, elementWidth, elementHeight, outputText, initialText, maxTextLength,
                renderableText, textCompleteAction);
        this.flashIcon = flashIcon;
        this.pageFrame = pageFrame;
    }

    @Override
    public void draw(IRenderer renderer) {
        boolean bright = selected && flashIcon.getAsBoolean();
        int color = bright ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED;
        if (enteringText) {
            renderableText.leftAligned(outputText + "_", color, originX + 2, originY + 2);
        } else {
            renderableText.leftAligned(initialText, color, originX + 2, originY + 2);
        }

        renderer.render2DBar(originX, originY, 148, 1, color);
        renderer.render2DBar(originX, originY + 9, 148, 1, color);
        renderer.render2DBar(originX, originY + 1, 1, 8, color);
        renderer.render2DBar(originX + 147, originY + 1, 1, 8, color);

        if (pageFrame != null) {
            boolean isGameControllerDetected = playerInput.isGameControllerDetected();
            String firstInstruction = enteringText ? "Type name"
                    : (isGameControllerDetected ? "D-pad move" : "Arrows move");
            String secondInstruction = isGameControllerDetected ? "(A) accepts" : "Enter accepts";
            String thirdInstruction = isGameControllerDetected ? "(B) to back out" : "Esc to back out";
            pageFrame.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        }
    }
}
