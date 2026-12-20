package org.catajomb.engine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Application logger storing messages in memory (for the in-game console) and optional log file.
 */
public final class Logging {
    private static final Logging INSTANCE = new Logging();

    private final List<String> allLogMessages = new ArrayList<>();
    private Path traceFileName;

    private Logging() {
    }

    public static Logging getInstance() {
        return INSTANCE;
    }

    public synchronized void setLogFile(Path traceFileName) {
        this.traceFileName = traceFileName;
        if (traceFileName != null) {
            try {
                if (traceFileName.getParent() != null) {
                    Files.createDirectories(traceFileName.getParent());
                }
                Files.writeString(traceFileName, "=== Catajomb Log file ===\n",
                        StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException ignored) {
            }
        }
    }

    public synchronized void addLogMessage(String logline) {
        allLogMessages.add(logline);
        if (traceFileName != null) {
            try {
                Files.writeString(traceFileName, logline + "\n",
                        StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException ignored) {
            }
        }
    }

    public synchronized List<String> getAllLogMessages() {
        return Collections.unmodifiableList(new ArrayList<>(allLogMessages));
    }

    public void fatalError(String message) {
        addLogMessage("FATAL ERROR: " + message);
        System.err.println("FATAL ERROR: " + message);
        throw new FatalGameException(message);
    }

    public static class FatalGameException extends RuntimeException {
        public FatalGameException(String message) {
            super(message);
        }
    }
}
