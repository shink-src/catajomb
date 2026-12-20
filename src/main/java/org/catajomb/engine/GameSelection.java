package org.catajomb.engine;

import java.nio.file.Path;
import java.util.List;

/**
 * Draws the Catacomb Games Library / folder browser UI when no game is launched directly.
 */
public class GameSelection {
    public enum GameDetectionState {
        DETECTED,
        NOT_DETECTED
    }

    public record GameListEntry(String name, GameDetectionState state) {
    }

    public static final class GameSelectionPresentation {
        public List<GameListEntry> gameListCatacombsPack = List.of();
        public List<GameListEntry> gameListShareware = List.of();
        public List<GameListEntry> gameListCatacomb3DBigBox = List.of();
        public Path searchFolder;
        public List<Path> subFolders = List.of();
        public int selectedSubFolder = 0;
        public int subFolderOffset = 0;
    }

    private final IRenderer renderer;

    public GameSelection(IRenderer renderer) {
        this.renderer = renderer;
    }

    private void drawBox(int x, int y, int width, int height, String title, RenderableText renderableText) {
        int shadowHor = 1;
        int shadowVert = 2;
        int borderHor = 3;
        int borderVert = 6;

        // Outer shadow
        renderer.render2DBar(x, y, width, shadowHor, EgaColor.EGA_BRIGHT_WHITE);
        renderer.render2DBar(x, y + height - shadowHor, width, shadowHor, EgaColor.EGA_DARK_GRAY);
        renderer.render2DBar(x, y + shadowHor, shadowVert, height - (2 * shadowHor), EgaColor.EGA_DARK_GRAY);
        renderer.render2DBar(x + width - shadowVert, y + shadowHor, shadowVert, height - (2 * shadowHor),
                EgaColor.EGA_BRIGHT_WHITE);

        // Border
        renderer.render2DBar(x + shadowVert, y + shadowHor, width - (2 * shadowVert), borderHor,
                EgaColor.EGA_LIGHT_GRAY);
        renderer.render2DBar(x + shadowVert, y + height - shadowHor - borderHor, width - (2 * shadowVert),
                borderHor, EgaColor.EGA_LIGHT_GRAY);
        renderer.render2DBar(x + shadowVert, y + shadowHor + borderHor, borderVert,
                height - (2 * (borderHor + shadowHor)), EgaColor.EGA_LIGHT_GRAY);
        renderer.render2DBar(x + width - shadowVert - borderVert, y + shadowHor + borderHor, borderVert,
                height - (2 * (borderHor + shadowHor)), EgaColor.EGA_LIGHT_GRAY);

        // Inner shadow
        renderer.render2DBar(x + shadowVert + borderVert, y + shadowHor + borderHor,
                width - (2 * (shadowVert + borderVert)), shadowHor, EgaColor.EGA_BLUE);
        renderer.render2DBar(x + shadowVert + borderVert, y + height - (2 * shadowHor) - borderHor,
                width - (2 * (shadowVert + borderVert)), shadowHor, EgaColor.EGA_BRIGHT_BLUE);
        renderer.render2DBar(x + shadowVert + borderVert, y + (2 * shadowHor) + borderHor, shadowVert,
                height - (4 * shadowHor) - (2 * borderHor), EgaColor.EGA_BRIGHT_BLUE);
        renderer.render2DBar(x + width - (2 * shadowVert) - borderVert, y + (2 * shadowHor) + borderHor, shadowVert,
                height - (4 * shadowHor) - (2 * borderHor), EgaColor.EGA_BLUE);

        // Inner area
        renderer.render2DBar(x + (2 * shadowVert) + borderVert, y + (2 * shadowHor) + borderHor,
                width - (4 * shadowVert) - (2 * borderVert), height - (4 * shadowHor) - (2 * borderHor),
                EgaColor.EGA_DARK_GRAY);

        if (title != null && !title.isEmpty()) {
            renderer.render2DBar(x + (2 * shadowVert) + borderVert, y + (2 * shadowHor) + borderHor,
                    width - (4 * shadowVert) - (2 * borderVert), 11, EgaColor.EGA_LIGHT_GRAY);
            renderableText.centered(title, EgaColor.EGA_BLACK, x + (width / 2), y + (2 * shadowHor) + borderHor + 1);
        }
    }

    private static void drawGameList(
            List<GameListEntry> entries,
            int nameX,
            int statusCenterX,
            int startY,
            RenderableText renderableText) {
        for (int i = 0; i < entries.size(); i++) {
            GameListEntry entry = entries.get(i);
            int y = startY + (10 * i);
            renderableText.leftAligned(entry.name(), EgaColor.EGA_BRIGHT_WHITE, nameX, y);
            String stateStr = (entry.state() == GameDetectionState.DETECTED) ? "Ready" : "Not Found";
            int stateColor = (entry.state() == GameDetectionState.DETECTED)
                    ? EgaColor.EGA_GREEN : EgaColor.EGA_RED;
            renderableText.centered(stateStr, stateColor, statusCenterX, y);
        }
    }

    public void draw(GameSelectionPresentation presentation) {
        Font defaultFont = DefaultFont.get(renderer, 10);
        RenderableText renderableText = new RenderableText(defaultFont);
        renderer.prepare2DRendering(true);

        drawBox(2, 2, 636, 44, "Catacomb Games Library", renderableText);
        renderableText.leftAligned("Launch a game by pressing the corresponding number [1-7] on the keyboard.",
                EgaColor.EGA_BRIGHT_WHITE, 18, 19);
        renderableText.leftAligned("In case a game is not found, use the ENTER and arrow keys to browse to the game data.",
                EgaColor.EGA_BRIGHT_WHITE, 18, 29);

        drawBox(2, 48, 316, 66, "Catacombs Pack (GOG)", renderableText);
        drawBox(322, 48, 316, 44, "Shareware", renderableText);
        drawBox(322, 94, 316, 34, "Catacomb 3-D Big Box", renderableText);

        drawGameList(presentation.gameListCatacombsPack, 18, 274, 66, renderableText);
        drawGameList(presentation.gameListShareware, 338, 594, 66, renderableText);
        drawGameList(presentation.gameListCatacomb3DBigBox, 338, 594, 112, renderableText);

        drawBox(2, 116, 316, 82, "Browse", renderableText);
        drawBox(318, 130, 320, 68, "", renderableText);

        // Connect the two Browse boxes cleanly
        renderer.render2DBar(310, 131, 16, 3, EgaColor.EGA_LIGHT_GRAY);
        renderer.render2DBar(310, 134, 16, 1, EgaColor.EGA_BLUE);
        renderer.render2DBar(308, 135, 20, 58, EgaColor.EGA_DARK_GRAY);
        renderer.render2DBar(310, 193, 16, 1, EgaColor.EGA_BRIGHT_BLUE);
        renderer.render2DBar(310, 194, 16, 3, EgaColor.EGA_LIGHT_GRAY);

        if (presentation.searchFolder != null) {
            renderableText.leftAlignedTruncated(presentation.searchFolder.toString(),
                    EgaColor.EGA_BRIGHT_YELLOW, 18, 138, 550);
        }

        int maxSubFoldersVisible = 4;
        int endOfSubFolders = (presentation.subFolders.size() - presentation.subFolderOffset > maxSubFoldersVisible)
                ? presentation.subFolderOffset + maxSubFoldersVisible
                : presentation.subFolders.size();
        for (int idx = presentation.subFolderOffset; idx < endOfSubFolders; idx++) {
            Path sub = presentation.subFolders.get(idx);
            Path fn = sub.getFileName();
            String nameToRender = (fn != null && !fn.toString().isEmpty())
                    ? fn.toString()
                    : (sub.getRoot() != null ? sub.getRoot().toString() : sub.toString());
            int color = (idx == presentation.selectedSubFolder)
                    ? EgaColor.EGA_BRIGHT_CYAN : EgaColor.EGA_BRIGHT_WHITE;
            renderableText.leftAlignedTruncated(nameToRender, color, 22,
                    148 + (10 * (idx - presentation.subFolderOffset)), 550);
        }

        renderer.renderText(renderableText);
        renderer.unprepare2DRendering();
    }
}
