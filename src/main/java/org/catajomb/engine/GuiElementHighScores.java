package org.catajomb.engine;

import java.util.function.LongSupplier;
import org.catajomb.input.KeyCode;

/**
 * Interactive high-score table element for Catacomb 3-D.
 */
public class GuiElementHighScores extends GuiElementBase {
    private static final GuiEvent NAME_FINISHED_EVENT = new GuiEvent(GuiEvent.GUI_ACTION_HIGH_SCORE_FINISHED, 0);

    private final HighScores highScores;
    private final LongSupplier timestampSupplier;

    public GuiElementHighScores(
            PlayerInput playerInput,
            HighScores highScores,
            LongSupplier timestampSupplier) {
        super(playerInput);
        this.highScores = highScores;
        this.timestampSupplier = timestampSupplier;
    }

    @Override
    public GuiEvent processInput() {
        KeyCode keyCode = playerInput.getFirstKeyPressed();
        if (keyCode != null && keyCode.isSuitableForText()) {
            highScores.addCharactersToNameOfNewScore(keyCode.getKeyName());
        } else if (keyCode == KeyCode.RETURN || keyCode == KeyCode.KP_ENTER) {
            highScores.finishNameOfNewScore();
            return NAME_FINISHED_EVENT;
        } else if (keyCode == KeyCode.BACKSPACE) {
            highScores.removeACharacterFromNameOfNewScore();
        }
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        highScores.draw(renderer, timestampSupplier.getAsLong());
    }
}
