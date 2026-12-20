package org.catajomb.abyss;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.Decorate;

/**
 * Decorate actor definitions adjusted for Catacomb Abyss v1.12 (all picture indices shifted by -1).
 */
public final class DecorateV112 {
    private final Map<Integer, Decorate.DecorateActor> decorateAll;

    public DecorateV112() {
        Map<Integer, Decorate.DecorateActor> converted = new HashMap<>();
        for (Map.Entry<Integer, Decorate.DecorateActor> entry : DecorateAbyss.DECORATE_ABYSS_ALL.entrySet()) {
            Decorate.DecorateActor src = entry.getValue();
            Map<Decorate.DecorateStateId, Decorate.DecorateState> statesV112 = new EnumMap<>(Decorate.DecorateStateId.class);
            for (Map.Entry<Decorate.DecorateStateId, Decorate.DecorateState> stEntry : src.states.entrySet()) {
                List<Decorate.DecorateAnimationFrame> framesV112 = new ArrayList<>(stEntry.getValue().animation().size());
                for (Decorate.DecorateAnimationFrame frame : stEntry.getValue().animation()) {
                    framesV112.add(new Decorate.DecorateAnimationFrame(
                            (frame.pictureIndex() - 1) & 0xFFFF,
                            frame.durationInTics(),
                            frame.action()));
                }
                statesV112.put(stEntry.getKey(), new Decorate.DecorateState(
                        List.copyOf(framesV112), stEntry.getValue().nextState()));
            }
            Decorate.DecorateActor actorV112 = new Decorate.DecorateActor(
                    src.id,
                    src.spawnOnAllDifficulties,
                    src.spawnOnNormalAndHard,
                    src.spawnOnHard,
                    src.initialHealth,
                    src.size,
                    src.radarVisibility,
                    src.radarColor,
                    Map.copyOf(statesV112),
                    src.initialState,
                    src.damage,
                    src.hitSound,
                    src.speed,
                    src.actionParameter,
                    src.projectileId);
            converted.put(entry.getKey(), actorV112);
        }
        this.decorateAll = Map.copyOf(converted);
    }

    public Map<Integer, Decorate.DecorateActor> get() {
        return decorateAll;
    }
}
