package org.catajomb.engine;

import org.catajomb.input.KeyCode;

import java.util.List;

/**
 * Drop-down debug log console toggled via the backtick/grave key.
 */
public class Console {
    private boolean active = false;
    private final String label;
    private long openTimestamp = 0L;
    private long closeTimestamp = 0L;

    public Console(String label) {
        this.label = label;
    }

    public void draw(IRenderer renderer) {
        long timestamp = Clock.getTicks();
        long animationDurationInMs = 300L;
        int maxNumberOfLinesShown = 16;
        int numberOfLinesShown;
        if (active && (timestamp - openTimestamp >= animationDurationInMs)) {
            numberOfLinesShown = maxNumberOfLinesShown;
        } else if (active) {
            numberOfLinesShown = (int) (maxNumberOfLinesShown * ((float) (timestamp - openTimestamp) / (float) animationDurationInMs));
        } else if (timestamp - closeTimestamp >= animationDurationInMs) {
            numberOfLinesShown = 0;
        } else {
            numberOfLinesShown = maxNumberOfLinesShown
                    - (int) (maxNumberOfLinesShown * ((float) (timestamp - closeTimestamp) / (float) animationDurationInMs));
        }

        if (numberOfLinesShown == 0) {
            return;
        }

        renderer.prepare2DRendering(true);
        renderer.render2DBar(0, 0, 640, (numberOfLinesShown * 10) + 20, EgaColor.EGA_DARK_GRAY);
        Font defaultFont = DefaultFont.get(renderer, 10);
        List<String> messages = Logging.getInstance().getAllLogMessages();
        int numberOfLogMessages = messages.size();
        int firstMessage = (numberOfLogMessages > numberOfLinesShown) ? numberOfLogMessages - numberOfLinesShown : 0;
        int offset = (numberOfLogMessages > numberOfLinesShown) ? -firstMessage : numberOfLinesShown - numberOfLogMessages;

        RenderableText renderableText = new RenderableText(defaultFont);
        for (int i = firstMessage; i < numberOfLogMessages; i++) {
            renderableText.leftAlignedTruncated(messages.get(i), EgaColor.EGA_BRIGHT_WHITE,
                    8, 10 + (10 * (i + offset)), 620);
        }
        renderableText.leftAlignedTruncated(label, EgaColor.EGA_LIGHT_GRAY,
                480, (numberOfLinesShown * 10) + 10, 170);
        renderer.renderText(renderableText);
        renderer.unprepare2DRendering();
    }

    public void processInput(PlayerInput playerInput) {
        if (playerInput.isKeyJustPressed(KeyCode.GRAVE)) {
            long timestamp = Clock.getTicks();
            if (active) {
                closeTimestamp = timestamp;
            } else {
                openTimestamp = timestamp;
            }
            active = !active;
        }
    }
}
