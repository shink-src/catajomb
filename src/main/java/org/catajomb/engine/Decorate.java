package org.catajomb.engine;

import java.util.List;
import java.util.Map;

/**
 * Data structures defining actor behavior, states, and animations.
 */
public final class Decorate {
    public static final float PIXEL_RADIUS = 1.0f / 128.0f;

    public enum ActorAction {
        ACTION_NONE,
        ACTION_CHASE,
        ACTION_CHASE_LIKE_MAGE,
        ACTION_CHASE_LIKE_WET_MAN,
        ACTION_CHASE_LIKE_RUNNING_EYE,
        ACTION_CHASE_LIKE_INVIS_DUDE,
        ACTION_RUN_AWAY,
        ACTION_BOUNCE,
        ACTION_HIDE,
        ACTION_HIDE_UNDER_WATER,
        ACTION_STATUE,
        ACTION_HANGING_SKELETON,
        ACTION_ATTACK,
        ACTION_REMOVE,
        ACTION_PLAYER_PROJECTILE,
        ACTION_MONSTER_PROJECTILE,
        ACTION_DROP_ITEM,
        ACTION_SPAWN_SKELETON,
        ACTION_FORCE_FIELD,
        ACTION_EXPLODE_SOUND,
        ACTION_SMALL_MONSTER_SOUND,
        ACTION_LARGE_MONSTER_SOUND,
        ACTION_PORTAL_SOUND,
        ACTION_BURNING_TREE,
        ACTION_FLASH,
        ACTION_HARMLESS_BUNNY,
        ACTION_WAIT_FOR_PICKUP,
        ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE,
        ACTION_FREEZE_TIME,
        ACTION_GIVE_CHEST,
        ACTION_GIVE_BOLT,
        ACTION_GIVE_NUKE,
        ACTION_GIVE_POTION,
        ACTION_GIVE_KEY,
        ACTION_GIVE_GEM,
        ACTION_GIVE_SCROLL,
        ACTION_GIVE_POINTS,
        ACTION_GIVE_POINTS_FOR_CHEST,
        ACTION_ITEM_DESTROYED,
        ACTION_EXPLOSION_DELAY,
        ACTION_EXPLODE_WALL_1,
        ACTION_EXPLODE_WALL_2,
        ACTION_EXPLODE_WALL_3,
        ACTION_EXPLODE_WALL_4,
        ACTION_WARP_TO_OTHER_LEVEL,
        ACTION_WARP_INSIDE_LEVEL,
        ACTION_FAKE_WALL,
        ACTION_VICTORY,
        ACTION_CHASE_LIKE_EYE
    }

    public enum ActorRadarVisibility {
        ALWAYS,
        NEVER,
        FLICKERING,
        WITH_BLUE_GEM,
        WITH_RED_GEM,
        WITH_YELLOW_GEM,
        WITH_GREEN_GEM,
        WITH_PURPLE_GEM,
        WITH_ALL_GEMS
    }

    public enum DecorateStateId {
        STATE_ID_WALK,
        STATE_ID_ATTACK,
        STATE_ID_PAIN,
        STATE_ID_DYING,
        STATE_ID_DEAD,
        STATE_ID_HIDDEN,
        STATE_ID_RISE,
        STATE_ID_SINK,
        STATE_ID_PEEK,
        STATE_ID_PROJECTILE_FLY,
        STATE_ID_WAIT_FOR_PICKUP,
        STATE_ID_PICKUP,
        STATE_ID_DECORATION,
        STATE_ID_ARCH,
        STATE_ID_PEEK_ALTERNATIVE
    }

    public record DecorateAnimationFrame(int pictureIndex, int durationInTics, ActorAction action) {
    }

    public record DecorateState(List<DecorateAnimationFrame> animation, DecorateStateId nextState) {
    }

    public static final class DecorateActor {
        public final int id;
        public final int spawnOnAllDifficulties;
        public final int spawnOnNormalAndHard;
        public final int spawnOnHard;
        public final int initialHealth;
        public final float size;
        public final ActorRadarVisibility radarVisibility;
        public final int radarColor;
        public final Map<DecorateStateId, DecorateState> states;
        public final DecorateStateId initialState;
        public final int damage;
        public final int hitSound;
        public final int speed;
        public final long actionParameter;
        public final int projectileId;

        public DecorateActor(
                int id,
                int spawnOnAllDifficulties,
                int spawnOnNormalAndHard,
                int spawnOnHard,
                int initialHealth,
                float size,
                ActorRadarVisibility radarVisibility,
                int radarColor,
                Map<DecorateStateId, DecorateState> states,
                DecorateStateId initialState,
                int damage,
                int hitSound,
                int speed,
                long actionParameter,
                int projectileId) {
            this.id = id;
            this.spawnOnAllDifficulties = spawnOnAllDifficulties;
            this.spawnOnNormalAndHard = spawnOnNormalAndHard;
            this.spawnOnHard = spawnOnHard;
            this.initialHealth = initialHealth;
            this.size = size;
            this.radarVisibility = radarVisibility;
            this.radarColor = radarColor;
            this.states = states;
            this.initialState = initialState;
            this.damage = damage;
            this.hitSound = hitSound;
            this.speed = speed;
            this.actionParameter = actionParameter;
            this.projectileId = projectileId;
        }
    }

    private Decorate() {
    }
}
