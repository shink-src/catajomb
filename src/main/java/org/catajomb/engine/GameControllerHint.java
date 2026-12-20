package org.catajomb.engine;

/**
 * Draws the Novice/Warrior controller button hint overlay on difficulty selection.
 */
public class GameControllerHint {
    private final IRenderer renderer;
    private final RenderableTiles renderableTiles;
    private final RenderableText renderableText;

    public GameControllerHint(IRenderer renderer, EgaGraph egaGraph) {
        this.renderer = renderer;
        this.renderableTiles = new RenderableTiles(egaGraph.getTilesSize8());
        this.renderableText = new RenderableText(egaGraph.getFont(3));
    }

    public void drawDifficultySelection() {
        renderableTiles.reset();
        renderableTiles.drawWindow(28, 15, 9, 3);
        renderer.renderTiles(renderableTiles);

        renderer.render2DBar(224, 120, 72, 24, EgaColor.EGA_LIGHT_GRAY);

        renderableText.reset();
        renderableText.leftAligned("(B)", EgaColor.EGA_RED, 226, 122);
        renderableText.leftAligned("Novice", EgaColor.EGA_BRIGHT_WHITE, 246, 122);
        renderableText.leftAligned("(X)", EgaColor.EGA_BLUE, 226, 132);
        renderableText.leftAligned("Warrior", EgaColor.EGA_BRIGHT_WHITE, 246, 132);
        renderer.renderText(renderableText);
    }
}
