package org.catajomb.abyss;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.KeyId;

/**
 * Decorate actor definitions for Catacomb Abyss (projectiles, bonus items, misc, and monsters).
 */
public final class DecorateAbyss {
    public static final int ACTOR_ID_PROJECTILE_PLAYER_SHOT = 70;
    public static final int ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT = 71;
    public static final int ACTOR_ID_PROJECTILE_MAGE_SHOT = 72;
    public static final int ACTOR_ID_PROJECTILE_EYE_SHOT = 73;
    public static final int ACTOR_ID_PROJECTILE_NEMESIS_SHOT = 74;
    public static final int ACTOR_ID_BONUS_EXPLOSION = 20;
    public static final int ACTOR_ID_BONUS_BOLT = 21;
    public static final int ACTOR_ID_BONUS_NUKE = 22;
    public static final int ACTOR_ID_BONUS_POTION = 23;
    public static final int ACTOR_ID_BONUS_CHEST = 24;
    public static final int ACTOR_ID_BONUS_WATER_CHEST = 25;
    public static final int ACTOR_ID_BONUS_FREEZE_TIME = 26;
    public static final int ACTOR_ID_BONUS_SCROLL1 = 27;
    public static final int ACTOR_ID_BONUS_SCROLL2 = 28;
    public static final int ACTOR_ID_BONUS_SCROLL3 = 29;
    public static final int ACTOR_ID_BONUS_SCROLL4 = 30;
    public static final int ACTOR_ID_BONUS_SCROLL5 = 31;
    public static final int ACTOR_ID_BONUS_SCROLL6 = 32;
    public static final int ACTOR_ID_BONUS_SCROLL7 = 33;
    public static final int ACTOR_ID_BONUS_SCROLL8 = 34;
    public static final int ACTOR_ID_BONUS_KEY_RED = 35;
    public static final int ACTOR_ID_BONUS_KEY_YELLOW = 36;
    public static final int ACTOR_ID_BONUS_KEY_GREEN = 37;
    public static final int ACTOR_ID_BONUS_KEY_BLUE = 38;
    public static final int ACTOR_ID_BONUS_KEY_RED2 = 39;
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
    public static final int ACTOR_ID_WARP_PIT = 5;
    public static final int ACTOR_ID_WARP_PORTAL1 = 6;
    public static final int ACTOR_ID_WARP_PORTAL2 = 7;
    public static final int ACTOR_ID_WARP_PORTAL3 = 8;
    public static final int ACTOR_ID_WARP_PORTAL4 = 9;
    public static final int ACTOR_ID_WARP_PORTAL5 = 10;
    public static final int ACTOR_ID_PLAYER = 11;
    public static final int ACTOR_ID_MONSTER_ZOMBIE = 50;
    public static final int ACTOR_ID_MONSTER_SKELETON = 51;
    public static final int ACTOR_ID_MONSTER_WALL_SKELETON = 52;
    public static final int ACTOR_ID_MONSTER_ORC = 53;
    public static final int ACTOR_ID_MONSTER_TROLL = 54;
    public static final int ACTOR_ID_MONSTER_DEMON = 55;
    public static final int ACTOR_ID_MONSTER_RED_DEMON = 56;
    public static final int ACTOR_ID_MONSTER_SPOOK = 57;
    public static final int ACTOR_ID_MONSTER_BAT = 58;
    public static final int ACTOR_ID_MONSTER_MAGE = 59;
    public static final int ACTOR_ID_MONSTER_EYE = 60;
    public static final int ACTOR_ID_MONSTER_WET_MAN = 61;
    public static final int ACTOR_ID_MONSTER_NEMESIS = 62;

    public static final Decorate.DecorateActor DECORATE_PLAYER_SHOT = buildDecoratePlayerShot();
    public static final Decorate.DecorateActor DECORATE_PLAYER_BIG_SHOT = buildDecoratePlayerBigShot();
    public static final Decorate.DecorateActor DECORATE_MAGE_SHOT = buildDecorateMageShot();
    public static final Decorate.DecorateActor DECORATE_EYE_SHOT = buildDecorateEyeShot();
    public static final Decorate.DecorateActor DECORATE_NEMESIS_SHOT = buildDecorateNemesisShot();
    public static final Decorate.DecorateActor DECORATE_EXPLOSION = buildDecorateExplosion();
    public static final Decorate.DecorateActor DECORATE_BOLT = buildDecorateBolt();
    public static final Decorate.DecorateActor DECORATE_NUKE = buildDecorateNuke();
    public static final Decorate.DecorateActor DECORATE_POTION = buildDecoratePotion();
    public static final Decorate.DecorateActor DECORATE_CHEST = buildDecorateChest();
    public static final Decorate.DecorateActor DECORATE_WATER_CHEST = buildDecorateWaterChest();
    public static final Decorate.DecorateActor DECORATE_FREEZE_TIME = buildDecorateFreezeTime();
    public static final Decorate.DecorateActor DECORATE_SCROLL1 = buildDecorateScroll1();
    public static final Decorate.DecorateActor DECORATE_SCROLL2 = buildDecorateScroll2();
    public static final Decorate.DecorateActor DECORATE_SCROLL3 = buildDecorateScroll3();
    public static final Decorate.DecorateActor DECORATE_SCROLL4 = buildDecorateScroll4();
    public static final Decorate.DecorateActor DECORATE_SCROLL5 = buildDecorateScroll5();
    public static final Decorate.DecorateActor DECORATE_SCROLL6 = buildDecorateScroll6();
    public static final Decorate.DecorateActor DECORATE_SCROLL7 = buildDecorateScroll7();
    public static final Decorate.DecorateActor DECORATE_SCROLL8 = buildDecorateScroll8();
    public static final Decorate.DecorateActor DECORATE_KEY_RED = buildDecorateKeyRed();
    public static final Decorate.DecorateActor DECORATE_KEY_YELLOW = buildDecorateKeyYellow();
    public static final Decorate.DecorateActor DECORATE_KEY_GREEN = buildDecorateKeyGreen();
    public static final Decorate.DecorateActor DECORATE_KEY_BLUE = buildDecorateKeyBlue();
    public static final Decorate.DecorateActor DECORATE_KEY_RED2 = buildDecorateKeyRed2();
    public static final Decorate.DecorateActor DECORATE_GEM_RED = buildDecorateGemRed();
    public static final Decorate.DecorateActor DECORATE_GEM_YELLOW = buildDecorateGemYellow();
    public static final Decorate.DecorateActor DECORATE_GEM_GREEN = buildDecorateGemGreen();
    public static final Decorate.DecorateActor DECORATE_GEM_BLUE = buildDecorateGemBlue();
    public static final Decorate.DecorateActor DECORATE_GEM_PURPLE = buildDecorateGemPurple();
    public static final Decorate.DecorateActor DECORATE_TOMB1 = buildDecorateTomb1();
    public static final Decorate.DecorateActor DECORATE_TOMB2 = buildDecorateTomb2();
    public static final Decorate.DecorateActor DECORATE_TOMB3 = buildDecorateTomb3();
    public static final Decorate.DecorateActor DECORATE_EXPLODING_WALL = buildDecorateExplodingWall();
    public static final Decorate.DecorateActor DECORATE_WARP_PIT = buildDecorateWarpPit();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL1 = buildDecorateWarpPortal1();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL2 = buildDecorateWarpPortal2();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL3 = buildDecorateWarpPortal3();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL4 = buildDecorateWarpPortal4();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL5 = buildDecorateWarpPortal5();
    public static final Decorate.DecorateActor DECORATE_PLAYER = buildDecoratePlayer();
    public static final Decorate.DecorateActor DECORATE_ZOMBIE = buildDecorateZombie();
    public static final Decorate.DecorateActor DECORATE_SKELETON = buildDecorateSkeleton();
    public static final Decorate.DecorateActor DECORATE_WALL_SKELETON = buildDecorateWallSkeleton();
    public static final Decorate.DecorateActor DECORATE_ORC = buildDecorateOrc();
    public static final Decorate.DecorateActor DECORATE_TROLL = buildDecorateTroll();
    public static final Decorate.DecorateActor DECORATE_DEMON = buildDecorateDemon();
    public static final Decorate.DecorateActor DECORATE_RED_DEMON = buildDecorateRedDemon();
    public static final Decorate.DecorateActor DECORATE_SPOOK = buildDecorateSpook();
    public static final Decorate.DecorateActor DECORATE_BAT = buildDecorateBat();
    public static final Decorate.DecorateActor DECORATE_MAGE = buildDecorateMage();
    public static final Decorate.DecorateActor DECORATE_EYE = buildDecorateEye();
    public static final Decorate.DecorateActor DECORATE_WET_MAN = buildDecorateWetMan();
    public static final Decorate.DecorateActor DECORATE_NEMESIS = buildDecorateNemesis();

    public static final Map<Integer, Decorate.DecorateActor> DECORATE_ABYSS_ALL = createDecorateAbyssAll();

    private static Decorate.DecorateActor buildDecoratePlayerShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_SHOT, 0, 0, 0, 1, 7 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                1, 0, 10000, 0, 0);
    }

    private static Decorate.DecorateActor buildDecoratePlayerBigShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, 0, 0, 0, 1, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 10000, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateMageShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_MAGE_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                2, 0, 10000, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateEyeShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_SHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_SHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_EYE_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                1, 0, 5000, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateNemesisShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKULL_SHOTPIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_NEMESIS_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                25, 0, 10000, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateExplosion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 2, Decorate.ActorAction.ACTION_EXPLOSION_DELAY)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_EXPLOSION, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, 0, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateBolt() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BOLTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BOLT2OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BOLT3OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_BOLT),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_BOLT, 5, 5, 5, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.BOOMSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateNuke() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.NUKEOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.NUKE2OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.NUKE3OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_NUKE),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_NUKE, 6, 6, 6, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.BOOMSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecoratePotion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.POTIONOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_POTION),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_POTION, 7, 7, 7, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.BOOMSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.CHESTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_CHEST, 21, 21, 21, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.BOOMSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateWaterChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.O_WATER_CHEST1PIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.O_WATER_CHEST2PIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_WATER_CHEST, 21, 21, 21, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.BOOMSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateFreezeTime() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TIMEOBJ1PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TIMEOBJ2PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_FREEZE_TIME),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_FREEZE_TIME, 57, 57, 57, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.BOOMSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL1, 12, 12, 12, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL2, 13, 13, 13, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 1, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL3, 14, 14, 14, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 2, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL4, 15, 15, 15, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 3, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll5() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL5, 16, 16, 16, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 4, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll6() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL6, 17, 17, 17, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 5, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll7() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL7, 18, 18, 18, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 6, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll8() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL8, 19, 19, 19, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 7, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyRed() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_RED, 8, 8, 8, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyYellow() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.YKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_YELLOW, 9, 9, 9, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 1, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyGreen() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_GREEN, 10, 10, 10, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 2, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyBlue() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_BLUE, 11, 11, 11, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 3, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyRed2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RKEY2PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_KEY),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_KEY_RED2, 29, 29, 29, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 4, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemRed() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_RED, 58, 58, 58, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemYellow() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.YGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.YGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_YELLOW, 59, 59, 59, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 3, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemGreen() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_GREEN, 60, 60, 60, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 1, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemBlue() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_BLUE, 61, 61, 61, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 2, 0);
    }

    private static Decorate.DecorateActor buildDecorateGemPurple() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PGEM2PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_GEM),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_GEM_PURPLE, 62, 62, 62, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 4, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TOMB1PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB1, 46, 46, 46, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TOMB2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB2, 47, 47, 47, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TOMB3PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB3, 48, 48, 48, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 0, 0);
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
                0, 0, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPit() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PITOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.PITOBJPIC, 8, Decorate.ActorAction.ACTION_WARP_TO_OTHER_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PIT, 54, 54, 54, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL1, 31, 31, 31, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 1, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL2, 32, 32, 32, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 2, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL3, 33, 33, 33, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 3, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL4, 34, 34, 34, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 4, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal5() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP4PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.OBJ_WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL5, 35, 35, 35, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryAbyss.SHOOTWALLSND, 0, 5, 0);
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
                0, 0, 0, 0, ACTOR_ID_PROJECTILE_PLAYER_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateZombie() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_APPEAR1PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_APPEAR2PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_APPEAR3PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_APPEAR4PIC, 24, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_WALK3PIC, 1, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_WALK1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_WALK2PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_WALK3PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_ATTACKPIC, 15, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_WALK1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_OUCHPIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_DIE1PIC, 16, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_DIE2PIC, 16, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_DIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ZOMB_DIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ZOMBIE, 53, 52, 0, 5, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_PURPLE_GEM, EgaColor.EGA_BRIGHT_MAGENTA, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                8, AudioRepositoryAbyss.SHOOTMONSTERSND, 2500, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateSkeleton() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_1PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_2PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_3PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_4PIC, 10, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_ATTACK_1PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_ATTACK_2PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_ATTACK_3PIC, 12, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_OUCHPIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_OUCHPIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_DEATH_1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_DEATH_2PIC, 18, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SKELETON_DEATH_2PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SKELETON, 55, 56, 0, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                6, AudioRepositoryAbyss.SHOOTMONSTERSND, 2036, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateWallSkeleton() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 2400, Decorate.ActorAction.ACTION_SPAWN_SKELETON),
                new Decorate.DecorateAnimationFrame(0, 12, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_RISE));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_WALL_SKELETON, 69, 70, 71, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                6, AudioRepositoryAbyss.SHOOTMONSTERSND, 0, ACTOR_ID_MONSTER_SKELETON, 0);
    }

    private static Decorate.DecorateActor buildDecorateOrc() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORC1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORC2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORC3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORC4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCATTACK2PIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORC1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCOUCHPIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCDIE1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCDIE1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCDIE3PIC, 18, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.ORCDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ORC, 23, 37, 42, 6, 32 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                4, AudioRepositoryAbyss.SHOOTMONSTERSND, 1536, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateTroll() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLL1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLL2PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLL3PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLL4PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLATTACK1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLATTACK2PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLATTACK3PIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLL1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLOUCHPIC, 14, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLDIE1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLDIE2PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLDIE3PIC, 18, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.TROLLDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_TROLL, 22, 36, 41, 14, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_BRIGHT_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                8, AudioRepositoryAbyss.SHOOTMONSTERSND, 2500, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateDemon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMON1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMON2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMON3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMON4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONATTACK3PIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMON1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONOUCHPIC, 15, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONDIE1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONDIE2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONDIE3PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.DEMONDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_DEMON, 26, 39, 44, 50, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                15, AudioRepositoryAbyss.SHOOTMONSTERSND, 2048, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateRedDemon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMON1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMON2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMON3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMON4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONATTACK3PIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMON1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONOUCHPIC, 15, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONDIE1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONDIE2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONDIE3PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.RED_DEMONDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_RED_DEMON, 20, 24, 30, 50, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                15, AudioRepositoryAbyss.SHOOTMONSTERSND, 2048, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateSpook() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK_INOUTPIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK_INOUTPIC, 7, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK1PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK2PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK3PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK4PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK3PIC, 10, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK2PIC, 10, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK_ATTACKPIC, 35, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK3PIC, 20, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOKHITPIC, 5, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK_INOUTPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK4PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK_INOUTPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK4PIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.SPOOK_INOUTPIC, 9, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 11, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SPOOK, 49, 50, 51, 5, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BROWN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                2, AudioRepositoryAbyss.SHOOTMONSTERSND, 1900, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateBat() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BAT1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BAT2PIC, 6, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BAT3PIC, 6, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BAT4PIC, 6, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BAT4PIC, 5, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BAT4PIC, 75, Decorate.ActorAction.ACTION_RUN_AWAY)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BATDIE1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.BATDIE2PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 18, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BAT, 25, 38, 43, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.ALWAYS, EgaColor.EGA_DARK_GRAY, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                4, AudioRepositoryAbyss.SHOOTMONSTERSND, 2000, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateMage() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGE1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGE2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGEATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGE1PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGEOUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGEDIE1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.MAGEDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_MAGE, 27, 40, 45, 5, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_ALL_GEMS, EgaColor.EGA_BRIGHT_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryAbyss.SHOOTMONSTERSND, 3072, 0, ACTOR_ID_PROJECTILE_MAGE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateEye() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_EYE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_EYE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_WALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_EYE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_EYE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_WALK1PIC, 10, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_OUCH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_OUCH2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_DEATH1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.EYE_DEATH2PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 22, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_EYE, 66, 67, 68, 14, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryAbyss.SHOOTMONSTERSND, 1200, 0, ACTOR_ID_PROJECTILE_EYE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateWetMan() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_BUBBLE1PIC, 13, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_BUBBLE2PIC, 15, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(0, 18, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_BUBBLE2PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_EYESPIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_RISE1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_RISE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_SINK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_RISE2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_RISE1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_EYESPIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_EYESPIC, 45, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_WALK1PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_WALK2PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_WALK3PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_WALK4PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_ATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_ATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_ATTACK3PIC, 10, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_OUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_DIE1PIC, 27, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_DIE2PIC, 29, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_DIE3PIC, 44, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_BUBBLE2PIC, 26, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.WET_BUBBLE1PIC, 23, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 22, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_WET_MAN, 63, 64, 65, 18, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BRIGHT_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                7, AudioRepositoryAbyss.SHOOTMONSTERSND, 2200, 0, 0);
    }

    private static Decorate.DecorateActor buildDecorateNemesis() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GREL1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GREL2PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GREL1PIC, 50, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELHITPIC, 6, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE2PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE3PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE4PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE5PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE5PIC, 1, Decorate.ActorAction.ACTION_DROP_ITEM)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphAbyss.GRELDIE6PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_NEMESIS, 28, 28, 28, 100, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_ALL_GEMS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryAbyss.SHOOTMONSTERSND, 2048, 0, ACTOR_ID_PROJECTILE_NEMESIS_SHOT);
    }

    private static Map<Integer, Decorate.DecorateActor> createDecorateAbyssAll() {
        Map<Integer, Decorate.DecorateActor> map = new HashMap<>();
        map.put(ACTOR_ID_TOMB1, DECORATE_TOMB1);
        map.put(ACTOR_ID_TOMB2, DECORATE_TOMB2);
        map.put(ACTOR_ID_TOMB3, DECORATE_TOMB3);
        map.put(ACTOR_ID_EXPLODING_WALL, DECORATE_EXPLODING_WALL);
        map.put(ACTOR_ID_WARP_PIT, DECORATE_WARP_PIT);
        map.put(ACTOR_ID_WARP_PORTAL1, DECORATE_WARP_PORTAL1);
        map.put(ACTOR_ID_WARP_PORTAL2, DECORATE_WARP_PORTAL2);
        map.put(ACTOR_ID_WARP_PORTAL3, DECORATE_WARP_PORTAL3);
        map.put(ACTOR_ID_WARP_PORTAL4, DECORATE_WARP_PORTAL4);
        map.put(ACTOR_ID_WARP_PORTAL5, DECORATE_WARP_PORTAL5);
        map.put(ACTOR_ID_PLAYER, DECORATE_PLAYER);
        map.put(ACTOR_ID_BONUS_EXPLOSION, DECORATE_EXPLOSION);
        map.put(ACTOR_ID_BONUS_BOLT, DECORATE_BOLT);
        map.put(ACTOR_ID_BONUS_NUKE, DECORATE_NUKE);
        map.put(ACTOR_ID_BONUS_POTION, DECORATE_POTION);
        map.put(ACTOR_ID_BONUS_CHEST, DECORATE_CHEST);
        map.put(ACTOR_ID_BONUS_WATER_CHEST, DECORATE_WATER_CHEST);
        map.put(ACTOR_ID_BONUS_FREEZE_TIME, DECORATE_FREEZE_TIME);
        map.put(ACTOR_ID_BONUS_SCROLL1, DECORATE_SCROLL1);
        map.put(ACTOR_ID_BONUS_SCROLL2, DECORATE_SCROLL2);
        map.put(ACTOR_ID_BONUS_SCROLL3, DECORATE_SCROLL3);
        map.put(ACTOR_ID_BONUS_SCROLL4, DECORATE_SCROLL4);
        map.put(ACTOR_ID_BONUS_SCROLL5, DECORATE_SCROLL5);
        map.put(ACTOR_ID_BONUS_SCROLL6, DECORATE_SCROLL6);
        map.put(ACTOR_ID_BONUS_SCROLL7, DECORATE_SCROLL7);
        map.put(ACTOR_ID_BONUS_SCROLL8, DECORATE_SCROLL8);
        map.put(ACTOR_ID_BONUS_KEY_RED, DECORATE_KEY_RED);
        map.put(ACTOR_ID_BONUS_KEY_YELLOW, DECORATE_KEY_YELLOW);
        map.put(ACTOR_ID_BONUS_KEY_GREEN, DECORATE_KEY_GREEN);
        map.put(ACTOR_ID_BONUS_KEY_BLUE, DECORATE_KEY_BLUE);
        map.put(ACTOR_ID_BONUS_KEY_RED2, DECORATE_KEY_RED2);
        map.put(ACTOR_ID_BONUS_GEM_RED, DECORATE_GEM_RED);
        map.put(ACTOR_ID_BONUS_GEM_YELLOW, DECORATE_GEM_YELLOW);
        map.put(ACTOR_ID_BONUS_GEM_GREEN, DECORATE_GEM_GREEN);
        map.put(ACTOR_ID_BONUS_GEM_BLUE, DECORATE_GEM_BLUE);
        map.put(ACTOR_ID_BONUS_GEM_PURPLE, DECORATE_GEM_PURPLE);
        map.put(ACTOR_ID_MONSTER_ZOMBIE, DECORATE_ZOMBIE);
        map.put(ACTOR_ID_MONSTER_SKELETON, DECORATE_SKELETON);
        map.put(ACTOR_ID_MONSTER_WALL_SKELETON, DECORATE_WALL_SKELETON);
        map.put(ACTOR_ID_MONSTER_ORC, DECORATE_ORC);
        map.put(ACTOR_ID_MONSTER_TROLL, DECORATE_TROLL);
        map.put(ACTOR_ID_MONSTER_DEMON, DECORATE_DEMON);
        map.put(ACTOR_ID_MONSTER_RED_DEMON, DECORATE_RED_DEMON);
        map.put(ACTOR_ID_MONSTER_SPOOK, DECORATE_SPOOK);
        map.put(ACTOR_ID_MONSTER_BAT, DECORATE_BAT);
        map.put(ACTOR_ID_MONSTER_MAGE, DECORATE_MAGE);
        map.put(ACTOR_ID_MONSTER_EYE, DECORATE_EYE);
        map.put(ACTOR_ID_MONSTER_WET_MAN, DECORATE_WET_MAN);
        map.put(ACTOR_ID_MONSTER_NEMESIS, DECORATE_NEMESIS);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_SHOT, DECORATE_PLAYER_SHOT);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, DECORATE_PLAYER_BIG_SHOT);
        map.put(ACTOR_ID_PROJECTILE_MAGE_SHOT, DECORATE_MAGE_SHOT);
        map.put(ACTOR_ID_PROJECTILE_EYE_SHOT, DECORATE_EYE_SHOT);
        map.put(ACTOR_ID_PROJECTILE_NEMESIS_SHOT, DECORATE_NEMESIS_SHOT);
        return Map.copyOf(map);
    }

    private DecorateAbyss() {}
}
