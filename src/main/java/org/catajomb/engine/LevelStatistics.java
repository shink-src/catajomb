package org.catajomb.engine;

/**
 * Tracks monsters, secrets, and items remaining/found on the active level.
 */
public class LevelStatistics {
    private int totalMonsters = 0;
    private int totalSecrets = 0;
    private int totalItems = 0;
    private int remainingMonsters = 0;
    private int remainingSecrets = 0;
    private int remainingItems = 0;

    public void setCountersAtStartOfLevel(Level level) {
        totalMonsters = countMonstersOnLevel(level);
        totalSecrets = countSecretsOnLevel(level);
        totalItems = countItemsOnLevel(level);

        remainingMonsters = totalMonsters;
        remainingSecrets = totalSecrets;
        remainingItems = totalItems;
    }

    public void updateMonstersKilled(Level level) {
        remainingMonsters = countMonstersOnLevel(level);
    }

    public void updateSecrets(Level level) {
        remainingSecrets = countSecretsOnLevel(level);
    }

    public void updateItems(Level level) {
        remainingItems = countItemsOnLevel(level);
    }

    public int getTotalMonsters() {
        return totalMonsters;
    }

    public int getTotalSecrets() {
        return totalSecrets;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public int getMonstersKilled() {
        return totalMonsters - remainingMonsters;
    }

    public int getSecretsRevealed() {
        return totalSecrets - remainingSecrets;
    }

    public int getItemsTaken() {
        return totalItems - remainingItems;
    }

    private static void floodFillSecret(Level level, boolean[] secretsMap, int x, int y) {
        int width = level.getLevelWidth();
        int height = level.getLevelHeight();
        secretsMap[y * width + x] = true;

        if (x > 1 && !secretsMap[y * width + x - 1] && level.isExplosiveWall(x - 1, y)) {
            floodFillSecret(level, secretsMap, x - 1, y);
        }
        if (x < width - 2 && !secretsMap[y * width + x + 1] && level.isExplosiveWall(x + 1, y)) {
            floodFillSecret(level, secretsMap, x + 1, y);
        }
        if (y > 1 && !secretsMap[(y - 1) * width + x] && level.isExplosiveWall(x, y - 1)) {
            floodFillSecret(level, secretsMap, x, y - 1);
        }
        if (y < height - 2 && !secretsMap[(y + 1) * width + x] && level.isExplosiveWall(x, y + 1)) {
            floodFillSecret(level, secretsMap, x, y + 1);
        }
    }

    private static int countMonstersOnLevel(Level level) {
        int monsterCount = 0;
        for (int y = 1; y < level.getLevelHeight() - 1; y++) {
            for (int x = 1; x < level.getLevelWidth() - 1; x++) {
                Actor actor = level.getBlockingActor(x, y);
                if (actor != null && actor.isMonsterAndAlive()) {
                    monsterCount++;
                }
            }
        }
        return monsterCount;
    }

    private static int countSecretsOnLevel(Level level) {
        int width = level.getLevelWidth();
        int height = level.getLevelHeight();
        boolean[] secretsMap = new boolean[width * height];
        int secretsCount = 0;

        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {
                if (!secretsMap[y * width + x]) {
                    if (level.isExplosiveWall(x, y)) {
                        secretsCount++;
                        floodFillSecret(level, secretsMap, x, y);
                    } else {
                        secretsMap[y * width + x] = true;
                    }
                }
            }
        }
        return secretsCount;
    }

    private static int countItemsOnLevel(Level level) {
        int itemCount = 0;
        for (int y = 1; y < level.getLevelHeight() - 1; y++) {
            for (int x = 1; x < level.getLevelWidth() - 1; x++) {
                Actor actor = level.getBlockingActor(x, y);
                if (actor != null && actor.isItem()) {
                    itemCount++;
                }
            }
        }
        for (int i = 0; i < level.getMaxNonBlockingActors(); i++) {
            Actor actor = level.getNonBlockingActor(i);
            if (actor != null && actor.isItem()) {
                itemCount++;
            }
        }
        return itemCount;
    }
}
