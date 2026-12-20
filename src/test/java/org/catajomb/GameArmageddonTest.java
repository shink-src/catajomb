package org.catajomb;

import java.nio.file.Path;
import java.util.Map;
import org.catajomb.armageddon.GameArmageddon;
import org.catajomb.engine.Decorate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameArmageddonTest {
    @Test
    void checkGetDecorateActors() {
        RendererStub renderer = new RendererStub();
        GameArmageddon game = new GameArmageddon(Path.of("."), renderer);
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
