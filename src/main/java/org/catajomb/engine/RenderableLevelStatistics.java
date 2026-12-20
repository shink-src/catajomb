package org.catajomb.engine;

/**
 * Renders automap level statistics (monsters, secrets, items, and elapsed time).
 */
public class RenderableLevelStatistics {
    private final LevelStatistics levelStatistics;

    public RenderableLevelStatistics(LevelStatistics levelStatistics) {
        this.levelStatistics = levelStatistics;
    }

    public void draw(IRenderer renderer, Font font, int additionalMargin, long timeStamp, int floorColor) {
        int offsetX = 6 - additionalMargin;
        int labelColor = (floorColor == EgaColor.EGA_RED) ? EgaColor.EGA_BRIGHT_RED : EgaColor.EGA_RED;
        int countColor = (floorColor == EgaColor.EGA_BRIGHT_WHITE || floorColor == EgaColor.EGA_BRIGHT_YELLOW)
                ? EgaColor.EGA_DARK_GRAY : EgaColor.EGA_BRIGHT_WHITE;

        RenderableText renderableText = new RenderableText(font);
        String monsterStr = levelStatistics.getMonstersKilled() + "/" + levelStatistics.getTotalMonsters();
        renderableText.leftAligned("MONSTERS: ", labelColor, offsetX, 12);
        renderableText.leftAligned(monsterStr, countColor, offsetX + renderableText.getWidthInPixels("MONSTERS: "), 12);

        String secretStr = levelStatistics.getSecretsRevealed() + "/" + levelStatistics.getTotalSecrets();
        renderableText.leftAligned("SECRETS: ", labelColor, offsetX, 21);
        renderableText.leftAligned(secretStr, countColor, offsetX + renderableText.getWidthInPixels("SECRETS: "), 21);

        String itemStr = levelStatistics.getItemsTaken() + "/" + levelStatistics.getTotalItems();
        renderableText.leftAligned("ITEMS: ", labelColor, offsetX, 30);
        renderableText.leftAligned(itemStr, countColor, offsetX + renderableText.getWidthInPixels("ITEMS: "), 30);

        renderableText.leftAligned(convertTimeStampToString(timeStamp), countColor, offsetX, 48);
        renderer.renderText(renderableText);
    }

    private static String convertTimeStampToString(long timeStamp) {
        long msInSecond = 1000L;
        long msInMinute = msInSecond * 60L;
        long msInHour = msInMinute * 60L;
        long hours = timeStamp / msInHour;
        long minutes = (timeStamp % msInHour) / msInMinute;
        long seconds = (timeStamp % msInMinute) / msInSecond;
        return numberToTwoDigitString(hours) + ":"
                + numberToTwoDigitString(minutes) + ":"
                + numberToTwoDigitString(seconds);
    }

    private static String numberToTwoDigitString(long number) {
        long truncated = number % 100L;
        return (truncated < 10L) ? ("0" + truncated) : Long.toString(truncated);
    }
}
