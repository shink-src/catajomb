package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Tracks player keys, scrolls, gems, potions, bolts, nukes, and deferred chest drops.
 */
public class PlayerInventory {
    public static final class ChestContent {
        public int boltsInChest;
        public int nukesInChest;
        public int potionsInChest;

        public ChestContent() {
            this(0, 0, 0);
        }

        public ChestContent(int boltsInChest, int nukesInChest, int potionsInChest) {
            this.boltsInChest = boltsInChest;
            this.nukesInChest = nukesInChest;
            this.potionsInChest = potionsInChest;
        }

        public boolean hasItems() {
            return boltsInChest != 0 || nukesInChest != 0 || potionsInChest != 0;
        }
    }

    private static final int MAX_KEYS = 4;
    private static final int MAX_SCROLLS = 8;
    private static final int MAX_GEMS = 5;

    private final IGame game;
    private int bolts = 0;
    private int nukes = 0;
    private int potions = 0;
    private final int[] keys = new int[MAX_KEYS];
    private final boolean[] scrolls = new boolean[MAX_SCROLLS];
    private final boolean[] gems = new boolean[MAX_GEMS];
    private final List<ChestContent> chestContent = new ArrayList<>();

    public PlayerInventory(IGame game) {
        this.game = game;
    }

    public int getBolts() {
        return bolts;
    }

    public int getNukes() {
        return nukes;
    }

    public int getPotions() {
        return potions;
    }

    public int getKeys(int key) {
        return (key >= 0 && key < MAX_KEYS) ? keys[key] : 0;
    }

    public boolean getScroll(int scroll) {
        return (scroll >= 0 && scroll < MAX_SCROLLS) && scrolls[scroll];
    }

    public boolean getGem(int gem) {
        return (gem >= 0 && gem < MAX_GEMS) && gems[gem];
    }

    public void givePotion() {
        if (potions == 99) {
            return;
        }
        game.playSoundGetPotion();
        potions++;
    }

    public boolean usePotion() {
        if (potions > 0) {
            game.playSoundUsePotion();
            potions--;
            return true;
        } else {
            game.playSoundNoItem();
            return false;
        }
    }

    public void giveBolt() {
        if (bolts == 99) {
            return;
        }
        game.playSoundGetBolt();
        bolts++;
    }

    public void giveChest(ChestContent content) {
        if (content != null && content.hasItems()) {
            chestContent.add(content);
        }
    }

    public static ChestContent generateRandomChestContent() {
        int boltsInChest = ThreadLocalRandom.current().nextInt(5);
        int nukesInChest = ThreadLocalRandom.current().nextInt(4);
        int potionsInChest = ThreadLocalRandom.current().nextInt(3);
        return new ChestContent(boltsInChest, nukesInChest, potionsInChest);
    }

    public boolean hasItemsInChest() {
        return !chestContent.isEmpty();
    }

    public void giveNextItemInChest() {
        if (!chestContent.isEmpty()) {
            ChestContent currentChest = chestContent.get(chestContent.size() - 1);
            if (currentChest.boltsInChest > 0) {
                giveBolt();
                currentChest.boltsInChest--;
            } else if (currentChest.nukesInChest > 0) {
                giveNuke();
                currentChest.nukesInChest--;
            } else if (currentChest.potionsInChest > 0) {
                givePotion();
                currentChest.potionsInChest--;
            }
            if (!currentChest.hasItems()) {
                chestContent.remove(chestContent.size() - 1);
            }
        }
    }

    public void giveNuke() {
        if (nukes == 99) {
            return;
        }
        game.playSoundGetNuke();
        nukes++;
    }

    public void giveScroll(int scrollId) {
        if (scrollId < 0 || scrollId >= MAX_SCROLLS) {
            return;
        }
        game.playSoundGetScroll();
        scrolls[scrollId] = true;
    }

    public void giveGem(int gemId) {
        if (gemId < 0 || gemId >= MAX_GEMS) {
            return;
        }
        game.playSoundGetGem();
        gems[gemId] = true;
    }

    public void giveKey(int keyId) {
        if (keyId == KeyId.RED_KEY_2.ordinal()) {
            keys[KeyId.RED_KEY.ordinal()]++;
        } else if (keyId >= 0 && keyId < MAX_KEYS) {
            keys[keyId]++;
        }
        game.playSoundGetKey();
    }

    public void takeKey(int keyId) {
        if (keyId >= 0 && keyId < MAX_KEYS && keys[keyId] > 0) {
            keys[keyId]--;
        }
    }

    public boolean takeBolt() {
        if (bolts > 0) {
            bolts--;
            return true;
        }
        return false;
    }

    public boolean takeNuke() {
        if (nukes > 0) {
            nukes--;
            return true;
        }
        return false;
    }

    public void resetForNewGame() {
        bolts = 0;
        nukes = 0;
        potions = 0;
        Arrays.fill(keys, 0);
        Arrays.fill(scrolls, false);
        Arrays.fill(gems, false);
    }

    public void storeToFile(OutputStream out) throws IOException {
        LittleEndianStream.writeUInt8(out, bolts);
        LittleEndianStream.writeUInt8(out, nukes);
        LittleEndianStream.writeUInt8(out, potions);
        for (int key : keys) {
            LittleEndianStream.writeUInt8(out, key);
        }
        LittleEndianStream.writeBooleanArray(out, scrolls, MAX_SCROLLS);
        LittleEndianStream.writeBooleanArray(out, gems, MAX_GEMS);
    }

    public boolean loadFromFile(InputStream in) throws IOException {
        bolts = LittleEndianStream.readUInt8(in);
        nukes = LittleEndianStream.readUInt8(in);
        potions = LittleEndianStream.readUInt8(in);
        for (int i = 0; i < MAX_KEYS; i++) {
            keys[i] = LittleEndianStream.readUInt8(in);
        }
        LittleEndianStream.readBooleanArray(in, scrolls, MAX_SCROLLS);
        LittleEndianStream.readBooleanArray(in, gems, MAX_GEMS);
        return true;
    }

    public void loadFromDosGame(SavedGameInDosFormat savedGameInDosFormat) {
        bolts = savedGameInDosFormat.getBolts() & 0xFF;
        nukes = savedGameInDosFormat.getNukes() & 0xFF;
        potions = savedGameInDosFormat.getPotions() & 0xFF;
        for (int i = 0; i < MAX_KEYS; i++) {
            keys[i] = savedGameInDosFormat.getKeys(i) & 0xFF;
        }
        for (int i = 0; i < MAX_SCROLLS; i++) {
            scrolls[i] = (savedGameInDosFormat.getScrolls(i) != 0);
        }
        for (int i = 0; i < MAX_GEMS; i++) {
            gems[i] = (savedGameInDosFormat.getGems(i) != 0);
        }
    }
}
