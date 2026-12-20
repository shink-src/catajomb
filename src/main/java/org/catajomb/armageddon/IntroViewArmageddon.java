package org.catajomb.armageddon;

import java.nio.file.Path;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.GameControllerHint;
import org.catajomb.engine.IIntroView;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Shape;

/**
 * Introduction screens for The Catacomb Armageddon v1.02.
 */
public class IntroViewArmageddon extends IIntroView {
    private final Shape shapeEntering;
    private final Shape shapePresents;
    private final Shape shapeSoftdisk;
    private final Shape shapeTitle;
    private final Shape shapeCreditsProgramming;
    private final Shape shapeCreditsArt;
    private final Shape shapeCreditsQA;
    private final Shape shapeCreditsDesign;
    private final Shape shapeSelectDifficulty;
    private final Shape shapeConfirmDifficulty;
    private final Shape shapeNovice;
    private final Shape shapeWarrior;
    private final Shape shapeStandBeforeGate;
    private final Shape shapeBackForMore;
    private final GameControllerHint gameControllerHint;

    public IntroViewArmageddon(IRenderer renderer, EgaGraph egaGraph, Path path) {
        super(renderer);
        this.gameControllerHint = new GameControllerHint(renderer, egaGraph);
        this.shapeEntering = loadShape(renderer, path.resolve("SHP8.ARM"));
        this.shapePresents = loadShape(renderer, path.resolve("SHP14.ARM"));
        this.shapeSoftdisk = loadShape(renderer, path.resolve("SHP1.ARM"));
        this.shapeTitle = loadShape(renderer, path.resolve("SHP2.ARM"));
        this.shapeCreditsProgramming = loadShape(renderer, path.resolve("SHP3.ARM"));
        this.shapeCreditsArt = loadShape(renderer, path.resolve("SHP4.ARM"));
        this.shapeCreditsQA = loadShape(renderer, path.resolve("SHP5.ARM"));
        this.shapeCreditsDesign = loadShape(renderer, path.resolve("SHP6.ARM"));
        this.shapeSelectDifficulty = loadShape(renderer, path.resolve("SHP10.ARM"));
        this.shapeConfirmDifficulty = loadShape(renderer, path.resolve("SHP9.ARM"));
        this.shapeNovice = loadShape(renderer, path.resolve("SHP11.ARM"));
        this.shapeWarrior = loadShape(renderer, path.resolve("SHP12.ARM"));
        this.shapeStandBeforeGate = loadShape(renderer, path.resolve("SHP7.ARM"));
        this.shapeBackForMore = loadShape(renderer, path.resolve("SHP13.ARM"));
    }

    private static Shape loadShape(IRenderer renderer, Path filePath) {
        Shape shape = new Shape(renderer);
        shape.loadFromFile(filePath);
        return shape;
    }

    @Override
    public void drawIntroduction(long timeStamp) {
        if (timeStamp < 5000L) {
            renderer.render2DPicture(shapeEntering.getPicture(), 20, 72);
        } else {
            int pictureIndex = (int) (((timeStamp - 5000L) / 7000L) % 7L);
            Shape s = switch (pictureIndex) {
                case 0 -> shapePresents;
                case 1 -> shapeSoftdisk;
                case 2 -> shapeTitle;
                case 3 -> shapeCreditsProgramming;
                case 4 -> shapeCreditsArt;
                case 5 -> shapeCreditsQA;
                case 6 -> shapeCreditsDesign;
                default -> null;
            };
            if (s != null) {
                renderer.render2DPicture(s.getPicture(), s.getOffsetX(), s.getOffsetY());
            }
        }
    }

    @Override
    public void drawRequestDifficultyLevel(boolean showGameControllerHint) {
        renderer.render2DPicture(shapeSelectDifficulty.getPicture(),
                shapeSelectDifficulty.getOffsetX(), shapeSelectDifficulty.getOffsetY());
        if (showGameControllerHint) {
            gameControllerHint.drawDifficultySelection();
        }
    }

    @Override
    public void drawNoviceSelected() {
        renderer.render2DPicture(shapeConfirmDifficulty.getPicture(), 0, 0);
        renderer.render2DPicture(shapeNovice.getPicture(), 16, 192);
    }

    @Override
    public void drawWarriorSelected() {
        renderer.render2DPicture(shapeConfirmDifficulty.getPicture(), 0, 0);
        renderer.render2DPicture(shapeWarrior.getPicture(), 16, 192);
    }

    @Override
    public void drawStandBeforeGate() {
        renderer.render2DPicture(shapeStandBeforeGate.getPicture(), 0, 0);
    }

    @Override
    public void drawBackForMore() {
        renderer.render2DPicture(shapeConfirmDifficulty.getPicture(), 0, 0);
        renderer.render2DPicture(shapeBackForMore.getPicture(), 64, 192);
    }

    @Override
    public boolean canShowBackForMore() {
        return true;
    }
}
