package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Converts text strings into positioned glyph batches for the renderer.
 */
public class RenderableText {
    public record RenderableCharacter(int offsetX, int offsetY, int imageIndex, int color) {
    }

    private final List<RenderableCharacter> text = new ArrayList<>();
    private final Font font;

    public RenderableText(Font font) {
        this.font = font;
    }

    public List<RenderableCharacter> getText() {
        return Collections.unmodifiableList(text);
    }

    public Font getFont() {
        return font;
    }

    public void reset() {
        text.clear();
    }

    public void leftAligned(String value, int color, int offsetX, int offsetY) {
        if (value == null || value.isEmpty()) {
            return;
        }
        int combinedWidth = 0;
        for (int i = 0; i < value.length(); i++) {
            int charIndex = value.charAt(i) & 0xFF;
            int charWidth = font.getCharacterWidth(charIndex);
            text.add(new RenderableCharacter(offsetX + combinedWidth, offsetY, charIndex, color));
            combinedWidth += charWidth;
        }
    }

    public void leftAlignedTruncated(String value, int color, int offsetX, int offsetY, int maxLength) {
        if (value == null || value.isEmpty()) {
            return;
        }

        int combinedWidth = getWidthInPixels(value);
        String truncatedText;
        if (combinedWidth <= maxLength) {
            truncatedText = value;
        } else {
            combinedWidth = 0;
            int chari = value.length() - 1;
            boolean maxLengthReached = false;
            while (chari != 0 && !maxLengthReached) {
                int charIndex = value.charAt(chari) & 0xFF;
                combinedWidth += font.getCharacterWidth(charIndex);
                maxLengthReached = (combinedWidth > maxLength);
                chari--;
            }
            int start = Math.min(chari + 2, value.length());
            truncatedText = "..." + value.substring(start);
        }

        leftAligned(truncatedText, color, offsetX, offsetY);
    }

    public int leftAlignedMultiLine(String value, int color, int offsetX, int offsetY) {
        int numberOfLines = 0;
        if (value == null || value.isEmpty()) {
            return 1;
        }

        final int maxWidth = 600;
        int chari = 0;
        int startLine = 0;
        while (chari < value.length()) {
            int posLastSpaceBeforeMaxWidth = 0;
            int totalWidth = 0;
            chari = startLine;
            while (totalWidth < maxWidth && chari < value.length()) {
                int charIndex = value.charAt(chari) & 0xFF;
                if (charIndex == ' ') {
                    posLastSpaceBeforeMaxWidth = chari;
                }
                totalWidth += font.getCharacterWidth(charIndex);
                chari++;
            }
            if (chari == value.length() && totalWidth < maxWidth) {
                posLastSpaceBeforeMaxWidth = chari;
            }
            int endLine = (posLastSpaceBeforeMaxWidth >= startLine) ? posLastSpaceBeforeMaxWidth : chari;
            leftAligned(value.substring(startLine, endLine), color, offsetX, offsetY + (9 * numberOfLines));

            startLine = endLine + 1;
            numberOfLines++;
        }

        return numberOfLines;
    }

    public void centered(String value, int color, int offsetX, int offsetY) {
        if (value == null || value.isEmpty()) {
            return;
        }
        int totalWidth = getWidthInPixels(value);
        int leftAlignedOffsetX = offsetX - (totalWidth / 2);
        leftAligned(value, color, leftAlignedOffsetX, offsetY);
    }

    public void number(int value, int maxDigits, int color, int offsetX, int offsetY) {
        String str = Integer.toString(value);
        int widthOfBlank = font.getCharacterWidth('0');
        int widthOfBlanks = widthOfBlank * Math.max(0, maxDigits - str.length());
        leftAligned(str, color, offsetX + widthOfBlanks, offsetY);
    }

    public int getWidthInPixels(String value) {
        if (value == null) {
            return 0;
        }
        int width = 0;
        for (int i = 0; i < value.length(); i++) {
            width += font.getCharacterWidth(value.charAt(i) & 0xFF);
        }
        return width;
    }

    public int splitTextInTwo(String value, List<String> subStrings) {
        String bestSplitString1 = value;
        String bestSplitString2 = "";
        int bestSplitWidthInPixels = getWidthInPixels(value);

        int separatorPos = value.indexOf(' ');
        while (separatorPos != -1) {
            String str1 = value.substring(0, separatorPos);
            String str2 = (separatorPos + 1 < value.length()) ? value.substring(separatorPos + 1) : "";
            int str1Width = getWidthInPixels(str1);
            int str2Width = getWidthInPixels(str2);
            if (str1Width >= str2Width && str1Width < bestSplitWidthInPixels) {
                bestSplitString1 = str1;
                bestSplitString2 = str2;
                bestSplitWidthInPixels = str1Width;
            } else if (str2Width > str1Width && str2Width < bestSplitWidthInPixels) {
                bestSplitString1 = str1;
                bestSplitString2 = str2;
                bestSplitWidthInPixels = str2Width;
            }
            separatorPos = value.indexOf(' ', separatorPos + 1);
        }

        subStrings.clear();
        subStrings.add(bestSplitString1);
        if (!bestSplitString2.isEmpty()) {
            subStrings.add(bestSplitString2);
        }

        return bestSplitWidthInPixels;
    }

    public int splitTextInThree(String value, List<String> subStrings) {
        String bestSplitString1 = value;
        String bestSplitString2 = "";
        String bestSplitString3 = "";
        int bestSplitWidthInPixels = getWidthInPixels(value);

        int separator1Pos = value.indexOf(' ');
        while (separator1Pos != -1) {
            String str1 = value.substring(0, separator1Pos);
            int str1Width = getWidthInPixels(str1);

            int separator2Pos = value.indexOf(' ', separator1Pos + 1);
            if (separator2Pos == -1) {
                String str2 = value.substring(separator1Pos + 1);
                int str2Width = getWidthInPixels(str2);
                if (str1Width >= str2Width && str1Width < bestSplitWidthInPixels) {
                    bestSplitString1 = str1;
                    bestSplitString2 = str2;
                    bestSplitString3 = "";
                    bestSplitWidthInPixels = str1Width;
                } else if (str2Width > str1Width && str2Width < bestSplitWidthInPixels) {
                    bestSplitString1 = str1;
                    bestSplitString2 = str2;
                    bestSplitString3 = "";
                    bestSplitWidthInPixels = str2Width;
                }
            } else {
                while (separator2Pos != -1) {
                    String str2 = value.substring(separator1Pos + 1, separator2Pos + 1);
                    int str2Width = getWidthInPixels(str2);
                    String str3 = (separator2Pos + 1 < value.length()) ? value.substring(separator2Pos + 1) : "";
                    int str3Width = getWidthInPixels(str3);

                    if (str1Width >= str2Width && str1Width >= str3Width && str1Width < bestSplitWidthInPixels) {
                        bestSplitString1 = str1;
                        bestSplitString2 = str2;
                        bestSplitString3 = str3;
                        bestSplitWidthInPixels = str1Width;
                    } else if (str2Width >= str1Width && str2Width >= str3Width && str2Width < bestSplitWidthInPixels) {
                        bestSplitString1 = str1;
                        bestSplitString2 = str2;
                        bestSplitString3 = str3;
                        bestSplitWidthInPixels = str2Width;
                    } else if (str3Width >= str1Width && str3Width >= str2Width && str3Width < bestSplitWidthInPixels) {
                        bestSplitString1 = str1;
                        bestSplitString2 = str2;
                        bestSplitString3 = str3;
                        bestSplitWidthInPixels = str3Width;
                    }
                    separator2Pos = value.indexOf(' ', separator2Pos + 1);
                }
            }
            separator1Pos = value.indexOf(' ', separator1Pos + 1);
        }

        subStrings.clear();
        subStrings.add(bestSplitString1);
        if (!bestSplitString2.isEmpty()) {
            subStrings.add(bestSplitString2);
            if (!bestSplitString3.isEmpty()) {
                subStrings.add(bestSplitString3);
            }
        }

        return bestSplitWidthInPixels;
    }
}
