package org.catajomb.cat3d;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.KeyId;

/**
 * Decorate actor definitions for DecorateCatacomb3D.
 */
public final class DecorateCatacomb3D {
    public static final int ACTOR_ID_PROJECTILE_PLAYER_SHOT = 70;
    public static final int ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT = 71;
    public static final int ACTOR_ID_PROJECTILE_MAGE_SHOT = 72;
    public static final int ACTOR_ID_BONUS_EXPLOSION = 20;
    public static final int ACTOR_ID_BONUS_BOLT = 21;
    public static final int ACTOR_ID_BONUS_NUKE = 22;
    public static final int ACTOR_ID_BONUS_POTION = 23;
    public static final int ACTOR_ID_BONUS_CHEST = 24;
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
    public static final int ACTOR_ID_GRELMINAR = 45;
    public static final int ACTOR_ID_NONE = 0;
    public static final int ACTOR_ID_EXPLODING_WALL = 4;
    public static final int ACTOR_ID_WARP_TO_LEVEL = 5;
    public static final int ACTOR_ID_WARP_PORTAL1 = 6;
    public static final int ACTOR_ID_WARP_PORTAL2 = 7;
    public static final int ACTOR_ID_WARP_PORTAL3 = 8;
    public static final int ACTOR_ID_WARP_PORTAL4 = 9;
    public static final int ACTOR_ID_PLAYER = 11;
    public static final int ACTOR_ID_MONSTER_ORC = 53;
    public static final int ACTOR_ID_MONSTER_TROLL = 54;
    public static final int ACTOR_ID_MONSTER_DEMON = 55;
    public static final int ACTOR_ID_MONSTER_BOUNCE = 56;
    public static final int ACTOR_ID_MONSTER_BAT = 58;
    public static final int ACTOR_ID_MONSTER_MAGE = 59;
    public static final int ACTOR_ID_MONSTER_NEMESIS = 62;

    public static final Decorate.DecorateActor DECORATE_PLAYER_SHOT = buildDecoratePlayerShot();
    public static final Decorate.DecorateActor DECORATE_PLAYER_BIG_SHOT = buildDecoratePlayerBigShot();
    public static final Decorate.DecorateActor DECORATE_MAGE_SHOT = buildDecorateMageShot();
    public static final Decorate.DecorateActor DECORATE_EXPLOSION = buildDecorateExplosion();
    public static final Decorate.DecorateActor DECORATE_BOLT = buildDecorateBolt();
    public static final Decorate.DecorateActor DECORATE_NUKE = buildDecorateNuke();
    public static final Decorate.DecorateActor DECORATE_POTION = buildDecoratePotion();
    public static final Decorate.DecorateActor DECORATE_CHEST = buildDecorateChest();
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
    public static final Decorate.DecorateActor DECORATE_GRELMINAR = buildDecorateGrelminar();
    public static final Decorate.DecorateActor DECORATE_EXPLODING_WALL = buildDecorateExplodingWall();
    public static final Decorate.DecorateActor DECORATE_WARP_TO_LEVEL = buildDecorateWarpToLevel();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL1 = buildDecorateWarpPortal1();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL2 = buildDecorateWarpPortal2();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL3 = buildDecorateWarpPortal3();
    public static final Decorate.DecorateActor DECORATE_WARP_PORTAL4 = buildDecorateWarpPortal4();
    public static final Decorate.DecorateActor DECORATE_PLAYER = buildDecoratePlayer();
    public static final Decorate.DecorateActor DECORATE_ORC = buildDecorateOrc();
    public static final Decorate.DecorateActor DECORATE_TROLL = buildDecorateTroll();
    public static final Decorate.DecorateActor DECORATE_DEMON = buildDecorateDemon();
    public static final Decorate.DecorateActor DECORATE_NEMESIS = buildDecorateNemesis();
    public static final Decorate.DecorateActor DECORATE_BAT = buildDecorateBat();
    public static final Decorate.DecorateActor DECORATE_MAGE = buildDecorateMage();
    public static final Decorate.DecorateActor DECORATE_BOUNCE = buildDecorateBounce();

    public static final Map<Integer, Decorate.DecorateActor> DECORATE_ACTORS = createDecorateActorsMap();

    private static Decorate.DecorateActor buildDecoratePlayerShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_SHOT, 0, 0, 0, 1, 7 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                1, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePlayerBigShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BIGPSHOT1PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BIGPSHOT2PIC, 8, Decorate.ActorAction.ACTION_PLAYER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BIGPSHOT2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, 0, 0, 0, 1, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                3, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateMageShot() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_MONSTER_PROJECTILE)
        ), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT2PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_PROJECTILE_MAGE_SHOT, 0, 0, 0, 1, 14 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY,
                4, 0, 10000, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateExplosion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_HIDDEN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 2, Decorate.ActorAction.ACTION_EXPLOSION_DELAY)
        ), Decorate.DecorateStateId.STATE_ID_HIDDEN));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.PSHOT1PIC, 8, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 8, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_EXPLOSION, 0, 0, 0, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_HIDDEN,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateBolt() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BOLTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BOLTOBJ2PIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_BOLT),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_BOLT, 5, 5, 5, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNuke() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.NUKEOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.NUKEOBJ2PIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_NUKE),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_NUKE, 6, 6, 6, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecoratePotion() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.POTIONOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_POTION),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_POTION, 7, 7, 7, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateChest() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.CHESTOBJPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_POINTS_FOR_CHEST),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_CHEST, 21, 21, 21, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL1, 12, 12, 12, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL2, 13, 13, 13, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 1L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL3, 14, 14, 14, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 2L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL4, 15, 15, 15, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 3L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll5() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL5, 16, 16, 16, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 4L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll6() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL6, 17, 17, 17, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 5L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll7() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL7, 18, 18, 18, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 6L, 0);
    }

    private static Decorate.DecorateActor buildDecorateScroll8() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.SCROLLOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_GIVE_SCROLL),
                new Decorate.DecorateAnimationFrame(0, 6, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_BONUS_SCROLL8, 19, 19, 19, 1, 0.5f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 7L, 0);
    }

    private static Decorate.DecorateActor buildDecorateKeyRed() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.RKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.YKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BKEYOBJPIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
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

    private static Decorate.DecorateActor buildDecorateGrelminar() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.NEMESISPIC, 8, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.NEMESISPIC, 1, Decorate.ActorAction.ACTION_GIVE_POINTS),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.NEMESISPIC, 60, Decorate.ActorAction.ACTION_VICTORY)
        ), Decorate.DecorateStateId.STATE_ID_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_GRELMINAR, 20, 20, 20, 1, 35 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 100000L, 0);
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

    private static Decorate.DecorateActor buildDecorateWarpToLevel() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP2PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP3PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP4PIC, 6, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 12, Decorate.ActorAction.ACTION_WARP_TO_OTHER_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_TO_LEVEL, 24, 24, 24, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, 0, 0, 0L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal1() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP2PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP3PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP4PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL1, 31, 31, 31, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryCatacomb3D.SHOOTWALLSND, 0, 1L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal2() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP2PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP3PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP4PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL2, 32, 32, 32, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryCatacomb3D.SHOOTWALLSND, 0, 2L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal3() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP2PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP3PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP4PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL3, 33, 33, 33, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryCatacomb3D.SHOOTWALLSND, 0, 3L, 0);
    }

    private static Decorate.DecorateActor buildDecorateWarpPortal4() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP2PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP3PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP4PIC, 12, Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        states.put(Decorate.DecorateStateId.STATE_ID_PICKUP, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.WARP1PIC, 8, Decorate.ActorAction.ACTION_WARP_INSIDE_LEVEL)
        ), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP));
        return new Decorate.DecorateActor(
                ACTOR_ID_WARP_PORTAL4, 34, 34, 34, 1, 0.333f,
                Decorate.ActorRadarVisibility.NEVER, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP,
                0, AudioRepositoryCatacomb3D.SHOOTWALLSND, 0, 4L, 0);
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
                ACTOR_ID_PLAYER, 0, 0, 0, 64, 0.4f,
                Decorate.ActorRadarVisibility.ALWAYS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, 0, 0, 0L, ACTOR_ID_PROJECTILE_PLAYER_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateOrc() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORC1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORC2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORC3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORC4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORCATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORCATTACK2PIC, 50, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORC1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORCOUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORCDIE1PIC, 8, Decorate.ActorAction.ACTION_GIVE_POINTS),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORCDIE1PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.ORCDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_ORC, 23, 37, 42, 3, 32 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                4, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 1536, 100L, 0);
    }

    private static Decorate.DecorateActor buildDecorateTroll() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLL1PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLL2PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLL3PIC, 13, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLL4PIC, 13, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLLATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLLATTACK2PIC, 50, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLL1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLLOUCHPIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLLDIE1PIC, 8, Decorate.ActorAction.ACTION_GIVE_POINTS),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLLDIE2PIC, 8, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.TROLLDIE3PIC, 16, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_TROLL, 22, 36, 41, 10, 40 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_GREEN_GEM, EgaColor.EGA_BRIGHT_GREEN, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                8, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 2500, 400L, 0);
    }

    private static Decorate.DecorateActor buildDecorateDemon() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMON1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMON2PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMON3PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMON4PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONATTACK1PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONATTACK2PIC, 20, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONATTACK3PIC, 30, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMON1PIC, 40, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONOUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONDIE1PIC, 20, Decorate.ActorAction.ACTION_GIVE_POINTS),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONDIE3PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.DEMONDIE3PIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_DEMON, 26, 39, 44, 50, 0.5f,
                Decorate.ActorRadarVisibility.WITH_BLUE_GEM, EgaColor.EGA_BLUE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                15, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 2048, 1000L, 0);
    }

    private static Decorate.DecorateActor buildDecorateNemesis() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GREL1PIC, 20, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GREL2PIC, 20, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELATTACKPIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GREL1PIC, 50, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELHITPIC, 6, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELDIE1PIC, 20, Decorate.ActorAction.ACTION_GIVE_POINTS),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELDIE3PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELDIE4PIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELDIE5PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.GRELDIE6PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_NEMESIS, 28, 28, 28, 100, 56 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.WITH_ALL_GEMS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 2048, 10000L, ACTOR_ID_PROJECTILE_MAGE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateBat() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BAT1PIC, 6, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BAT2PIC, 6, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BAT3PIC, 6, Decorate.ActorAction.ACTION_CHASE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BAT4PIC, 6, Decorate.ActorAction.ACTION_CHASE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BAT4PIC, 5, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BAT4PIC, 75, Decorate.ActorAction.ACTION_RUN_AWAY)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BATDIE1PIC, 18, Decorate.ActorAction.ACTION_GIVE_POINTS),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BATDIE2PIC, 18, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(0, 18, Decorate.ActorAction.ACTION_REMOVE)
        ), Decorate.DecorateStateId.STATE_ID_DYING));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BAT, 25, 38, 43, 1, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.ALWAYS, EgaColor.EGA_DARK_GRAY, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                4, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 2000, 100L, 0);
    }

    private static Decorate.DecorateActor buildDecorateMage() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGE1PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGE2PIC, 20, Decorate.ActorAction.ACTION_CHASE_LIKE_MAGE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGEATTACKPIC, 20, Decorate.ActorAction.ACTION_NONE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGEATTACKPIC, 30, Decorate.ActorAction.ACTION_ATTACK),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGE1PIC, 100, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_PAIN, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGEOUCHPIC, 10, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_DYING, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGEDIE1PIC, 20, Decorate.ActorAction.ACTION_GIVE_POINTS)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        states.put(Decorate.DecorateStateId.STATE_ID_DEAD, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.MAGEDIE2PIC, 20, Decorate.ActorAction.ACTION_NONE)
        ), Decorate.DecorateStateId.STATE_ID_DEAD));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_MAGE, 27, 40, 45, 5, 0.5f,
                Decorate.ActorRadarVisibility.WITH_ALL_GEMS, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                0, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 2048, 600L, ACTOR_ID_PROJECTILE_MAGE_SHOT);
    }

    private static Decorate.DecorateActor buildDecorateBounce() {
        Map<Decorate.DecorateStateId, Decorate.DecorateState> states = new EnumMap<>(Decorate.DecorateStateId.class);
        states.put(Decorate.DecorateStateId.STATE_ID_WALK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BIGPSHOT1PIC, 8, Decorate.ActorAction.ACTION_BOUNCE),
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BIGPSHOT2PIC, 8, Decorate.ActorAction.ACTION_BOUNCE)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        states.put(Decorate.DecorateStateId.STATE_ID_ATTACK, new Decorate.DecorateState(List.of(
                new Decorate.DecorateAnimationFrame(EgaGraphCatacomb3D.BIGPSHOT1PIC, 1, Decorate.ActorAction.ACTION_ATTACK)
        ), Decorate.DecorateStateId.STATE_ID_WALK));
        return new Decorate.DecorateActor(
                ACTOR_ID_MONSTER_BOUNCE, 29, 29, 29, 10, 24 * Decorate.PIXEL_RADIUS,
                Decorate.ActorRadarVisibility.FLICKERING, EgaColor.EGA_BRIGHT_WHITE, Map.copyOf(states), Decorate.DecorateStateId.STATE_ID_WALK,
                10, AudioRepositoryCatacomb3D.SHOOTMONSTERSND, 4096, 0L, 0);
    }

    private static Map<Integer, Decorate.DecorateActor> createDecorateActorsMap() {
        Map<Integer, Decorate.DecorateActor> map = new HashMap<>();
        map.put(ACTOR_ID_EXPLODING_WALL, DECORATE_EXPLODING_WALL);
        map.put(ACTOR_ID_WARP_TO_LEVEL, DECORATE_WARP_TO_LEVEL);
        map.put(ACTOR_ID_WARP_PORTAL1, DECORATE_WARP_PORTAL1);
        map.put(ACTOR_ID_WARP_PORTAL2, DECORATE_WARP_PORTAL2);
        map.put(ACTOR_ID_WARP_PORTAL3, DECORATE_WARP_PORTAL3);
        map.put(ACTOR_ID_WARP_PORTAL4, DECORATE_WARP_PORTAL4);
        map.put(ACTOR_ID_PLAYER, DECORATE_PLAYER);
        map.put(ACTOR_ID_BONUS_EXPLOSION, DECORATE_EXPLOSION);
        map.put(ACTOR_ID_BONUS_BOLT, DECORATE_BOLT);
        map.put(ACTOR_ID_BONUS_NUKE, DECORATE_NUKE);
        map.put(ACTOR_ID_BONUS_POTION, DECORATE_POTION);
        map.put(ACTOR_ID_BONUS_CHEST, DECORATE_CHEST);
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
        map.put(ACTOR_ID_GRELMINAR, DECORATE_GRELMINAR);
        map.put(ACTOR_ID_MONSTER_ORC, DECORATE_ORC);
        map.put(ACTOR_ID_MONSTER_TROLL, DECORATE_TROLL);
        map.put(ACTOR_ID_MONSTER_DEMON, DECORATE_DEMON);
        map.put(ACTOR_ID_MONSTER_BOUNCE, DECORATE_BOUNCE);
        map.put(ACTOR_ID_MONSTER_BAT, DECORATE_BAT);
        map.put(ACTOR_ID_MONSTER_MAGE, DECORATE_MAGE);
        map.put(ACTOR_ID_MONSTER_NEMESIS, DECORATE_NEMESIS);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_SHOT, DECORATE_PLAYER_SHOT);
        map.put(ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT, DECORATE_PLAYER_BIG_SHOT);
        map.put(ACTOR_ID_PROJECTILE_MAGE_SHOT, DECORATE_MAGE_SHOT);
        return Map.copyOf(map);
    }

    private DecorateCatacomb3D() {}
}
