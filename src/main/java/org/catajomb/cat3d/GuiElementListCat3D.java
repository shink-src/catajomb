package org.catajomb.cat3d;

import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GuiElementList;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Picture;
import org.catajomb.engine.PlayerInput;

public class GuiElementListCat3D extends GuiElementList {
    public GuiElementListCat3D(
            PlayerInput playerInput,
            int maxElementsDrawn,
            int elementWidth,
            int elementHeight,
            Picture cursorPicture,
            int soundWhenBrowsing) {
        super(playerInput, maxElementsDrawn, elementWidth, elementHeight, cursorPicture, soundWhenBrowsing);
        this.scrollbarHeight = 65;
        this.scrollbarWidth = 8;
        this.scrollbarOffsetX = 150;
    }

    @Override
    protected void drawScrollbar(IRenderer renderer) {
        if (elements.size() > maxElementsDrawn) {
            int scrollbarInnerHeight = scrollbarHeight - 6;
            int scrollbarOriginX = originX + scrollbarOffsetX;
            int scrollbarOriginY = originY;

            renderer.render2DBar(scrollbarOriginX, scrollbarOriginY, scrollbarWidth, 1, EgaColor.EGA_RED);
            renderer.render2DBar(scrollbarOriginX + scrollbarWidth - 1, scrollbarOriginY + 1, 1,
                    scrollbarHeight - 1, EgaColor.EGA_RED);
            renderer.render2DBar(scrollbarOriginX, scrollbarOriginY + 1, 1,
                    scrollbarHeight - 1, EgaColor.EGA_RED);
            renderer.render2DBar(scrollbarOriginX + 1, scrollbarOriginY + scrollbarHeight - 1,
                    scrollbarWidth - 2, 1, EgaColor.EGA_RED);

            int visibleSectionHeight = (int) Math.ceil(
                    (double) (scrollbarInnerHeight * maxElementsDrawn) / (double) elements.size());
            int visibleSectionOffset = (scrollbarInnerHeight * firstElementDrawn) / elements.size();
            renderer.render2DBar(scrollbarOriginX + 3, scrollbarOriginY + 3 + visibleSectionOffset,
                    scrollbarWidth - 6, visibleSectionHeight, EgaColor.EGA_RED);
        }
    }
}
