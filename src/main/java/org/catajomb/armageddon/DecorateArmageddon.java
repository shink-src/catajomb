package org.catajomb.armageddon;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.KeyId;

/**
 * Decorate actor definitions for DecorateArmageddon.
 */
public final class DecorateArmageddon {
    public static final int ACTOR_ID_PROJECTILE_PLAYER_SHOT = 70;
    public static final int ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT = 71;
    public static final int ACTOR_ID_PROJECTILE_MAGE_SHOT = 72;
    public static final int ACTOR_ID_PROJECTILE_EYE_SHOT = 73;
    public static final int ACTOR_ID_PROJECTILE_NEMESIS_SHOT = 74;
    public static final int ACTOR_ID_PROJECTILE_SUCCUBUS_SHOT = 75;
    public static final int ACTOR_ID_PROJECTILE_DRAGON_SHOT = 76;
    public static final int ACTOR_ID_BONUS_EXPLOSION = 20;
    public static final int ACTOR_ID_BONUS_BOLT = 21;
    public static final int ACTOR_ID_BONUS_NUKE = 22;
    public static final int ACTOR_ID_BONUS_POTION = 23;
    public static final int ACTOR_ID_BONUS_CHEST = 24;
    public static final int ACTOR_ID_BONUS_WATER_CHEST = 25;
    public static final int ACTOR_ID_BONUS_FREEZE_TIME = 26;
    public static final int ACTOR_ID_BONUS_KEY_RED = 35;
    public static final int ACTOR_ID_BONUS_KEY_YELLOW = 36;
    public static final int ACTOR_ID_BONUS_KEY_GREEN = 37;
    public static final int ACTOR_ID_BONUS_KEY_BLUE = 38;
    public static final int ACTOR_ID_BONUS_GEM_RED = 40;
    public static final int ACTOR_ID_BONUS_GEM_YELLOW = 41;
    public static final int ACTOR_ID_BONUS_GEM_GREEN = 42;
    public static final int ACTOR_ID_BONUS_GEM_BLUE = 43;
    public static final int ACTOR_ID_BONUS_GEM_PURPLE = 44;
    public static final int ACTOR_ID_NONE = 0;
    public static final int ACTOR_ID_TOMB1 = 1;
    public static final int ACTOR_ID_TOMB2 = 2;
    public static final int ACTOR_ID_TOMB3 = 3;
    public static final int ACTOR_ID_EXPLODING_WALL = 4;
    public static final int ACTOR_ID_WARP_ANT_HILL = 5;
    public static final int ACTOR_ID_WARP_PORTAL1 = 6;
    public static final int ACTOR_ID_WARP_PORTAL2 = 7;
    public static final int ACTOR_ID_WARP_PORTAL3 = 8;
    public static final int ACTOR_ID_WARP_PORTAL4 = 9;
    public static final int ACTOR_ID_WARP_PORTAL5 = 10;
    public static final int ACTOR_ID_PLAYER = 11;
    public static final int ACTOR_ID_COLUMN = 12;
    public static final int ACTOR_ID_SULPHUR_GAS = 13;
    public static final int ACTOR_ID_FIRE_POT = 14;
    public static final int ACTOR_ID_FOUNTAIN = 15;
    public static final int ACTOR_ID_ARCH1 = 80;
    public static final int ACTOR_ID_ARCH2 = 81;
    public static final int ACTOR_ID_ARCH3 = 82;
    public static final int ACTOR_ID_ARCH4 = 83;
    public static final int ACTOR_ID_ARCH5 = 84;
    public static final int ACTOR_ID_ARCH6 = 85;
    public static final int ACTOR_ID_ARCH7 = 86;
    public static final int ACTOR_ID_ARCH8 = 87;
    public static final int ACTOR_ID_ARCH9 = 88;
    public static final int ACTOR_ID_ARCH10 = 89;
    public static final int ACTOR_ID_ARCH11 = 90;
    public static final int ACTOR_ID_ARCH12 = 91;
    public static final int ACTOR_ID_ARCH13 = 92;
    public static final int ACTOR_ID_FORCE_FIELD = 93;
    public static final int ACTOR_ID_MONSTER_MAGE = 59;
    public static final int ACTOR_ID_MONSTER_ZOMBIE = 50;
    public static final int ACTOR_ID_MONSTER_SKELETON = 51;
    public static final int ACTOR_ID_MONSTER_WALL_SKELETON = 52;
    public static final int ACTOR_ID_MONSTER_TREE = 53;
    public static final int ACTOR_ID_MONSTER_BUNNY = 54;
    public static final int ACTOR_ID_MONSTER_WRETCHED_POX = 55;
    public static final int ACTOR_ID_MONSTER_RED_DEMON = 56;
    public static final int ACTOR_ID_MONSTER_VIPER = 57;
    public static final int ACTOR_ID_MONSTER_BAT = 58;
    public static final int ACTOR_ID_MONSTER_EYE = 60;
    public static final int ACTOR_ID_MONSTER_DRAGON = 61;
    public static final int ACTOR_ID_MONSTER_NEMESIS = 62;
    public static final int ACTOR_ID_MONSTER_ANT = 63;
    public static final int ACTOR_ID_MONSTER_SUCCUBUS = 64;
    public static final int ACTOR_ID_MONSTER_SKELETON_HANGING = 65;

    public static final Decorate.DecorateActor DECORATE_PLAYER_SHOT = buildDecoratePlayerShot();
    public static final Decorate.DecorateActor DECORATE_PLAYER_BIG_SHOT = buildDecoratePlayerBigShot();
    public static final Decorate.DecorateActor DECORATE_MAGE_SHOT = buildDecorateMageShot();
    public static final Decorate.DecorateActor DECORATE_SUCCUBUS_SHOT = buildDecorateSuccubusShot();
    public static final Decorate.DecorateActor DECORATE_DRAGON_SHOT = buildDecorateDragonShot();
    public static final Decorate.DecorateActor DECORATE_EYE_SHOT = buildDecorateEyeShot();
    public static final Decorate.DecorateActor DECORATE_NEMESIS_SHOT = buildDecorateNemesisShot();
    public static final Decorate.DecorateActor DECORATE_EXPLOSION = buildDecorateExplosion();
    public static final Decorate.DecorateActor DECORATE_BOLT = buildDecorateBolt();
    public static final Decorate.DecorateActor DECORATE_NUKE = buildDecorateNuke();
    public static final Decorate.DecorateActor DECORATE_POTION = buildDecoratePotion();
    public static final Decorate.DecorateActor DECORATE_CHEST = buildDecorateChest();
    public static final Decorate.DecorateActor DECORATE_WATER_CHEST = buildDecorateWaterChest();
    public static final Decorate.DecorateActor DECORATE_FREEZE_TIME = buildDecorateFreezeTime();
    public static final Decorate.DecorateActor DECORATE_KEY_RED = buildDecorateKeyRed();
    public static final Decorate.DecorateActor DECORATE_KEY_YELLOW = buildDecorateKeyYellow();
    public static final Decorate.DecorateActor DECORATE_KEY_GREEN = buildDecorateKeyGreen();
    public static final Decorate.DecorateActor DECORATE_KEY_BLUE = buildDecorateKeyBlue();
    public static final Decorate.DecorateActor DECORATE_GEM_RED = buildDecorateGemRed();
    public static final Decorate.DecorateActor DECORATE_GEM_YELLOW = buildDecorateGemYellow();
    public static final Decorate.DecorateActor DECORATE_GEM_GREEN = buildDecorateGemGreen();
    public static final Decorate.DecorateActor DECORATE_GEM_BLUE = buildDecorateGemBlue();
    public static final Decorate.DecorateActor DECORATE_GEM_PURPLE = buildDecorateGemPurple();
    public static final Decorate.DecorateActor DECORATE_TOMB1 = buildDecorateTomb1();
    public static final Decorate.DecorateActor DECORATE_TOMB2 = buildDecorateTomb2();
    public static final Decorate.DecorateActor DECORATE_TOMB3 = buildDecorateTomb3();
    public static final Decorate.DecorateActor DECORATE_EXPLODING_WALL = buildDecorateExplodingWall();
    public static final Decorate.DecorateActor DECORATE_WARP_ANT_HILL = buildDecorateWarpAntHill();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL1 = buildDecorateWarpPortal1();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL2 = buildDecorateWarpPortal2();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL3 = buildDecorateWarpPortal3();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL4 = buildDecorateWarpPortal4();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL5 = buildDecorateWarpPortal5();
    public static final Decorate.DecorateActor DECORATE_PLAYER = buildDecoratePlayer();
    public static final Decorate.DecorateActor DECORATE_COLUMN = buildDecorateColumn();
    public static final Decorate.DecorateActor DECORATE_SULPHUR_GAS = buildDecorateSulphurGas();
    public static final Decorate.DecorateActor DECORATE_FIRE_POT = buildDecorateFirePot();
    public static final Decorate.DecorateActor DECORATE_FOUNTAIN = buildDecorateFountain();
    public static final Decorate.DecorateActor DECORATE_ARCH1 = buildDecorateArch1();
    public static final Decorate.DecorateActor DECORATE_ARCH2 = buildDecorateArch2();
    public static final Decorate.DecorateActor DECORATE_ARCH3 = buildDecorateArch3();
    public static final Decorate.DecorateActor DECORATE_ARCH4 = buildDecorateArch4();
    public static final Decorate.DecorateActor DECORATE_ARCH5 = buildDecorateArch5();
    public static final Decorate.DecorateActor DECORATE_ARCH6 = buildDecorateArch6();
    public static final Decorate.DecorateActor DECORATE_ARCH7 = buildDecorateArch7();
    public static final Decorate.DecorateActor DECORATE_ARCH8 = buildDecorateArch8();
    public static final Decorate.DecorateActor DECORATE_ARCH9 = buildDecorateArch9();
    public static final Decorate.DecorateActor DECORATE_ARCH10 = buildDecorateArch10();
    public static final Decorate.DecorateActor DECORATE_ARCH11 = buildDecorateArch11();
    public static final Decorate.DecorateActor DECORATE_ARCH12 = buildDecorateArch12();
    public static final Decorate.DecorateActor DECORATE_ARCH13 = buildDecorateArch13();
    public static final Decorate.DecorateActor DECORATE_FORCE_FIELD = buildDecorateForceField();
    public static final Decorate.DecorateActor DECORATE_ZOMBIE = buildDecorateZombie();
    public static final Decorate.DecorateActor DECORATE_ANT = buildDecorateAnt();
    public static final Decorate.DecorateActor DECORATE_TREE = buildDecorateTree();
    public static final Decorate.DecorateActor DECORATE_BUNNY = buildDecorateBunny();
    public static final Decorate.DecorateActor DECORATE_SKELETON = buildDecorateSkeleton();
    public static final Decorate.DecorateActor DECORATE_WALL_SKELETON = buildDecorateWallSkeleton();
    public static final Decorate.DecorateActor DECORATE_SKELETON_HANGING = buildDecorateSkeletonHanging();
    public static final Decorate.DecorateActor DECORATE_VIPER = buildDecorateViper();
    public static final Decorate.DecorateActor DECORATE_BAT = buildDecorateBat();
    public static final Decorate.DecorateActor DECORATE_WRETCHED_POX = buildDecorateWretchedPox();
    public static final Decorate.DecorateActor DECORATE_RED_DEMON = buildDecorateRedDemon();
    public static final Decorate.DecorateActor DECORATE_MAGE = buildDecorateMage();
    public static final Decorate.DecorateActor DECORATE_SUCCUBUS = buildDecorateSuccubus();
    public static final Decorate.DecorateActor DECORATE_DRAGON = buildDecorateDragon();
    public static final Decorate.DecorateActor DECORATE_NEMESIS = buildDecorateNemesis();
    public static final Decorate.DecorateActor DECORATE_EYE = buildDecorateEye();

    public static final Map<Integer, Decorate.DecorateActor> DECORATE_ACTORS = createDecorateActorsMap();

    private static Decorate.DecorateActor buildDecoratePlayerShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_SHOT, 0, 0, 0, 1, 7 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                1, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePlayerBigShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, 0, 0, 0, 1, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateMageShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_MAGE_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                2, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateSuccubusShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_SHOT1PIC, 12, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_SUCCUBUS_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 6500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateDragonShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_DRAGON_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                7, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateEyeShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_SHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_SHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_EYE_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                1, 0, 5000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNemesisShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKULL_SHOTPIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_NEMESIS_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                25, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateExplosion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 2, Decorate.ActorAction.ACTION_EXPLOSION_DELAY)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_EXPLOSION, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBolt() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BOLTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BOLT2OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BOLT3OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_BOLT),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_BOLT, 5, 5, 5, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNuke() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.NUKEOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.NUKE2OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.NUKE3OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_NUKE),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_NUKE, 6, 6, 6, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePotion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.POTIONOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_POTION),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_POTION, 7, 7, 7, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.CHESTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_CHEST, 49, 49, 49, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWaterChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.O_WATER_CHEST1PIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.O_WATER_CHEST2PIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_WATER_CHEST, 49, 49, 49, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateFreezeTime() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TIMEOBJ1PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TIMEOBJ2PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_FREEZE_TIME),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_FREEZE_TIME, 39, 39, 39, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyRed() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_RED, 8, 8, 8, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyYellow() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.YKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_YELLOW, 9, 9, 9, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 1L, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyGreen() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_GREEN, 10, 10, 10, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 2L, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyBlue() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_BLUE, 11, 11, 11, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 3L, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemRed() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_RED, 40, 40, 40, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemYellow() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.YGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.YGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_YELLOW, 43, 43, 43, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 3L, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemGreen() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_GREEN, 41, 41, 41, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 1L, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemBlue() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_BLUE, 42, 42, 42, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 2L, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemPurple() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.PGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_PURPLE, 44, 44, 44, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 4L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TOMB1PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB1, 45, 45, 45, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TOMB2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB2, 46, 46, 46, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TOMB3PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB3, 47, 47, 47, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateExplodingWall() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 20, Decorate.ActorAction.ACTION_EXPLODE_WALL_1),
                new Decorate.DecorateAnimationFrame(0, 20, Decorate.ActorAction.ACTION_EXPLODE_WALL_2),
                new Decorate.DecorateAnimationFrame(0, 20, Decorate.ActorAction.ACTION_EXPLODE_WALL_3),
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_EXPLODE_WALL_4),
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_EXPLODING_WALL, 0, 0, 0, 1, 5 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DEAD,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpAntHill() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_HILLPIC, 20, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_HILLPIC, 8, Decorate.ActorAction.ACTION_WARP_TO_OTHER_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_ANT_HILL, 53, 53, 53, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL1, 31, 31, 31, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 1L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL2, 32, 32, 32, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 2L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL3, 33, 33, 33, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 3L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL4, 34, 34, 34, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 4L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal5() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL5, 35, 35, 35, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 5L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePlayer() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PLAYER, 0, 0, 0, 100, 0.4f,
                Decorate.ActorRadarVisibility.ALWAYS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, 0, 0, 0L, ACTOR_ID_PROJECTILE_PLAYER_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateColumn() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.COLUMNPIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_COLUMN, 54, 54, 54, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateSulphurGas() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SULPHUR_GAS_1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SULPHUR_GAS_2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SULPHUR_GAS_3PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        return new Decorate.DecorateActor(
                ACTOR_ID_SULPHUR_GAS, 55, 55, 55, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateFirePot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FIRE_POT_1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FIRE_POT_2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_FIRE_POT, 56, 56, 56, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateFountain() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.WFOUNTAINPIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_FOUNTAIN, 58, 58, 58, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH1, 52, 52, 52, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH2, 60, 60, 60, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH3PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH3, 63, 63, 63, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH4PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH4, 62, 62, 62, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch5() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH5PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH5, 63, 63, 63, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch6() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH6PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH6, 64, 64, 64, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch7() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH7PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH7, 67, 67, 67, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch8() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH8PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH8, 68, 68, 68, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch9() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH9PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH9, 69, 69, 69, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch10() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH10PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH10, 70, 70, 70, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch11() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH11PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH11, 71, 71, 71, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch12() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH12PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH12, 66, 66, 66, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateArch13() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ARCH13PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        return new Decorate.DecorateActor(
                ACTOR_ID_ARCH13, 57, 57, 57, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateForceField() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FORCE_FIELD_1PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FORCE_FIELD_2PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FORCE_FIELD_3PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FORCE_FIELD_4PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_FORCE_FIELD, 59, 59, 59, 20, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                20, AudioRepositoryArmageddon.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateZombie() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_APPEAR1PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_APPEAR2PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_APPEAR3PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_APPEAR4PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_WALK3PIC, 1, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_WALK1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_WALK2PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_WALK3PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_ATTACKPIC, 15, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_WALK1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_OUCHPIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_DIE1PIC, 16, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_DIE2PIC, 16, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_DIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ZOMB_DIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ZOMBIE, 36, 36, 36, 5, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_PURPLE_GEM, EgaColor.EGA_BRIGHT_MAGENTA, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                8, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateAnt() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_EGG1PIC, 10, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_EGG2PIC, 45, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_WALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_ATTACKPIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_WALK2PIC, 15, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_WALK1PIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_DEATH1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_DEATH2PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_DEATH3PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_DEATH2PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.ANT_DEATH3PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ANT, 30, 30, 30, 15, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BROWN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                2, AudioRepositoryArmageddon.SHOOTMONSTERSND, 1900, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTree() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_IDLEPIC, 13, Decorate.ActorAction.ACTION_STATUE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_AWAKENINGPIC, 50, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_WALK1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_WALK2PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_ATTACK1PIC, 15, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_ATTACK2PIC, 15, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_ATTACK3PIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_AWAKENINGPIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_DEATH1PIC, 45, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_DEATH2PIC, 25, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_DEATH1PIC, 15, Decorate.ActorAction.ACTION_BURNING_TREE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_DEATH2PIC, 15, Decorate.ActorAction.ACTION_BURNING_TREE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.TREE_DEATH3PIC, 15, Decorate.ActorAction.ACTION_BURNING_TREE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_TREE, 50, 50, 50, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BROWN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                7, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBunny() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_LEFT1PIC, 55, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_LEFT1PIC, 10, Decorate.ActorAction.ACTION_HARMLESS_BUNNY),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_LEFT2PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE));
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_RIGHT1PIC, 55, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_RIGHT1PIC, 10, Decorate.ActorAction.ACTION_HARMLESS_BUNNY),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_RIGHT2PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_PEEK));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_META1PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_META2PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_WALK1PIC, 25, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_WALK2PIC, 25, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_WALK1PIC, 25, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_WALK2PIC, 25, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_OUCHPIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_WALK1PIC, 50, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_OUCHPIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_DEATH1PIC, 50, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_DEATH2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BUNNY_DEATH2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BUNNY, 51, 51, 51, 10, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.ALWAYS, EgaColor.EGA_LIGHT_GRAY, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE,
                4, AudioRepositoryArmageddon.SHOOTMONSTERSND, 1947, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateSkeleton() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_1PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_2PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_3PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_4PIC, 10, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_ATTACK_1PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_ATTACK_2PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_ATTACK_3PIC, 12, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_OUCHPIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_OUCHPIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_DEATH_1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_DEATH_2PIC, 18, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_DEATH_2PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SKELETON, 37, 37, 37, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                6, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2036, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWallSkeleton() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 4400, Decorate.ActorAction.ACTION_SPAWN_SKELETON),
                new Decorate.DecorateAnimationFrame(0, 12, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_RISE));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_WALL_SKELETON, 38, 38, 38, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                6, AudioRepositoryArmageddon.SHOOTMONSTERSND, 0, ACTOR_ID_MONSTER_SKELETON, 0);
    }

    private static Decorate.DecorateActor buildDecorateSkeletonHanging() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKEL_HANGPIC, 20, Decorate.ActorAction.ACTION_HANGING_SKELETON)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKEL_HANGPIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_1PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_2PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_3PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_4PIC, 10, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_ATTACK_1PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_ATTACK_2PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_ATTACK_3PIC, 12, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_OUCHPIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_OUCHPIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_DEATH_1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_DEATH_2PIC, 18, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SKELETON_DEATH_2PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SKELETON_HANGING, 65, 65, 65, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                6, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2036, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateViper() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_STATUEPIC, 20, Decorate.ActorAction.ACTION_STATUE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_STATUEPIC, 1, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_ATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_ATTACK2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_ATTACK3PIC, 10, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_WALK1PIC, 25, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_OUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_OUCHPIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_DEATH1PIC, 65, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_DEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GODESS_DEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_VIPER, 21, 21, 21, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                15, AudioRepositoryArmageddon.SHOOTMONSTERSND, 3000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBat() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BAT1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BAT2PIC, 6, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BAT3PIC, 6, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BAT4PIC, 6, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BAT4PIC, 5, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BAT4PIC, 75, Decorate.ActorAction.ACTION_RUN_AWAY)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BATDIE1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.BATDIE2PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 18, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BAT, 25, 25, 25, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.ALWAYS, EgaColor.EGA_DARK_GRAY, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                4, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWretchedPox() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_WALK1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_WALK2PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_WALK3PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_WALK4PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_ATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_ATTACK2PIC, 20, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_WALK1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_OUCHPIC, 14, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 25, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 25, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP2PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_BLOWUP3PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_EXPLODEPIC, 40, Decorate.ActorAction.ACTION_EXPLODE_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_FEETPIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.FATDEMON_FEETPIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_WRETCHED_POX, 22, 22, 22, 10, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_BRIGHT_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                8, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateRedDemon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMON1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMON2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMON3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMON4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONATTACK3PIC, 30, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 15, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE1PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE1PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE1PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE1PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE1PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONOUCHPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE1PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE3PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.RED_DEMONDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_RED_DEMON, 20, 20, 20, 50, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                15, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2048, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateMage() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGE1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGE2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGEATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGE1PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGEOUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGEDIE1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.MAGEDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_MAGE, 27, 27, 27, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_BRIGHT_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryArmageddon.SHOOTMONSTERSND, 3072, 0L, ACTOR_ID_PROJECTILE_MAGE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateSuccubus() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_WALK1PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_WALK2PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_WALK3PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_WALK4PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_ATTACK1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_ATTACK2PIC, 15, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_WALK2PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_OUCHPIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_DEATH1PIC, 55, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.SUCCUBUS_DEATH2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SUCCUBUS, 23, 23, 23, 12, 30 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BRIGHT_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2500, 0L, ACTOR_ID_PROJECTILE_SUCCUBUS_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateDragon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_BUBBLES1PIC, 13, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_BUBBLES2PIC, 15, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(0, 35, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_BUBBLES2PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_EYESPIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_RISE1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_RISE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_SINK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_RISE2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_RISE1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_EYESPIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_EYESPIC, 45, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_WALK1PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_WALK2PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_WALK3PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_WALK4PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_ATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_ATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_ATTACK3PIC, 10, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_OUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_DEATH1PIC, 27, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_DEATH2PIC, 29, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_DEATH3PIC, 44, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_BUBBLES2PIC, 26, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.DRAGON_BUBBLES1PIC, 23, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 22, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_DRAGON, 24, 24, 24, 20, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2200, 0L, ACTOR_ID_PROJECTILE_DRAGON_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateNemesis() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GREL1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GREL2PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GREL1PIC, 50, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELHITPIC, 6, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE2PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE3PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE4PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE5PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE5PIC, 1, Decorate.ActorAction.ACTION_DROP_ITEM)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.GRELDIE6PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_NEMESIS, 28, 28, 28, 100, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_ALL_GEMS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryArmageddon.SHOOTMONSTERSND, 2048, 0L, ACTOR_ID_PROJECTILE_NEMESIS_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateEye() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_WALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_SCOWLPIC, 20, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_OUCH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_OUCH2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_DEATH1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphArmageddon.EYE_DEATH2PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 22, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_EYE, 26, 26, 26, 15, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryArmageddon.SHOOTMONSTERSND, 1200, 0L, ACTOR_ID_PROJECTILE_EYE_SHOT);
    }

    private static Map<Integer, Decorate.DecorateActor> createDecorateActorsMap() {
        Map<Integer, Decorate.DecorateActor> map = new HashMap<>();
        map.put(ACTOR_ID_TOMB1, DECORATE_TOMB1);
        map.put(ACTOR_ID_TOMB2, DECORATE_TOMB2);
        map.put(ACTOR_ID_TOMB3, DECORATE_TOMB3);
        map.put(ACTOR_ID_EXPLODING_WALL, DECORATE_EXPLODING_WALL);
        map.put(ACTOR_ID_WARP_ANT_HILL, DECORATE_WARP_ANT_HILL);
        map.put(ACTOR_ID_WARP_PORTAL1, DECORATE_WARP_PORTAL1);
        map.put(ACTOR_ID_WARP_PORTAL2, DECORATE_WARP_PORTAL2);
        map.put(ACTOR_ID_WARP_PORTAL3, DECORATE_WARP_PORTAL3);
        map.put(ACTOR_ID_WARP_PORTAL4, DECORATE_WARP_PORTAL4);
        map.put(ACTOR_ID_WARP_PORTAL5, DECORATE_WARP_PORTAL5);
        map.put(ACTOR_ID_COLUMN, DECORATE_COLUMN);
        map.put(ACTOR_ID_SULPHUR_GAS, DECORATE_SULPHUR_GAS);
        map.put(ACTOR_ID_FIRE_POT, DECORATE_FIRE_POT);
        map.put(ACTOR_ID_FOUNTAIN, DECORATE_FOUNTAIN);
        map.put(ACTOR_ID_PLAYER, DECORATE_PLAYER);
        map.put(ACTOR_ID_BONUS_EXPLOSION, DECORATE_EXPLOSION);
        map.put(ACTOR_ID_BONUS_BOLT, DECORATE_BOLT);
        map.put(ACTOR_ID_BONUS_NUKE, DECORATE_NUKE);
        map.put(ACTOR_ID_BONUS_POTION, DECORATE_POTION);
        map.put(ACTOR_ID_BONUS_CHEST, DECORATE_CHEST);
        map.put(ACTOR_ID_BONUS_WATER_CHEST, DECORATE_WATER_CHEST);
        map.put(ACTOR_ID_BONUS_FREEZE_TIME, DECORATE_FREEZE_TIME);
        map.put(ACTOR_ID_BONUS_KEY_RED, DECORATE_KEY_RED);
        map.put(ACTOR_ID_BONUS_KEY_YELLOW, DECORATE_KEY_YELLOW);
        map.put(ACTOR_ID_BONUS_KEY_GREEN, DECORATE_KEY_GREEN);
        map.put(ACTOR_ID_BONUS_KEY_BLUE, DECORATE_KEY_BLUE);
        map.put(ACTOR_ID_BONUS_GEM_RED, DECORATE_GEM_RED);
        map.put(ACTOR_ID_BONUS_GEM_YELLOW, DECORATE_GEM_YELLOW);
        map.put(ACTOR_ID_BONUS_GEM_GREEN, DECORATE_GEM_GREEN);
        map.put(ACTOR_ID_BONUS_GEM_BLUE, DECORATE_GEM_BLUE);
        map.put(ACTOR_ID_BONUS_GEM_PURPLE, DECORATE_GEM_PURPLE);
        map.put(ACTOR_ID_MONSTER_ZOMBIE, DECORATE_ZOMBIE);
        map.put(ACTOR_ID_MONSTER_SKELETON, DECORATE_SKELETON);
        map.put(ACTOR_ID_MONSTER_WALL_SKELETON, DECORATE_WALL_SKELETON);
        map.put(ACTOR_ID_MONSTER_SKELETON_HANGING, DECORATE_SKELETON_HANGING);
        map.put(ACTOR_ID_MONSTER_TREE, DECORATE_TREE);
        map.put(ACTOR_ID_MONSTER_BUNNY, DECORATE_BUNNY);
        map.put(ACTOR_ID_MONSTER_WRETCHED_POX, DECORATE_WRETCHED_POX);
        map.put(ACTOR_ID_MONSTER_RED_DEMON, DECORATE_RED_DEMON);
        map.put(ACTOR_ID_MONSTER_VIPER, DECORATE_VIPER);
        map.put(ACTOR_ID_MONSTER_BAT, DECORATE_BAT);
        map.put(ACTOR_ID_MONSTER_MAGE, DECORATE_MAGE);
        map.put(ACTOR_ID_MONSTER_EYE, DECORATE_EYE);
        map.put(ACTOR_ID_MONSTER_DRAGON, DECORATE_DRAGON);
        map.put(ACTOR_ID_MONSTER_NEMESIS, DECORATE_NEMESIS);
        map.put(ACTOR_ID_MONSTER_SUCCUBUS, DECORATE_SUCCUBUS);
        map.put(ACTOR_ID_MONSTER_ANT, DECORATE_ANT);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_SHOT, DECORATE_PLAYER_SHOT);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, DECORATE_PLAYER_BIG_SHOT);
        map.put(ACTOR_ID_PROJECTILE_MAGE_SHOT, DECORATE_MAGE_SHOT);
        map.put(ACTOR_ID_PROJECTILE_EYE_SHOT, DECORATE_EYE_SHOT);
        map.put(ACTOR_ID_PROJECTILE_SUCCUBUS_SHOT, DECORATE_SUCCUBUS_SHOT);
        map.put(ACTOR_ID_PROJECTILE_NEMESIS_SHOT, DECORATE_NEMESIS_SHOT);
        map.put(ACTOR_ID_PROJECTILE_DRAGON_SHOT, DECORATE_DRAGON_SHOT);
        map.put(ACTOR_ID_ARCH1, DECORATE_ARCH1);
        map.put(ACTOR_ID_ARCH2, DECORATE_ARCH2);
        map.put(ACTOR_ID_ARCH3, DECORATE_ARCH3);
        map.put(ACTOR_ID_ARCH4, DECORATE_ARCH4);
        map.put(ACTOR_ID_ARCH5, DECORATE_ARCH5);
        map.put(ACTOR_ID_ARCH6, DECORATE_ARCH6);
        map.put(ACTOR_ID_ARCH7, DECORATE_ARCH7);
        map.put(ACTOR_ID_ARCH8, DECORATE_ARCH8);
        map.put(ACTOR_ID_ARCH9, DECORATE_ARCH9);
        map.put(ACTOR_ID_ARCH10, DECORATE_ARCH10);
        map.put(ACTOR_ID_ARCH11, DECORATE_ARCH11);
        map.put(ACTOR_ID_ARCH12, DECORATE_ARCH12);
        map.put(ACTOR_ID_ARCH13, DECORATE_ARCH13);
        map.put(ACTOR_ID_FORCE_FIELD, DECORATE_FORCE_FIELD);
        return Map.copyOf(map);
    }

    private DecorateArmageddon() {}
}
