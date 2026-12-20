package org.catajomb.engine;

/**
 * Tracks rechargeable mana when mana bar mode is enabled.
 */
public class ManaBar {
    public record ManaBarConfig(int centerX, int offsetY, int frameColor, int frameShadowColor) {
    }

    public static final long MAX_MANA = 2500L;
    public static final long MANA_REQUIRED_FOR_ONE_SHOT = 500L;

    private final ManaBarConfig config;
    private boolean enabled = false;
    private long mana = MAX_MANA;
    private long previousTimestamp = 0L;

    public ManaBar(ManaBarConfig config) {
        this.config = config;
    }

    public void reset(boolean enabled) {
        this.enabled = enabled;
        this.mana = MAX_MANA;
        this.previousTimestamp = 0L;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean fireShot() {
        if (!enabled) {
            return true;
        }
        if (mana < MANA_REQUIRED_FOR_ONE_SHOT) {
            return false;
        }
        mana -= MANA_REQUIRED_FOR_ONE_SHOT;
        return true;
    }

    public void update(long timestamp) {
        if (!enabled) {
            return;
        }
        if (timestamp > previousTimestamp) {
            long acquiredMana = timestamp - previousTimestamp;
            mana += acquiredMana;
            if (mana > MAX_MANA) {
                mana = MAX_MANA;
            }
            previousTimestamp = timestamp;
        }
    }

    public void draw(IRenderer renderer) {
        draw(renderer, 0);
    }

    public void draw(IRenderer renderer, int offsetYDelta) {
        if (!enabled) {
            return;
        }
        int barLengthInPixels = 80;
        int manaLengthInPixels = (int) (barLengthInPixels * ((float) mana / (float) MAX_MANA));
        int xOffset = config.centerX() - (barLengthInPixels / 2);
        int offsetY = config.offsetY() + offsetYDelta;
        long manaForGreenBar = MANA_REQUIRED_FOR_ONE_SHOT * 2;
        long manaForYellowBar = MANA_REQUIRED_FOR_ONE_SHOT;
        int barColor = (mana >= manaForGreenBar)
                ? EgaColor.EGA_GREEN
                : (mana >= manaForYellowBar) ? EgaColor.EGA_BRIGHT_YELLOW : EgaColor.EGA_RED;

        // Top of frame
        renderer.render2DBar(xOffset - 1, offsetY - 2, barLengthInPixels + 2, 1, config.frameColor());
        renderer.render2DBar(xOffset - 1, offsetY - 1, barLengthInPixels + 1, 1, config.frameShadowColor());

        // Left side of frame
        renderer.render2DBar(xOffset - 2, offsetY - 1, 1, 4, config.frameColor());
        renderer.render2DBar(xOffset - 1, offsetY, 1, 2, config.frameShadowColor());

        // Right side of frame
        renderer.render2DBar(xOffset + barLengthInPixels + 1, offsetY - 1, 1, 4, config.frameShadowColor());
        renderer.render2DBar(xOffset + barLengthInPixels, offsetY - 1, 1, 3, config.frameColor());

        // Bottom of frame
        renderer.render2DBar(xOffset - 1, offsetY + 2, barLengthInPixels + 2, 1, config.frameColor());
        renderer.render2DBar(xOffset - 1, offsetY + 3, barLengthInPixels + 2, 1, config.frameShadowColor());

        renderer.render2DBar(xOffset, offsetY, manaLengthInPixels, 2, barColor);
        if (manaLengthInPixels < barLengthInPixels) {
            renderer.render2DBar(xOffset + manaLengthInPixels, offsetY,
                    barLengthInPixels - manaLengthInPixels, 2, EgaColor.EGA_DARK_GRAY);
        }
    }
}
