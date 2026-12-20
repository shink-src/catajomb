package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Collection of loaded DOS-format saved games.
 */
public class SavedGamesInDosFormat {
    private final SavedGameInDosFormatConfig config;
    private final List<SavedGameInDosFormat> savedGames = new ArrayList<>();

    public SavedGamesInDosFormat(SavedGameInDosFormatConfig config) {
        this.config = config;
    }

    public void addSavedGame(FileChunk fileChunk) {
        if (fileChunk != null) {
            SavedGameInDosFormat savedGame = new SavedGameInDosFormat(fileChunk, config);
            if (savedGame.load()) {
                savedGames.add(savedGame);
            }
        }
    }

    public void addSavedGame(FileChunk fileChunk, String name) {
        if (fileChunk != null) {
            SavedGameInDosFormat savedGame = new SavedGameInDosFormat(fileChunk, config, name);
            if (savedGame.load()) {
                savedGames.add(savedGame);
            }
        }
    }

    public List<SavedGameInDosFormat> getSavedGameInDosFormat() {
        return Collections.unmodifiableList(savedGames);
    }

    public SavedGameInDosFormat getSavedGameInDosFormat(String name) {
        for (SavedGameInDosFormat savedGame : savedGames) {
            if (savedGame.getName().equals(name)) {
                return savedGame;
            }
        }
        return null;
    }
}
