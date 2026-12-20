package org.catajomb.cat3d;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import org.catajomb.engine.AudioPlayer;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.GameMath;
import org.catajomb.engine.GuiElementBase;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Picture;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Built-in "Skull 'n' Bones" Pong minigame from Catacomb 3-D.
 */
public class SkullNBones extends GuiElementBase {
    private static final float SKULL_MIN_X = 76.0f;
    private static final float SKULL_MAX_X = 228.0f;
    private static final float SKULL_MIN_Y = 62.0f;
    private static final float SKULL_MAX_Y = 137.0f;
    private static final int WINNING_SCORE = 21;
    private static final GuiEvent CLOSE_EVENT = new GuiEvent(GuiEvent.GUI_ACTION_CLOSE, 0);

    private final AudioPlayer audioPlayer;
    private final LongSupplier timeStampSupplier;
    private final RenderableText renderableText;
    private final Picture paddleWarPic;
    private final Picture paddleSprite;
    private final Picture ballSprite;
    private final Picture menuMaskPic;

    private int playerScore = 0;
    private int computerScore = 0;
    private float playerX = 148.0f;
    private float computerX = 148.0f;
    private float skullX = 0.0f;
    private float skullY = 0.0f;
    private int skullDeltaX = 0;
    private int skullDeltaY = 0;
    private long timeStampOfCurrentFrame = 0L;
    private long timeStampOfPreviousFrame = 0L;
    private long timeStampOfComputer = 0L;
    private long timeStampSkullGone = 0L;
    private boolean skullIsGone = true;
    private boolean playerMovesLeft = false;
    private boolean playerMovesRight = false;
    private int speedup = 10;
    private boolean lastScore = false;

    public SkullNBones(
            PlayerInput playerInput,
            AudioPlayer audioPlayer,
            EgaGraph egaGraph,
            LongSupplier timeStampSupplier,
            RenderableText renderableText) {
        super(playerInput);
        this.audioPlayer = audioPlayer;
        this.timeStampSupplier = timeStampSupplier;
        this.renderableText = renderableText;
        this.paddleWarPic = egaGraph.getPicture(EgaGraphCatacomb3D.CP_PADDLEWARPIC);
        this.paddleSprite = egaGraph.getSprite(EgaGraphCatacomb3D.PADDLESPR);
        this.ballSprite = egaGraph.getSprite(EgaGraphCatacomb3D.BALLSPR);
        this.menuMaskPic = egaGraph.getMaskedPicture(EgaGraphCatacomb3D.CP_MENUMASKPICM);
        resetForNextSkull();
    }

    @Override
    public GuiEvent processInput() {
        if (playerInput.isKeyJustPressed(KeyCode.ESCAPE)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.EAST)) {
            reset();
            return CLOSE_EVENT;
        }

        if (playerScore == WINNING_SCORE || computerScore == WINNING_SCORE) {
            if (playerInput.isAnyKeyPressed()) {
                reset();
                return CLOSE_EVENT;
            }
        } else {
            int minDeflection = 10000;
            playerMovesLeft = playerInput.isKeyPressed(KeyCode.LEFT)
                    || playerInput.isGameControllerButtonPressed(GamepadButton.DPAD_LEFT)
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTX) < -minDeflection
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTX) < -minDeflection;
            playerMovesRight = playerInput.isKeyPressed(KeyCode.RIGHT)
                    || playerInput.isGameControllerButtonPressed(GamepadButton.DPAD_RIGHT)
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTX) > minDeflection
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTX) > minDeflection;
        }

        long ts = timeStampSupplier.getAsLong();
        if (timeStampOfPreviousFrame == 0L) {
            timeStampSkullGone = ts + 1000L;
        }
        timeStampOfPreviousFrame = timeStampOfCurrentFrame;
        timeStampOfCurrentFrame = ts;
        updateFrame();
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        renderer.render2DBar(77, 60, 154, 1, EgaColor.EGA_BRIGHT_RED);
        renderer.render2DBar(77, 143, 154, 1, EgaColor.EGA_BRIGHT_RED);
        renderer.render2DPicture(paddleWarPic, 130, 48);

        renderableText.leftAligned("YOU:", EgaColor.EGA_BRIGHT_RED, 80, 52);
        renderableText.leftAligned(Integer.toString(playerScore), EgaColor.EGA_BRIGHT_RED, 102, 52);
        renderableText.leftAligned("COMP:", EgaColor.EGA_BRIGHT_RED, 182, 52);
        renderableText.leftAligned(Integer.toString(computerScore), EgaColor.EGA_BRIGHT_RED, 218, 52);

        renderer.render2DPicture(paddleSprite, (int) computerX, 66);
        renderer.render2DPicture(paddleSprite, (int) playerX, 135);

        if (!skullIsGone) {
            renderer.render2DPicture(ballSprite, (int) skullX, (int) skullY);
        }

        if (playerScore == WINNING_SCORE || computerScore == WINNING_SCORE) {
            int width = 120;
            int offsetX = 154 - (width / 2);
            renderer.render2DPicture(menuMaskPic, 74, 48);
            renderer.render2DBar(offsetX + 1, 81, width - 2, 36, EgaColor.EGA_BLACK);
            renderer.render2DBar(offsetX, 80, width, 1, EgaColor.EGA_RED);
            renderer.render2DBar(offsetX, 117, width, 1, EgaColor.EGA_RED);
            renderer.render2DBar(offsetX, 81, 1, 36, EgaColor.EGA_RED);
            renderer.render2DBar(offsetX + width - 1, 81, 1, 36, EgaColor.EGA_RED);

            String message = (playerScore == WINNING_SCORE) ? "You won!" : "You lost!";
            renderableText.centered(message, EgaColor.EGA_BRIGHT_RED, 154, 89);
            renderer.render2DBar(offsetX + 4, 102, width - 8, 1, EgaColor.EGA_RED);
            renderableText.centered("Press any key", EgaColor.EGA_RED, 154, 104);
        }
    }

    private void updateFrame() {
        if (timeStampOfCurrentFrame <= timeStampOfPreviousFrame) {
            return;
        }
        long deltaTime = timeStampOfCurrentFrame - timeStampOfPreviousFrame;
        if (deltaTime > 100L) {
            return;
        }
        if (playerScore == WINNING_SCORE || computerScore == WINNING_SCORE) {
            return;
        }

        if (skullIsGone && timeStampSkullGone <= timeStampOfCurrentFrame) {
            skullIsGone = false;
            resetForNextSkull();
        }

        if (!skullIsGone && timeStampOfComputer + 14L < timeStampOfCurrentFrame) {
            if (((int) computerX + 6 < (int) skullX) && ((int) computerX < 219)) {
                computerX += 1.0f;
            } else if (((int) computerX + 6 > (int) skullX) && ((int) computerX > 77)) {
                computerX -= 1.0f;
            }
            timeStampOfComputer = timeStampOfCurrentFrame;
        }

        float distanceInPixelsPerMs = (2.0f * GameMath.TICKS_PER_SECOND) / GameMath.MILLISECONDS_PER_SECOND;
        float distanceInFrame = deltaTime * distanceInPixelsPerMs;
        if (playerMovesLeft && !playerMovesRight) {
            playerX = Math.max(77.0f, playerX - distanceInFrame);
        } else if (!playerMovesLeft && playerMovesRight) {
            playerX = Math.min(219.0f, playerX + distanceInFrame);
        }

        if (!skullIsGone) {
            float skullDistanceInFrame = distanceInFrame / 8.0f;
            float skullDistanceX = skullDeltaX * skullDistanceInFrame;
            float skullDistanceY = skullDeltaY * skullDistanceInFrame;
            if (skullX + skullDistanceX < SKULL_MIN_X || skullX + skullDistanceX > SKULL_MAX_X) {
                skullDeltaX = -skullDeltaX;
                skullDistanceX = -skullDistanceX;
                audioPlayer.play(AudioRepositoryCatacomb3D.BALLBOUNCESND);
            }

            if (skullY + skullDistanceY < SKULL_MIN_Y) {
                timeStampSkullGone = timeStampOfCurrentFrame + 1000L;
                skullIsGone = true;
                playerScore++;
                lastScore = true;
                audioPlayer.play(AudioRepositoryCatacomb3D.KEENSCOREDSND);
            } else if (skullY + skullDistanceY > SKULL_MAX_Y) {
                timeStampSkullGone = timeStampOfCurrentFrame + 1000L;
                skullIsGone = true;
                computerScore++;
                lastScore = false;
                audioPlayer.play(AudioRepositoryCatacomb3D.COMPSCOREDSND);
            }

            skullX += skullDistanceX;
            skullY += skullDistanceY;

            if (skullDeltaY < 0
                    && (skullY >= 66.0f && skullY < 69.0f)
                    && ((int) skullX >= ((int) computerX - 5) && (int) skullX < ((int) computerX + 11))) {
                skullDeltaY = -skullDeltaY;
                skullDeltaX = (((int) (skullX + 5.0f - computerX)) >> 1) - 4;
                if (skullDeltaX == 0) {
                    skullDeltaX--;
                }
                audioPlayer.play(AudioRepositoryCatacomb3D.COMPPADDLESND);
            } else if (skullDeltaY > 0
                    && (skullY >= 132.0f && skullY < 135.0f)
                    && ((int) skullX >= ((int) playerX - 5) && (int) skullX < ((int) playerX + 11))) {
                if (((skullDeltaY >> 2) < 3) && (--speedup == 0)) {
                    skullDeltaY++;
                    speedup = 10;
                }
                skullDeltaY = -skullDeltaY;
                skullDeltaX = (((int) (skullX + 5.0f - playerX)) >> 1) - 4;
                audioPlayer.play(AudioRepositoryCatacomb3D.KEENPADDLESND);
            }
        }
    }

    private void resetForNextSkull() {
        skullX = SKULL_MIN_X + ((SKULL_MAX_X - SKULL_MIN_X) / 2.0f);
        skullY = SKULL_MIN_Y + ((SKULL_MAX_Y - SKULL_MIN_Y) / 2.0f);
        skullDeltaX = (1 - ThreadLocalRandom.current().nextInt(3)) << 1;
        skullDeltaY = lastScore ? -2 : 2;
        speedup = 10;
    }

    private void reset() {
        timeStampOfCurrentFrame = 0L;
        timeStampOfPreviousFrame = 0L;
        timeStampSkullGone = 0L;
        skullIsGone = true;
        playerScore = 0;
        computerScore = 0;
        playerX = 148.0f;
        computerX = 148.0f;
        resetForNextSkull();
    }
}
