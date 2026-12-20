package org.catajomb;

import java.nio.file.Path;
import java.util.Map;
import org.catajomb.cat3d.GameCatacomb3D;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.GameId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameCatacomb3DTest {
    @Test
    void checkGetDecorateActors() {
        RendererStub renderer = new RendererStub();
        for (GameId gameId : new GameId[] { GameId.CATACOMB_3D_V100, GameId.CATACOMB_3D_V122 }) {
            GameCatacomb3D game = new GameCatacomb3D(gameId, Path.of("."), Path.of("."), renderer);
            Map<Integer, Decorate.DecorateActor> decorateActors = game.getDecorateActors();
            assertFalse(decorateActors.isEmpty());

            for (Map.Entry<Integer, Decorate.DecorateActor> entry : decorateActors.entrySet()) {
                Decorate.DecorateActor actor = entry.getValue();
                assertEquals(entry.getKey(), actor.id);
                assertFalse(actor.states.isEmpty());
                assertTrue(actor.states.containsKey(actor.initialState));

                for (Decorate.DecorateState state : actor.states.values()) {
                    assertNotNull(state.animation());
                    assertTrue(actor.states.containsKey(state.nextState()));
                }
            }
        }
    }
}
