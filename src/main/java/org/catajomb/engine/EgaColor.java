package org.catajomb.engine;

/**
 * Default EGA 4-bit palette colors (indices 0..15).
 */
public final class EgaColor {
    public static final int EGA_BLACK = 0;
    public static final int EGA_BLUE = 1;
    public static final int EGA_GREEN = 2;
    public static final int EGA_CYAN = 3;
    public static final int EGA_RED = 4;
    public static final int EGA_MAGENTA = 5;
    public static final int EGA_BROWN = 6;
    public static final int EGA_LIGHT_GRAY = 7;
    public static final int EGA_DARK_GRAY = 8;
    public static final int EGA_BRIGHT_BLUE = 9;
    public static final int EGA_BRIGHT_GREEN = 10;
    public static final int EGA_BRIGHT_CYAN = 11;
    public static final int EGA_BRIGHT_RED = 12;
    public static final int EGA_BRIGHT_MAGENTA = 13;
    public static final int EGA_BRIGHT_YELLOW = 14;
    public static final int EGA_BRIGHT_WHITE = 15;
    public static final int EGA_RANGE = 16;

    public record RgbColor(int red, int green, int blue) {
    }

    public static final RgbColor[] EGA_TO_RGB_MAP = {
            new RgbColor(0, 0, 0),       // Black
            new RgbColor(0, 0, 170),     // Blue
            new RgbColor(0, 170, 0),     // Green
            new RgbColor(0, 170, 170),   // Cyan
            new RgbColor(170, 0, 0),     // Red
            new RgbColor(170, 0, 170),   // Magenta
            new RgbColor(170, 85, 0),    // Brown
            new RgbColor(170, 170, 170), // Light gray
            new RgbColor(85, 85, 85),    // Dark gray
            new RgbColor(85, 85, 255),   // Bright blue
            new RgbColor(85, 255, 85),   // Bright green
            new RgbColor(85, 255, 255),  // Bright cyan
            new RgbColor(255, 85, 85),   // Bright red
            new RgbColor(255, 85, 255),  // Bright magenta
            new RgbColor(255, 255, 85),  // Bright yellow
            new RgbColor(255, 255, 255)  // Bright white
    };

    private EgaColor() {
    }

    public static RgbColor egaToRgb(int ega) {
        if (ega >= EGA_BLACK && ega < EGA_RANGE) {
            return EGA_TO_RGB_MAP[ega];
        }
        return EGA_TO_RGB_MAP[EGA_BLACK];
    }
}
