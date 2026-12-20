package org.catajomb.engine;

/**
 * Renders the surrounding EGA CRT overscan border.
 */
public class RenderableOverscanBorder {
    private final OverscanBorder overscanBorder;

    public RenderableOverscanBorder(OverscanBorder overscanBorder) {
        this.overscanBorder = overscanBorder;
    }

    public void draw(IRenderer renderer, int additionalMargin, long timeStamp, boolean helpWindow) {
        int color = overscanBorder.getActiveColor(timeStamp);
        int borderWidth = OverscanBorder.getBorderWidth();
        int borderHeight = OverscanBorder.getBorderHeight();
        int offsetX = -borderWidth - additionalMargin;
        int offsetY = -borderHeight;
        int screenWidth = helpWindow ? 640 : 320;
        int totalWidth = screenWidth + (2 * (borderWidth + additionalMargin));

        // Top border
        renderer.render2DBar(offsetX, offsetY, totalWidth, borderHeight, color);
        // Bottom border
        renderer.render2DBar(offsetX, 200, totalWidth, borderHeight, color);
        // Left border
        renderer.render2DBar(offsetX, 0, borderWidth, 200, color);
        // Right border
        renderer.render2DBar(screenWidth + additionalMargin, 0, borderWidth, 200, color);
    }
}
