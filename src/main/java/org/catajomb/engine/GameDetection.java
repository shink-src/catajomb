package org.catajomb.engine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * Matches expected game data filenames and file sizes to detect which Catacomb game is in a folder.
 */
public class GameDetection {
    public static final class DetectionReport {
        public GameId gameId = GameId.NOT_DETECTED;
        public Path folder = null;
        public int score = 0xFFFF;
        public String infoString = "";
    }

    private final DetectionReport latestReport = new DetectionReport();
    private final DetectionReport bestMatch = new DetectionReport();

    public DetectionReport getBestMatch() {
        return bestMatch;
    }

    public DetectionReport getDetectionReport(GameId gameId, Path folder, Map<String, Long> files) {
        latestReport.gameId = gameId;
        latestReport.folder = folder;
        latestReport.score = 0;
        StringBuilder info = new StringBuilder();

        for (Map.Entry<String, Long> entry : files.entrySet()) {
            Path fullPath = folder.resolve(entry.getKey());
            if (Files.exists(fullPath)) {
                try {
                    long actualLength = Files.size(fullPath);
                    if (actualLength != entry.getValue()) {
                        latestReport.score += 1;
                        info.append("File ").append(entry.getKey())
                                .append(" has incorrect length (Expected: ").append(entry.getValue())
                                .append(", Actual: ").append(actualLength).append("); ");
                    }
                } catch (IOException e) {
                    latestReport.score += 2;
                    info.append("File not found: ").append(entry.getKey()).append("; ");
                }
            } else {
                latestReport.score += 2;
                info.append("File not found: ").append(entry.getKey()).append("; ");
            }
        }
        latestReport.infoString = info.toString();

        if (latestReport.score < bestMatch.score) {
            bestMatch.folder = latestReport.folder;
            bestMatch.gameId = latestReport.gameId;
            bestMatch.infoString = latestReport.infoString;
            bestMatch.score = latestReport.score;
        }

        return latestReport;
    }
}
