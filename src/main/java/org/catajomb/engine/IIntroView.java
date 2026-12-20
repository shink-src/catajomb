package org.catajomb.engine;

/**
 * Abstract base for drawing game-specific 2D introduction screens.
 */
public abstract class IIntroView {
    protected final IRenderer renderer;

    protected IIntroView(IRenderer renderer) {
        this.renderer = renderer;
    }

    public abstract void drawIntroduction(long timeStamp);

    public abstract void drawRequestDifficultyLevel(boolean showGameControllerHint);

    public abstract void drawNoviceSelected();

    public abstract void drawWarriorSelected();

    public abstract void drawStandBeforeGate();

    public abstract void drawBackForMore();

    public abstract boolean canShowBackForMore();
}
