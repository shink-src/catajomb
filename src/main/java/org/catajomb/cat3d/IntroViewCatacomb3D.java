package org.catajomb.cat3d;

import java.nio.file.Path;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.FadeEffect;
import org.catajomb.engine.HighScores;
import org.catajomb.engine.IIntroView;
import org.catajomb.engine.IRenderer;

/**
 * Introduction screens for Catacomb 3-D: The Descent (v1.00 and v1.22).
 */
public class IntroViewCatacomb3D extends IIntroView {
    private final EgaGraph egaGraph;
    private final HighScores highScores;
    private final FadeEffect fadeEffect = new FadeEffect();

    public IntroViewCatacomb3D(IRenderer renderer, EgaGraph egaGraph, Path path, HighScores highScores) {
        super(renderer);
        this.egaGraph = egaGraph;
        this.highScores = highScores;
    }

    @Override
    public void drawIntroduction(long timeStamp) {
        if (timeStamp < 100L) {
            renderer.render2DBar(0, 0, 320, 200, EgaColor.EGA_BLACK);
            if (fadeEffect.overlayActive()) {
                fadeEffect.setOverlay(renderer);
            }
        } else {
            int pictureIndex = (int) ((timeStamp / 5000L) % 3L);
            switch (pictureIndex) {
                case 0 -> renderer.render2DPicture(egaGraph.getPicture(EgaGraphCatacomb3D.TITLEPIC), 0, 0);
                case 1 -> renderer.render2DPicture(egaGraph.getPicture(EgaGraphCatacomb3D.CREDITSPIC), 0, 0);
                case 2 -> highScores.draw(renderer, timeStamp);
                default -> {
                }
            }

            long mod = timeStamp % 5000L;
            if (mod > 4000L && fadeEffect.overlayActive()) {
                fadeEffect.setOverlay(renderer);
            }
            if (mod < 1000L) {
                fadeEffect.drawOverlay(renderer, mod);
            }
        }
    }

    @Override
    public void drawRequestDifficultyLevel(boolean showGameControllerHint) {
    }

    @Override
    public void drawNoviceSelected() {
    }

    @Override
    public void drawWarriorSelected() {
    }

    @Override
    public void drawStandBeforeGate() {
    }

    @Override
    public void drawBackForMore() {
    }

    @Override
    public boolean canShowBackForMore() {
        return false;
    }
}
