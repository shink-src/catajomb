package org.catajomb.engine;

import java.util.List;
import org.catajomb.abyss.DecorateAbyss;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;

class LevelVisibilityBoundsTest {
    private static Level createEmptyLevel(int width, int height) {
        int[] plane0 = new int[width * height];
        int[] plane2 = new int[width * height];
        Level.LevelInfo info = new Level.LevelInfo("Test", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY);
        List<Level.WallInfo> walls = List.of(new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN));
        return new Level(0, width, height, plane0, plane2, info, walls);
    }

    @Test
    void outOfBoundsActorsAndTilesDoNotThrow() {
        Level level = createEmptyLevel(35, 32);
        Actor player = new Actor(10.5f, 10.5f, 0L, DecorateAbyss.DECORATE_PLAYER);
        level.setPlayerActor(player);

        Actor negativeY = new Actor(3.0f, -3.0f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        Actor border = new Actor(0.05f, 0.05f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        Actor pastMax = new Actor(35.5f, 32.5f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);

        level.addNonBlockingActor(negativeY);
        level.addNonBlockingActor(border);
        level.addNonBlockingActor(pastMax);

        assertFalse(level.isActorVisibleForPlayer(negativeY));
        assertFalse(level.isActorVisibleForPlayer(border));
        assertFalse(level.isActorVisibleForPlayer(pastMax));

        assertFalse(level.isTileVisibleForPlayer(-1, -3));
        assertFalse(level.isTileVisibleForPlayer(35, 32));
        assertFalse(level.isTileClearFromFogOfWar(-1, -3));
        assertFalse(level.isTileClearFromFogOfWar(35, 32));

        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        scene.prepareFrame(4.0f / 3.0f, 10.5f, 10.5f, 0.0f, true, 25, false, false, false);
        assertDoesNotThrow(() -> level.setup3DScene(null, scene, 100L, 7L));
    }
}
