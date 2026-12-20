package org.catajomb.engine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Manages Catacomb 3-D high score table (CONFIG.C3D).
 */
public class HighScores {
    public static final class HighScore {
        public String name;
        public long score;
        public int level;

        public HighScore(String name, long score, int level) {
            this.name = name;
            this.score = score;
            this.level = level;
        }
    }

    private final List<HighScore> highscores = new ArrayList<>();
    private final byte[] remainingConfigData = new byte[20];
    private int newScorePosition;
    private Picture backgroundPicture;
    private Font font;

    public HighScores() {
        highscores.add(new HighScore("Sir Lancelot", 500L, 0));
        for (int i = 0; i < 6; i++) {
            highscores.add(new HighScore("", 0L, 0));
        }
        newScorePosition = highscores.size();
    }

    public List<HighScore> get() {
        return Collections.unmodifiableList(highscores);
    }

    public boolean loadFromFile(Path path) {
        String fileName = "CONFIG.C3D";
        Path fullPath = path.resolve(fileName);
        if (!Files.exists(fullPath)) {
            Logging.getInstance().addLogMessage("WARNING: File not found: " + fullPath);
            return false;
        }

        byte[] data;
        try {
            data = Files.readAllBytes(fullPath);
        } catch (IOException e) {
            Logging.getInstance().addLogMessage("WARNING: Unable to read header from " + fullPath);
            return false;
        }

        int expectedLength = 474;
        if (data.length != expectedLength) {
            Logging.getInstance().addLogMessage("WARNING: " + fileName + " has the wrong file size (expected: "
                    + expectedLength + ", actual: " + data.length + ")");
            return false;
        }

        int version = BinaryUtils.readUInt16LE(data, 4);
        if (version != 1) {
            Logging.getInstance().addLogMessage("WARNING: " + fileName
                    + " has an unsupported version (expected: 1, found: " + version + ")");
            return false;
        }

        int offset = 6;
        for (int i = 0; i < 7; i++) {
            int nameLen = 0;
            while (nameLen < 58 && data[offset + nameLen] != 0) {
                nameLen++;
            }
            String name = new String(data, offset, nameLen, StandardCharsets.ISO_8859_1);
            offset += 58;
            long score = BinaryUtils.readUInt32LE(data, offset);
            offset += 4;
            int level = BinaryUtils.readUInt16LE(data, offset);
            offset += 2;

            highscores.get(i).name = name;
            highscores.get(i).score = score;
            highscores.get(i).level = level;
        }
        System.arraycopy(data, offset, remainingConfigData, 0, 20);
        return true;
    }

    public boolean storeToFile(Path path) {
        Path fullPath = path.resolve("CONFIG.C3D");
        byte[] out = new byte[474];
        out[0] = 'C';
        out[1] = '3';
        out[2] = 'D';
        out[3] = 0;
        BinaryUtils.writeUInt16LE(out, 4, 1);

        int offset = 6;
        for (int i = 0; i < 7; i++) {
            HighScore hs = highscores.get(i);
            Arrays.fill(out, offset, offset + 58, (byte) 0);
            byte[] nameBytes = hs.name.getBytes(StandardCharsets.ISO_8859_1);
            System.arraycopy(nameBytes, 0, out, offset, Math.min(nameBytes.length, 58));
            offset += 58;
            BinaryUtils.writeInt32LE(out, offset, (int) hs.score);
            offset += 4;
            BinaryUtils.writeUInt16LE(out, offset, hs.level);
            offset += 2;
        }
        System.arraycopy(remainingConfigData, 0, out, offset, 20);

        try {
            Files.write(fullPath, out);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public void loadGraphics(EgaGraph egaGraph, int backgroundPic) {
        this.backgroundPicture = egaGraph.getPicture(backgroundPic);
        this.font = egaGraph.getFont(3);
    }

    public boolean tryToAddNewScore(long newScore, int newLevel) {
        int newPos = 0;
        boolean found = false;
        while (newPos < highscores.size() && !found) {
            found = (newScore > highscores.get(newPos).score);
            if (!found) {
                newPos++;
            }
        }
        if (found) {
            for (int pos = highscores.size() - 1; pos > newPos; pos--) {
                HighScore curr = highscores.get(pos);
                HighScore prev = highscores.get(pos - 1);
                curr.score = prev.score;
                curr.level = prev.level;
                curr.name = prev.name;
            }
            HighScore inserted = highscores.get(newPos);
            inserted.score = newScore;
            inserted.level = newLevel;
            inserted.name = "";
        }
        newScorePosition = newPos;
        return found;
    }

    public void addCharactersToNameOfNewScore(String characters) {
        if (newScorePosition < highscores.size() && characters != null) {
            HighScore hs = highscores.get(newScorePosition);
            if (hs.name.length() + characters.length() < 58) {
                hs.name += characters;
            }
        }
    }

    public void removeACharacterFromNameOfNewScore() {
        if (newScorePosition < highscores.size()) {
            HighScore hs = highscores.get(newScorePosition);
            if (!hs.name.isEmpty()) {
                hs.name = hs.name.substring(0, hs.name.length() - 1);
            }
        }
    }

    public void finishNameOfNewScore() {
        newScorePosition = highscores.size();
    }

    private static String applyEqualSpacingToNumbers(String str) {
        int offset = 129;
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append((char) (str.charAt(i) + (offset - '0')));
        }
        return sb.toString();
    }

    public void draw(IRenderer renderer, long timeStamp) {
        if (backgroundPicture == null || font == null) {
            return;
        }
        renderer.render2DPicture(backgroundPicture, 0, 0);
        int y = 68;
        RenderableText renderableText = new RenderableText(font);
        for (int pos = 0; pos < highscores.size(); pos++) {
            HighScore hs = highscores.get(pos);
            String name = hs.name;
            boolean drawCursor = (pos == newScorePosition) && ((timeStamp / 1000L) % 2L == 0L);
            if (drawCursor) {
                name += "|";
            }
            renderableText.leftAligned(name, EgaColor.EGA_BLUE, 60, y);

            String levelStr = applyEqualSpacingToNumbers(Integer.toString(hs.level));
            renderableText.leftAligned(levelStr, EgaColor.EGA_BLUE, 192 - (8 * levelStr.length()), y);

            String scoreStr = applyEqualSpacingToNumbers(Long.toString(hs.score));
            renderableText.leftAligned(scoreStr, EgaColor.EGA_BLUE, 264 - (8 * scoreStr.length()), y);
            y += 16;
        }
        renderer.renderText(renderableText);
    }
}
