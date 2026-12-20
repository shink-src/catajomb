package org.catajomb;

import org.catajomb.engine.PlayerInventory;
import org.catajomb.engine.PlayerInventory.ChestContent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerInventoryTest {
    private final GameStub gameStub = new GameStub();

    @Test
    void initiallyEmptyInventory() {
        PlayerInventory playerInventory = new PlayerInventory(gameStub);
        assertEquals(0, playerInventory.getBolts());
        assertEquals(0, playerInventory.getNukes());
        assertEquals(0, playerInventory.getPotions());
    }

    @Test
    void giveEmptyChest() {
        PlayerInventory playerInventory = new PlayerInventory(gameStub);
        playerInventory.giveChest(new ChestContent(0, 0, 0));
        assertFalse(playerInventory.hasItemsInChest());
    }

    @Test
    void giveSingleFilledChest() {
        PlayerInventory playerInventory = new PlayerInventory(gameStub);
        playerInventory.giveChest(new ChestContent(2, 3, 1));
        assertTrue(playerInventory.hasItemsInChest());

        playerInventory.giveNextItemInChest();
        assertEquals(1, playerInventory.getBolts());
        playerInventory.giveNextItemInChest();
        assertEquals(2, playerInventory.getBolts());
        playerInventory.giveNextItemInChest();
        assertEquals(1, playerInventory.getNukes());
        playerInventory.giveNextItemInChest();
        assertEquals(2, playerInventory.getNukes());
        playerInventory.giveNextItemInChest();
        assertEquals(3, playerInventory.getNukes());
        playerInventory.giveNextItemInChest();
        assertEquals(1, playerInventory.getPotions());

        assertFalse(playerInventory.hasItemsInChest());
    }

    @Test
    void giveTwoFilledChests() {
        PlayerInventory playerInventory = new PlayerInventory(gameStub);
        playerInventory.giveChest(new ChestContent(1, 2, 0));
        playerInventory.giveChest(new ChestContent(2, 0, 1));
        assertTrue(playerInventory.hasItemsInChest());

        // Second chest
        playerInventory.giveNextItemInChest();
        assertEquals(1, playerInventory.getBolts());
        playerInventory.giveNextItemInChest();
        assertEquals(2, playerInventory.getBolts());
        playerInventory.giveNextItemInChest();
        assertEquals(1, playerInventory.getPotions());

        assertTrue(playerInventory.hasItemsInChest());

        // First chest
        playerInventory.giveNextItemInChest();
        assertEquals(3, playerInventory.getBolts());
        playerInventory.giveNextItemInChest();
        assertEquals(1, playerInventory.getNukes());
        playerInventory.giveNextItemInChest();
        assertEquals(2, playerInventory.getNukes());

        assertFalse(playerInventory.hasItemsInChest());
    }
}
