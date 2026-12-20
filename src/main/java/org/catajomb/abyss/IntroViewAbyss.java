package org.catajomb.abyss;

import java.nio.file.Path;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.FadeEffect;
import org.catajomb.engine.Font;
import org.catajomb.engine.GameControllerHint;
import org.catajomb.engine.GameId;
import org.catajomb.engine.IIntroView;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.Shape;

/**
 * Introduction screens for Catacomb Abyss (v1.12, v1.13, and v1.24).
 */
public class IntroViewAbyss extends IIntroView {
    private final GameId gameId;
    private final EgaGraph egaGraph;
    private Shape shapeEntering;
    private Shape shapePresents;
    private Shape shapeSoftdisk;
    private Shape shapeTitle;
    private Shape shapeCredits;
    private Shape shapeTrilogy;
    private Shape shapeSelectDifficulty;
    private Shape shapeConfirmDifficulty;
    private Shape shapeNovice;
    private Shape shapeWarrior;
    private Shape shapeStandBeforeGate;
    private Shape shapeBackForMore;
    private final FadeEffect fadeEffect = new FadeEffect();
    private final GameControllerHint gameControllerHint;

    public IntroViewAbyss(GameId gameId, IRenderer renderer, EgaGraph egaGraph, Path path) {
        super(renderer);
        this.gameId = gameId;
        this.egaGraph = egaGraph;
        this.gameControllerHint = new GameControllerHint(renderer, egaGraph);

        if (this.gameId == GameId.CATACOMB_ABYSS_V112) {
            this.shapeSoftdisk = loadShape(renderer, path.resolve("SDLOGO.ABS"));
            this.shapeTitle = loadShape(renderer, path.resolve("TITLE.ABS"));
            this.shapeCredits = loadShape(renderer, path.resolve("CREDITS.ABS"));
            this.shapeStandBeforeGate = loadShape(renderer, path.resolve("BEGIN.ABS"));
        } else {
            this.shapeEntering = loadShape(renderer, path.resolve("SHP05.ABS"));
            this.shapePresents = loadShape(renderer, path.resolve("SHP12.ABS"));
            this.shapeSoftdisk = loadShape(renderer, path.resolve("SHP01.ABS"));
            this.shapeTitle = loadShape(renderer, path.resolve("SHP02.ABS"));
            this.shapeCredits = loadShape(renderer, path.resolve("SHP03.ABS"));
            this.shapeTrilogy = loadShape(renderer, path.resolve("SHP11.ABS"));
            this.shapeSelectDifficulty = loadShape(renderer, path.resolve("SHP07.ABS"));
            this.shapeConfirmDifficulty = loadShape(renderer, path.resolve("SHP06.ABS"));
            this.shapeNovice = loadShape(renderer, path.resolve("SHP08.ABS"));
            this.shapeWarrior = loadShape(renderer, path.resolve("SHP09.ABS"));
            this.shapeStandBeforeGate = loadShape(renderer, path.resolve("SHP04.ABS"));
            this.shapeBackForMore = loadShape(renderer, path.resolve("SHP10.ABS"));
        }
    }

    private static Shape loadShape(IRenderer renderer, Path filePath) {
        Shape shape = new Shape(renderer);
        shape.loadFromFile(filePath);
        return shape;
    }

    @Override
    public void drawIntroduction(long timeStamp) {
        if (gameId == GameId.CATACOMB_ABYSS_V112) {
            if (timeStamp < 100L) {
                renderer.render2DBar(0, 0, 320, 200, EgaColor.EGA_BLACK);
                if (fadeEffect.overlayActive()) {
                    fadeEffect.setOverlay(renderer);
                }
            } else {
                int pictureIndex = (int) ((timeStamp / 5000L) % 3L);
                switch (pictureIndex) {
                    case 0 -> renderer.render2DPicture(shapeSoftdisk.getPicture(), 96, 65);
                    case 1 -> renderer.render2DPicture(shapeTitle.getPicture(), 0, 0);
                    case 2 -> renderer.render2DPicture(shapeCredits.getPicture(), 0, 0);
                    default -> {
                    }
                }

                long mod = timeStamp % 5000L;
                if (mod > 4000L) {
                    if (fadeEffect.overlayActive()) {
                        fadeEffect.setOverlay(renderer);
                    }
                }

                if (mod < 1000L) {
                    fadeEffect.drawOverlay(renderer, mod);
                }
            }
        } else {
            if (timeStamp < 5000L) {
                renderer.render2DPicture(shapeEntering.getPicture(), 20, 72);
            } else {
                int pictureIndex = (int) (((timeStamp - 5000L) / 5000L) % 5L);
                switch (pictureIndex) {
                    case 0 -> renderer.render2DPicture(
                            shapePresents.getPicture(), shapePresents.getOffsetX(), shapePresents.getOffsetY());
                    case 1 -> renderer.render2DPicture(
                            shapeSoftdisk.getPicture(), shapeSoftdisk.getOffsetX(), shapeSoftdisk.getOffsetY());
                    case 2 -> renderer.render2DPicture(
                            shapeTitle.getPicture(), shapeTitle.getOffsetX(), shapeTitle.getOffsetY());
                    case 3 -> renderer.render2DPicture(
                            shapeCredits.getPicture(), shapeCredits.getOffsetX(), shapeCredits.getOffsetY());
                    case 4 -> renderer.render2DPicture(
                            shapeTrilogy.getPicture(), shapeTrilogy.getOffsetX(), shapeTrilogy.getOffsetY());
                    default -> {
                    }
                }
            }
        }
    }

    @Override
    public void drawRequestDifficultyLevel(boolean showGameControllerHint) {
        if (gameId != GameId.CATACOMB_ABYSS_V112) {
            renderer.render2DPicture(
                    shapeSelectDifficulty.getPicture(),
                    shapeSelectDifficulty.getOffsetX(),
                    shapeSelectDifficulty.getOffsetY());

            if (showGameControllerHint) {
                gameControllerHint.drawDifficultySelection();
            }
        }
    }

    @Override
    public void drawNoviceSelected() {
        if (gameId != GameId.CATACOMB_ABYSS_V112) {
            renderer.render2DPicture(shapeConfirmDifficulty.getPicture(), 0, 0);
            renderer.render2DPicture(shapeNovice.getPicture(), 16, 192);
        }
    }

    @Override
    public void drawWarriorSelected() {
        if (gameId != GameId.CATACOMB_ABYSS_V112) {
            renderer.render2DPicture(shapeConfirmDifficulty.getPicture(), 0, 0);
            renderer.render2DPicture(shapeWarrior.getPicture(), 16, 192);
        }
    }

    @Override
    public void drawStandBeforeGate() {
        if (gameId == GameId.CATACOMB_ABYSS_V112) {
            Font font = egaGraph.getFont(3);
            RenderableText renderableText = new RenderableText(font);
            renderableText.leftAligned("You stand before the gate leading into the Towne", EgaColor.EGA_BRIGHT_YELLOW, 0, 0);
            renderableText.leftAligned("Cemetery. Night is falling as mournful wails mingle", EgaColor.EGA_BRIGHT_YELLOW, 0, 9);
            renderableText.leftAligned("with the sound of your pounding heart.", EgaColor.EGA_BRIGHT_YELLOW, 0, 20);

            renderableText.leftAligned("Equipped with your wits and the Secret Knowledge", EgaColor.EGA_BRIGHT_YELLOW, 0, 160);
            renderableText.leftAligned("of Magick, you venture forth on your quest to", EgaColor.EGA_BRIGHT_YELLOW, 0, 169);
            renderableText.leftAligned("upset the dark schemes of Nemesis, your arch", EgaColor.EGA_BRIGHT_YELLOW, 0, 178);
            renderableText.leftAligned("rival.", EgaColor.EGA_BRIGHT_YELLOW, 0, 187);
            renderer.renderText(renderableText);

            renderer.render2DPicture(shapeStandBeforeGate.getPicture(), 0, 40);
        } else {
            renderer.render2DPicture(shapeStandBeforeGate.getPicture(), 0, 0);
        }
    }

    @Override
    public void drawBackForMore() {
        if (gameId != GameId.CATACOMB_ABYSS_V112) {
            renderer.render2DPicture(shapeConfirmDifficulty.getPicture(), 0, 0);
            renderer.render2DPicture(shapeBackForMore.getPicture(), 64, 192);
        }
    }

    @Override
    public boolean canShowBackForMore() {
        return gameId != GameId.CATACOMB_ABYSS_V112;
    }
}
