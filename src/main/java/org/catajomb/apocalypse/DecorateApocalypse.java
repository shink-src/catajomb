package org.catajomb.apocalypse;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.KeyId;

/**
 * Decorate actor definitions for DecorateApocalypse.
 */
public final class DecorateApocalypse {
    public static final int ACTOR_ID_PROJECTILE_PLAYER_SHOT = 70;
    public static final int ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT = 71;
    public static final int ACTOR_ID_PROJECTILE_WIZARD_SHOT = 72;
    public static final int ACTOR_ID_PROJECTILE_BLOB_SHOT = 73;
    public static final int ACTOR_ID_PROJECTILE_BUG_SHOT = 74;
    public static final int ACTOR_ID_PROJECTILE_TIME_LORD_SHOT = 75;
    public static final int ACTOR_ID_PROJECTILE_ANDROID_MAGE_SHOT = 76;
    public static final int ACTOR_ID_PROJECTILE_STOMPY_SHOT = 77;
    public static final int ACTOR_ID_PROJECTILE_RAY_SHOT = 78;
    public static final int ACTOR_ID_PROJECTILE_SKELETON_SHOT = 79;
    public static final int ACTOR_ID_PROJECTILE_ROBO_TANK_SHOT = 80;
    public static final int ACTOR_ID_PROJECTILE_EYE_SHOT = 81;
    public static final int ACTOR_ID_PROJECTILE_NEMESIS_SHOT = 82;
    public static final int ACTOR_ID_BONUS_EXPLOSION = 20;
    public static final int ACTOR_ID_BONUS_BOLT = 21;
    public static final int ACTOR_ID_BONUS_NUKE = 22;
    public static final int ACTOR_ID_BONUS_POTION = 23;
    public static final int ACTOR_ID_BONUS_CHEST = 24;
    public static final int ACTOR_ID_BONUS_WATER_CHEST = 25;
    public static final int ACTOR_ID_BONUS_FREEZE_TIME = 26;
    public static final int ACTOR_ID_BONUS_OLD_CHEST = 27;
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
    public static final int ACTOR_ID_EXPLODING_WALL = 4;
    public static final int ACTOR_ID_PORTAL = 5;
    public static final int ACTOR_ID_PLAYER = 11;
    public static final int ACTOR_ID_COLUMN1 = 90;
    public static final int ACTOR_ID_COLUMN2 = 91;
    public static final int ACTOR_ID_COLUMN3 = 92;
    public static final int ACTOR_ID_COLUMN4 = 93;
    public static final int ACTOR_ID_COLUMN5 = 94;
    public static final int ACTOR_ID_FAKE_WALL = 95;
    public static final int ACTOR_ID_FUTURE_FIRE_POT = 96;
    public static final int ACTOR_ID_OLD_FIRE_POT = 97;
    public static final int ACTOR_ID_FORCE_FIELD = 98;
    public static final int ACTOR_ID_MONSTER_NEMESIS = 52;
    public static final int ACTOR_ID_MONSTER_BOUNCE = 53;
    public static final int ACTOR_ID_MONSTER_BLOB = 54;
    public static final int ACTOR_ID_MONSTER_TIME_LORD = 55;
    public static final int ACTOR_ID_MONSTER_ANDROID_MAGE = 56;
    public static final int ACTOR_ID_MONSTER_CYBORG_DEMON = 57;
    public static final int ACTOR_ID_MONSTER_STOMPY = 58;
    public static final int ACTOR_ID_MONSTER_WIZARD = 59;
    public static final int ACTOR_ID_MONSTER_BUG = 60;
    public static final int ACTOR_ID_MONSTER_RUNNING_EYE = 61;
    public static final int ACTOR_ID_MONSTER_DEMON = 62;
    public static final int ACTOR_ID_MONSTER_AQUA_MAN = 63;
    public static final int ACTOR_ID_MONSTER_TROLL = 64;
    public static final int ACTOR_ID_MONSTER_RAY = 65;
    public static final int ACTOR_ID_MONSTER_SKELETON = 66;
    public static final int ACTOR_ID_MONSTER_ROBO_TANK = 67;
    public static final int ACTOR_ID_MONSTER_SHOOTER_EYE = 68;
    public static final int ACTOR_ID_MONSTER_INVIS_DUDE = 69;

    public static final Decorate.DecorateActor DECORATE_PLAYER_SHOT = buildDecoratePlayerShot();
    public static final Decorate.DecorateActor DECORATE_PLAYER_BIG_SHOT = buildDecoratePlayerBigShot();
    public static final Decorate.DecorateActor DECORATE_WIZARD_SHOT = buildDecorateWizardShot();
    public static final Decorate.DecorateActor DECORATE_BLOB_SHOT = buildDecorateBlobShot();
    public static final Decorate.DecorateActor DECORATE_BUG_SHOT = buildDecorateBugShot();
    public static final Decorate.DecorateActor DECORATE_TIME_LORD_SHOT = buildDecorateTimeLordShot();
    public static final Decorate.DecorateActor DECORATE_ANDROID_MAGE_SHOT = buildDecorateAndroidMageShot();
    public static final Decorate.DecorateActor DECORATE_STOMPY_SHOT = buildDecorateStompyShot();
    public static final Decorate.DecorateActor DECORATE_RAY_SHOT = buildDecorateRayShot();
    public static final Decorate.DecorateActor DECORATE_SKELETON_SHOT = buildDecorateSkeletonShot();
    public static final Decorate.DecorateActor DECORATE_ROBO_TANK_SHOT = buildDecorateRoboTankShot();
    public static final Decorate.DecorateActor DECORATE_EYE_SHOT = buildDecorateEyeShot();
    public static final Decorate.DecorateActor DECORATE_NEMESIS_SHOT = buildDecorateNemesisShot();
    public static final Decorate.DecorateActor DECORATE_EXPLOSION = buildDecorateExplosion();
    public static final Decorate.DecorateActor DECORATE_BOLT = buildDecorateBolt();
    public static final Decorate.DecorateActor DECORATE_NUKE = buildDecorateNuke();
    public static final Decorate.DecorateActor DECORATE_POTION = buildDecoratePotion();
    public static final Decorate.DecorateActor DECORATE_CHEST = buildDecorateChest();
    public static final Decorate.DecorateActor DECORATE_WATER_CHEST = buildDecorateWaterChest();
    public static final Decorate.DecorateActor DECORATE_OLD_CHEST = buildDecorateOldChest();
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
    public static final Decorate.DecorateActor DECORATE_EXPLODING_WALL = buildDecorateExplodingWall();
    public static final Decorate.DecorateActor DECORATE_PLAYER = buildDecoratePlayer();
    public static final Decorate.DecorateActor DECORATE_COLUMN1 = buildDecorateColumn1();
    public static final Decorate.DecorateActor DECORATE_COLUMN2 = buildDecorateColumn2();
    public static final Decorate.DecorateActor DECORATE_COLUMN3 = buildDecorateColumn3();
    public static final Decorate.DecorateActor DECORATE_COLUMN4 = buildDecorateColumn4();
    public static final Decorate.DecorateActor DECORATE_COLUMN5 = buildDecorateColumn5();
    public static final Decorate.DecorateActor DECORATE_TOMB1 = buildDecorateTomb1();
    public static final Decorate.DecorateActor DECORATE_TOMB2 = buildDecorateTomb2();
    public static final Decorate.DecorateActor DECORATE_FUTURE_FIRE_POT = buildDecorateFutureFirePot();
    public static final Decorate.DecorateActor DECORATE_OLD_FIRE_POT = buildDecorateOldFirePot();
    public static final Decorate.DecorateActor DECORATE_FAKE_WALL = buildDecorateFakeWall();
    public static final Decorate.DecorateActor DECORATE_PORTAL = buildDecoratePortal();
    public static final Decorate.DecorateActor DECORATE_FORCE_FIELD = buildDecorateForceField();
    public static final Decorate.DecorateActor DECORATE_NEMESIS = buildDecorateNemesis();
    public static final Decorate.DecorateActor DECORATE_WIZARD = buildDecorateWizard();
    public static final Decorate.DecorateActor DECORATE_BLOB = buildDecorateBlob();
    public static final Decorate.DecorateActor DECORATE_BUG = buildDecorateBug();
    public static final Decorate.DecorateActor DECORATE_TIME_LORD = buildDecorateTimeLord();
    public static final Decorate.DecorateActor DECORATE_ANDROID_MAGE = buildDecorateAndroidMage();
    public static final Decorate.DecorateActor DECORATE_CYBORG_DEMON = buildDecorateCyborgDemon();
    public static final Decorate.DecorateActor DECORATE_STOMPY = buildDecorateStompy();
    public static final Decorate.DecorateActor DECORATE_RUNNING_EYE = buildDecorateRunningEye();
    public static final Decorate.DecorateActor DECORATE_DEMON = buildDecorateDemon();
    public static final Decorate.DecorateActor DECORATE_AQUA_MAN = buildDecorateAquaMan();
    public static final Decorate.DecorateActor DECORATE_TROLL = buildDecorateTroll();
    public static final Decorate.DecorateActor DECORATE_RAY = buildDecorateRay();
    public static final Decorate.DecorateActor DECORATE_SKELETON = buildDecorateSkeleton();
    public static final Decorate.DecorateActor DECORATE_ROBO_TANK = buildDecorateRoboTank();
    public static final Decorate.DecorateActor DECORATE_SHOOTER_EYE = buildDecorateShooterEye();
    public static final Decorate.DecorateActor DECORATE_INVIS_DUDE = buildDecorateInvisDude();
    public static final Decorate.DecorateActor DECORATE_BOUNCE = buildDecorateBounce();

    public static final Map<Integer, Decorate.DecorateActor> DECORATE_ACTORS = createDecorateActorsMap();

    private static Decorate.DecorateActor buildDecoratePlayerShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, 0, 0, 0, 1, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWizardShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARD_SHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARD_SHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_WIZARD_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBlobShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOB_SHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOB_SHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_BLOB_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                2, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBugShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_SHOT1PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_SHOT1PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_BUG_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 8000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTimeLordShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT1PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT2PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_TIME_LORD_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                5, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateAndroidMageShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGESHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGESHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_ANDROID_MAGE_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                7, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateStompyShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYSHOT1PIC, 6, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYSHOT2PIC, 6, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYSHOT1PIC, 6, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYSHOT3PIC, 6, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYSHOT4PIC, 6, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_STOMPY_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_RISE,
                7, 0, 8500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateRayShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYSHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYSHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_RAY_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                5, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateSkeletonShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONESHOT1PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONESHOT2PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_SKELETON_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                7, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateRoboTankShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT1PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT2PIC, 10, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_ROBO_TANK_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                15, 0, 7000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateEyeShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_SHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_SHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_EYE_SHOT, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                5, 0, 5000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNemesisShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.SKULL_SHOTPIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BOLTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BOLT2OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BOLT3OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_BOLT),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_BOLT, 5, 5, 5, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNuke() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.NUKEOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.NUKE2OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.NUKE3OBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_NUKE),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_NUKE, 6, 6, 6, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePotion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.POTIONOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_POTION),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_POTION, 7, 7, 7, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CHESTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_CHEST, 49, 49, 49, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWaterChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.O_WATER_CHEST1PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.O_WATER_CHEST2PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.O_WATER_CHEST3PIC, 10, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_WATER_CHEST, 49, 49, 49, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateOldChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.OLD_CHESTPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_OLD_CHEST, 48, 48, 48, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateFreezeTime() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TIMEOBJ1PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TIMEOBJ2PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_FREEZE_TIME),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_FREEZE_TIME, 57, 57, 57, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryApocalypse.BOOMSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyRed() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.YKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.YGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PGEM1PIC, 30, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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

    private static Decorate.DecorateActor buildDecorateColumn1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.COLUMN1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_COLUMN1, 36, 36, 36, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateColumn2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.COLUMN2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_COLUMN2, 45, 45, 45, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateColumn3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.COLUMN3PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_COLUMN3, 46, 46, 46, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateColumn4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.COLUMN4PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_COLUMN4, 50, 50, 50, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateColumn5() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.COLUMN5PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_COLUMN5, 31, 31, 31, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TOMB1PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB1, 52, 52, 52, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTomb2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TOMB2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_TOMB2, 53, 53, 53, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateFutureFirePot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FFIRE_POTPIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_FUTURE_FIRE_POT, 37, 37, 37, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateOldFirePot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_DECORATION, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.OFIRE_POT1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.OFIRE_POT2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DECORATION));
        return new Decorate.DecorateActor(
                ACTOR_ID_OLD_FIRE_POT, 51, 51, 51, 1, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_DECORATION,
                0, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateFakeWall() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 10, Decorate.ActorAction.ACTION_FAKE_WALL)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        return new Decorate.DecorateActor(
                ACTOR_ID_FAKE_WALL, 32, 32, 32, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePortal() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 1, Decorate.ActorAction.ACTION_PORTAL_SOUND)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL1PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL2PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL3PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL4PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL5PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL6PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PORTAL1PIC, 6, Decorate.ActorAction.ACTION_WARP_TO_OTHER_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_PORTAL, 38, 38, 38, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateForceField() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_ARCH, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FORCE_FIELD_1PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FORCE_FIELD_2PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FORCE_FIELD_3PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FORCE_FIELD_4PIC, 10, Decorate.ActorAction.ACTION_FORCE_FIELD)
        ), Decorate.DecorateStateId.STATE_ID_ARCH));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_FORCE_FIELD, 47, 47, 47, 20, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_ARCH,
                94, AudioRepositoryApocalypse.SHOOTWALLSND, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNemesis() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GREL1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GREL2PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GREL1PIC, 50, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELHITPIC, 6, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE2PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE3PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE4PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE5PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE5PIC, 1, Decorate.ActorAction.ACTION_DROP_ITEM)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.GRELDIE6PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_NEMESIS, 26, 26, 26, 100, 25 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_ALL_GEMS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2048, 0L, ACTOR_ID_PROJECTILE_NEMESIS_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateWizard() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDWALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDWALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDWALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDWALK4PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDATTACK1PIC, 20, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDOUCHPIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDDEATH1PIC, 45, Decorate.ActorAction.ACTION_SMALL_MONSTER_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDDEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDDEATH3PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDDEATH4PIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.WIZARDDEATH4PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_WIZARD, 23, 23, 23, 10, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_BRIGHT_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 1536, 0L, ACTOR_ID_PROJECTILE_WIZARD_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateBlob() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBGND1PIC, 13, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBGND1PIC, 15, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBRISE1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBRISE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_SINK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBRISE2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBRISE1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBWALK1PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBWALK2PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBWALK3PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBWALK1PIC, 1, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBRISE2PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBDEATH1PIC, 30, Decorate.ActorAction.ACTION_EXPLODE_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBDEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BLOBDEATH3PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 30, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BLOB, 13, 13, 13, 13, 14 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_BRIGHT_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2200, 0L, ACTOR_ID_PROJECTILE_BLOB_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateBug() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_WALK1PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_WALK2PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_WALK3PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_ATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_ATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_ATTACK2PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_ATTACK1PIC, 15, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_WALK1PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_DEATH1PIC, 35, Decorate.ActorAction.ACTION_SMALL_MONSTER_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_DEATH2PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.BUG_DEATH2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BUG, 14, 14, 14, 10, 20 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_LIGHT_GRAY, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 1500, 0L, ACTOR_ID_PROJECTILE_BUG_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateTimeLord() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 13, Decorate.ActorAction.ACTION_HIDE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.HEADPIC, 1, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.HEADPIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.HEADPIC, 20, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 1, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_TIME_LORD, 29, 29, 29, 16, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BROWN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 3000, 0L, ACTOR_ID_PROJECTILE_TIME_LORD_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateAndroidMage() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEWALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEWALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEWALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEATTACK1PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEATTACK2PIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEDEATH1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEDEATH2PIC, 30, Decorate.ActorAction.ACTION_SMALL_MONSTER_SOUND)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.FMAGEDEATH3PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ANDROID_MAGE, 17, 17, 17, 12, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BRIGHT_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 3072, 0L, ACTOR_ID_PROJECTILE_ANDROID_MAGE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateCyborgDemon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORG1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORG2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORG3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORG4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGATTACK3PIC, 30, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGOUCHPIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGOUCHPIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGDIE1PIC, 30, Decorate.ActorAction.ACTION_LARGE_MONSTER_SOUND)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.CYBORGDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_CYBORG_DEMON, 15, 15, 15, 30, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_PURPLE_GEM, EgaColor.EGA_MAGENTA, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                15, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2048, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateStompy() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYWALK1PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYWALK2PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYWALK3PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYWALK4PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYATTACK2PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYATTACK2PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYDEATH1PIC, 45, Decorate.ActorAction.ACTION_EXPLODE_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYDEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYDEATH3PIC, 25, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.STOMPYDEATH4PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 10, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_STOMPY, 21, 21, 21, 20, 25 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 1800, 0L, ACTOR_ID_PROJECTILE_STOMPY_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateRunningEye() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_RUNNING_EYE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_RUNNING_EYE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_RUNNING_EYE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_RUNNING_EYE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_OUCH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_OUCH2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH2PIC, 22, Decorate.ActorAction.ACTION_SMALL_MONSTER_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH3PIC, 22, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH4PIC, 22, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_RUNNING_EYE, 27, 27, 27, 15, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_PURPLE_GEM, EgaColor.EGA_BRIGHT_MAGENTA, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 3500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateDemon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMON1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMON2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMON3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMON4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONATTACK3PIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMON1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONOUCHPIC, 15, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONDIE1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONDIE2PIC, 30, Decorate.ActorAction.ACTION_LARGE_MONSTER_SOUND)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.DEMONDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_DEMON, 30, 30, 30, 30, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                15, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2048, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateAquaMan() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKUNDER1PIC, 25, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKUNDER2PIC, 20, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKUNDER3PIC, 20, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKRISE1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKRISE2PIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_SINK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKRISE2PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKRISE1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKUNDER4PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKUNDER5PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKWALK1PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKWALK2PIC, 12, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKATTACKPIC, 10, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKWALK1PIC, 10, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH3PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH4PIC, 30, Decorate.ActorAction.ACTION_EXPLODE_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYESTALKDEATH5PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 1, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_AQUA_MAN, 12, 12, 12, 15, 32 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                7, AudioRepositoryApocalypse.SHOOTMONSTERSND, 1000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTroll() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLL1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLL2PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLL3PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLL4PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLLATTACK1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLLATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLL1PIC, 30, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLLOUCHPIC, 14, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLLDIE1PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLLDIE2PIC, 15, Decorate.ActorAction.ACTION_LARGE_MONSTER_SOUND)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.TROLLDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_TROLL, 22, 22, 22, 15, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                10, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2500, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateRay() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 20, Decorate.ActorAction.ACTION_HIDE_UNDER_WATER)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_RISE, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYRISEPIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_SINK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYRISEPIC, 30, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYFLY1PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYFLY2PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYFLY1PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYFLY3PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_WET_MAN)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYSHOOT1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYSHOOT2PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYSHOOT2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYDEATH1PIC, 50, Decorate.ActorAction.ACTION_SMALL_MONSTER_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAYDEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 22, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_RAY, 28, 28, 28, 15, 25 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_DARK_GRAY, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2200, 0L, ACTOR_ID_PROJECTILE_RAY_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateSkeleton() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEWALK1PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEWALK2PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEWALK3PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEWALK4PIC, 10, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEATTACK1PIC, 12, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEATTACK2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEATTACK2PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEATTACK3PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_PAIN));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEATTACK1PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEDEATH1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEDEATH2PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.RAMBONEDEATH3PIC, 20, Decorate.ActorAction.ACTION_LARGE_MONSTER_SOUND),
                new Decorate.DecorateAnimationFrame(0, 15, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SKELETON, 20, 20, 20, 12, 20 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_YELLOW_GEM, EgaColor.EGA_BRIGHT_YELLOW, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2036, 0L, ACTOR_ID_PROJECTILE_SKELETON_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateRoboTank() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKWALK1PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKWALK2PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKWALK3PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKWALK4PIC, 15, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKWALK1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKATTACK1PIC, 15, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKATTACK1PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKWALK1PIC, 15, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH3PIC, 25, Decorate.ActorAction.ACTION_EXPLODE_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH4PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.ROBOTANKDEATH4PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ROBO_TANK, 19, 19, 19, 25, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BRIGHT_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 1700, 0L, ACTOR_ID_PROJECTILE_ROBO_TANK_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateShooterEye() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK3PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK1PIC, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_WALK1PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_OUCH1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_OUCH2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH1PIC, 22, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH2PIC, 22, Decorate.ActorAction.ACTION_SMALL_MONSTER_SOUND),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH3PIC, 22, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.EYE_DEATH4PIC, 22, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_SHOOTER_EYE, 16, 16, 16, 15, 10 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_PURPLE_GEM, EgaColor.EGA_BRIGHT_MAGENTA, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryApocalypse.SHOOTMONSTERSND, 3000, 0L, ACTOR_ID_PROJECTILE_EYE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateInvisDude() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 25, Decorate.ActorAction.ACTION_CHASE_LIKE_INVIS_DUDE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 1, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(0, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_FIZZ1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_FIZZ2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_FIZZ3PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PEEK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_FIZZ1PIC, 8, Decorate.ActorAction.ACTION_FLASH),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_FIZZ2PIC, 8, Decorate.ActorAction.ACTION_FLASH),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_FIZZ3PIC, 8, Decorate.ActorAction.ACTION_FLASH)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_DEATH1PIC, 40, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_DEATH2PIC, 30, Decorate.ActorAction.ACTION_LARGE_MONSTER_SOUND)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.INVIS_DEATH3PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_INVIS_DUDE, 18, 18, 18, 20, 20 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_RED_GEM, EgaColor.EGA_RED, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                10, AudioRepositoryApocalypse.SHOOTMONSTERSND, 2048, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBounce() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_BOUNCE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_BOUNCE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT1PIC, 1, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP1PIC, 7, Decorate.ActorAction.ACTION_ITEM_DESTROYED),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP2PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphApocalypse.PSHOT_EXP3PIC, 7, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 7, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BOUNCE, 24, 24, 24, 10, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                10, AudioRepositoryApocalypse.SHOOTMONSTERSND, 4096, 0L, 0);
    }

    private static Map<Integer, Decorate.DecorateActor> createDecorateActorsMap() {
        Map<Integer, Decorate.DecorateActor> map = new HashMap<>();
        map.put(ACTOR_ID_EXPLODING_WALL, DECORATE_EXPLODING_WALL);
        map.put(ACTOR_ID_PORTAL, DECORATE_PORTAL);
        map.put(ACTOR_ID_PLAYER, DECORATE_PLAYER);
        map.put(ACTOR_ID_COLUMN1, DECORATE_COLUMN1);
        map.put(ACTOR_ID_COLUMN2, DECORATE_COLUMN2);
        map.put(ACTOR_ID_COLUMN3, DECORATE_COLUMN3);
        map.put(ACTOR_ID_COLUMN4, DECORATE_COLUMN4);
        map.put(ACTOR_ID_COLUMN5, DECORATE_COLUMN5);
        map.put(ACTOR_ID_TOMB1, DECORATE_TOMB1);
        map.put(ACTOR_ID_TOMB2, DECORATE_TOMB2);
        map.put(ACTOR_ID_FUTURE_FIRE_POT, DECORATE_FUTURE_FIRE_POT);
        map.put(ACTOR_ID_OLD_FIRE_POT, DECORATE_OLD_FIRE_POT);
        map.put(ACTOR_ID_FAKE_WALL, DECORATE_FAKE_WALL);
        map.put(ACTOR_ID_FORCE_FIELD, DECORATE_FORCE_FIELD);
        map.put(ACTOR_ID_BONUS_EXPLOSION, DECORATE_EXPLOSION);
        map.put(ACTOR_ID_BONUS_BOLT, DECORATE_BOLT);
        map.put(ACTOR_ID_BONUS_NUKE, DECORATE_NUKE);
        map.put(ACTOR_ID_BONUS_POTION, DECORATE_POTION);
        map.put(ACTOR_ID_BONUS_CHEST, DECORATE_CHEST);
        map.put(ACTOR_ID_BONUS_WATER_CHEST, DECORATE_WATER_CHEST);
        map.put(ACTOR_ID_BONUS_FREEZE_TIME, DECORATE_FREEZE_TIME);
        map.put(ACTOR_ID_BONUS_OLD_CHEST, DECORATE_OLD_CHEST);
        map.put(ACTOR_ID_BONUS_KEY_RED, DECORATE_KEY_RED);
        map.put(ACTOR_ID_BONUS_KEY_YELLOW, DECORATE_KEY_YELLOW);
        map.put(ACTOR_ID_BONUS_KEY_GREEN, DECORATE_KEY_GREEN);
        map.put(ACTOR_ID_BONUS_KEY_BLUE, DECORATE_KEY_BLUE);
        map.put(ACTOR_ID_BONUS_GEM_RED, DECORATE_GEM_RED);
        map.put(ACTOR_ID_BONUS_GEM_YELLOW, DECORATE_GEM_YELLOW);
        map.put(ACTOR_ID_BONUS_GEM_GREEN, DECORATE_GEM_GREEN);
        map.put(ACTOR_ID_BONUS_GEM_BLUE, DECORATE_GEM_BLUE);
        map.put(ACTOR_ID_BONUS_GEM_PURPLE, DECORATE_GEM_PURPLE);
        map.put(ACTOR_ID_MONSTER_NEMESIS, DECORATE_NEMESIS);
        map.put(ACTOR_ID_MONSTER_BOUNCE, DECORATE_BOUNCE);
        map.put(ACTOR_ID_MONSTER_BLOB, DECORATE_BLOB);
        map.put(ACTOR_ID_MONSTER_WIZARD, DECORATE_WIZARD);
        map.put(ACTOR_ID_MONSTER_BUG, DECORATE_BUG);
        map.put(ACTOR_ID_MONSTER_TIME_LORD, DECORATE_TIME_LORD);
        map.put(ACTOR_ID_MONSTER_ANDROID_MAGE, DECORATE_ANDROID_MAGE);
        map.put(ACTOR_ID_MONSTER_CYBORG_DEMON, DECORATE_CYBORG_DEMON);
        map.put(ACTOR_ID_MONSTER_STOMPY, DECORATE_STOMPY);
        map.put(ACTOR_ID_MONSTER_RUNNING_EYE, DECORATE_RUNNING_EYE);
        map.put(ACTOR_ID_MONSTER_DEMON, DECORATE_DEMON);
        map.put(ACTOR_ID_MONSTER_AQUA_MAN, DECORATE_AQUA_MAN);
        map.put(ACTOR_ID_MONSTER_TROLL, DECORATE_TROLL);
        map.put(ACTOR_ID_MONSTER_RAY, DECORATE_RAY);
        map.put(ACTOR_ID_MONSTER_SKELETON, DECORATE_SKELETON);
        map.put(ACTOR_ID_MONSTER_ROBO_TANK, DECORATE_ROBO_TANK);
        map.put(ACTOR_ID_MONSTER_SHOOTER_EYE, DECORATE_SHOOTER_EYE);
        map.put(ACTOR_ID_MONSTER_INVIS_DUDE, DECORATE_INVIS_DUDE);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_SHOT, DECORATE_PLAYER_SHOT);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, DECORATE_PLAYER_BIG_SHOT);
        map.put(ACTOR_ID_PROJECTILE_WIZARD_SHOT, DECORATE_WIZARD_SHOT);
        map.put(ACTOR_ID_PROJECTILE_BLOB_SHOT, DECORATE_BLOB_SHOT);
        map.put(ACTOR_ID_PROJECTILE_BUG_SHOT, DECORATE_BUG_SHOT);
        map.put(ACTOR_ID_PROJECTILE_TIME_LORD_SHOT, DECORATE_TIME_LORD_SHOT);
        map.put(ACTOR_ID_PROJECTILE_ANDROID_MAGE_SHOT, DECORATE_ANDROID_MAGE_SHOT);
        map.put(ACTOR_ID_PROJECTILE_STOMPY_SHOT, DECORATE_STOMPY_SHOT);
        map.put(ACTOR_ID_PROJECTILE_RAY_SHOT, DECORATE_RAY_SHOT);
        map.put(ACTOR_ID_PROJECTILE_SKELETON_SHOT, DECORATE_SKELETON_SHOT);
        map.put(ACTOR_ID_PROJECTILE_ROBO_TANK_SHOT, DECORATE_ROBO_TANK_SHOT);
        map.put(ACTOR_ID_PROJECTILE_EYE_SHOT, DECORATE_EYE_SHOT);
        map.put(ACTOR_ID_PROJECTILE_NEMESIS_SHOT, DECORATE_NEMESIS_SHOT);
        return Map.copyOf(map);
    }

    private DecorateApocalypse() {}
}
