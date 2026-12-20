package org.catajomb.cat3d;

import org.catajomb.engine.Decorate;
import org.catajomb.engine.GameId;
import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.SavedGameInDosFormat;

/**
 * Converts DOS-format saved game objects into Catajomb actors and animation frames (SavedGameConverterCatacomb3D).
 */
public final class SavedGameConverterCatacomb3D implements ISavedGameConverter {
    private final GameId gameId;

    // obclass definitions as seen in C3_DEF.H
    private static final int OBCLASS_NOTHING = 0;
    private static final int OBCLASS_PLAYER = 1;
    private static final int OBCLASS_BONUS = 2;
    private static final int OBCLASS_ORC = 3;
    private static final int OBCLASS_BAT = 4;
    private static final int OBCLASS_SKELETON = 5;
    private static final int OBCLASS_TROLL = 6;
    private static final int OBCLASS_DEMON = 7;
    private static final int OBCLASS_MAGE = 8;
    private static final int OBCLASS_PLAYER_SHOT = 9;
    private static final int OBCLASS_BIG_PLAYER_SHOT = 10;
    private static final int OBCLASS_MAGE_SHOT = 11;
    private static final int OBCLASS_INERT = 12;
    private static final int OBCLASS_BOUNCE = 13;
    private static final int OBCLASS_GRELMINAR = 14;
    private static final int OBCLASS_GATE = 15;
    // State pointers as conveniently documented in ReflectionHLE (statetype_ptr_conversion.c).
    private static final int[] S_PSHOT1 = { 0x149A, 0x1776 };
    private static final int[] S_PSHOT2 = { 0x14A4, 0x1780 };
    private static final int[] S_SHOTEXPLODE = { 0x14AE, 0x178A };
    private static final int[] S_BIGPSHOT1 = { 0x14B8, 0x1794 };
    private static final int[] S_BIGPSHOT2 = { 0x14C2, 0x179E };
    private static final int[] S_PLAYER = { 0x14CC, 0x17A8 };
    private static final int[] S_BOLTBONUS = { 0x17C4, 0x17C4 };
    private static final int[] S_BOLTBONUS2 = { 0x17CE, 0x17CE };
    private static final int[] S_NUKEBONUS = { 0x17D8, 0x17D8 };
    private static final int[] S_NUKEBONUS2 = { 0x17E2, 0x17E2 };
    private static final int[] S_POTIONBONUS = { 0x17EC, 0x17EC };
    private static final int[] S_RKEYBONUS = { 0x17F6, 0x17F6 };
    private static final int[] S_YKEYBONUS = { 0x1800, 0x1800 };
    private static final int[] S_GKEYBONUS = { 0x180A, 0x180A };
    private static final int[] S_BKEYBONUS = { 0x1814, 0x1814 };
    private static final int[] S_SCROLLBONUS = { 0x181E, 0x181E };
    private static final int[] S_CHESTBONUS = { 0x1828, 0x1828 };
    private static final int[] S_GOALBONUS = { 0x1832, 0x1832 };
    private static final int[] S_WALLDIE1 = { 0x183C, 0x183C };
    private static final int[] S_WALLDIE2 = { 0x1846, 0x1846 };
    private static final int[] S_WALLDIE3 = { 0x1850, 0x1850 };
    private static final int[] S_WALLDIE4 = { 0x185A, 0x185A };
    private static final int[] S_WALLDIE5 = { 0x1864, 0x1864 };
    private static final int[] S_WALLDIE6 = { 0x186E, 0x186E };
    private static final int[] S_GATE1 = { 0x159C, 0x1878 };
    private static final int[] S_GATE2 = { 0x15A6, 0x1882 };
    private static final int[] S_GATE3 = { 0x15B0, 0x188C };
    private static final int[] S_GATE4 = { 0x15BA, 0x1896 };
    private static final int[] S_FGATE1 = { 0x15C4, 0x18A0 };
    private static final int[] S_FGATE2 = { 0x15CE, 0x18AA };
    private static final int[] S_FGATE3 = { 0x15D8, 0x18B4 };
    private static final int[] S_FGATE4 = { 0x15E2, 0x18BE };
    private static final int[] S_TROLLPAUSE = { 0x15EC, 0x18C8 };
    private static final int[] S_TROLL1 = { 0x15F6, 0x18D2 };
    private static final int[] S_TROLL2 = { 0x1600, 0x18DC };
    private static final int[] S_TROLL3 = { 0x160A, 0x18E6 };
    private static final int[] S_TROLL4 = { 0x1614, 0x18F0 };
    private static final int[] S_TROLLATTACK1 = { 0x161E, 0x18FA };
    private static final int[] S_TROLLATTACK2 = { 0x1628, 0x1904 };
    private static final int[] S_TROLLATTACK3 = { 0x1632, 0x190E };
    private static final int[] S_TROLLOUCH = { 0x163C, 0x1918 };
    private static final int[] S_TROLLDIE1 = { 0x1646, 0x1922 };
    private static final int[] S_TROLLDIE2 = { 0x1650, 0x192C };
    private static final int[] S_TROLLDIE3 = { 0x1936, 0x1936 };
    private static final int[] S_ORCPAUSE = { 0x1664, 0x1940 };
    private static final int[] S_ORC1 = { 0x166E, 0x194A };
    private static final int[] S_ORC2 = { 0x1678, 0x1954 };
    private static final int[] S_ORC3 = { 0x1682, 0x195E };
    private static final int[] S_ORC4 = { 0x168C, 0x1968 };
    private static final int[] S_ORCATTACK1 = { 0x1696, 0x1972 };
    private static final int[] S_ORCATTACK2 = { 0x16A0, 0x197C };
    private static final int[] S_ORCATTACK3 = { 0x16AA, 0x1986 };
    private static final int[] S_ORCOUCH = { 0x16B4, 0x1990 };
    private static final int[] S_ORCDIE1 = { 0x16BE, 0x199A };
    private static final int[] S_ORCDIE2 = { 0x16C8, 0x19A4 };
    private static final int[] S_ORCDIE3 = { 0x19AE, 0x19AE };
    private static final int[] S_DEMONPAUSE = { 0x16DC, 0x19B8 };
    private static final int[] S_DEMON1 = { 0x16E6, 0x19C2 };
    private static final int[] S_DEMON2 = { 0x16F0, 0x19CC };
    private static final int[] S_DEMON3 = { 0x16FA, 0x19D6 };
    private static final int[] S_DEMON4 = { 0x1704, 0x19E0 };
    private static final int[] S_DEMONATTACK1 = { 0x170E, 0x19EA };
    private static final int[] S_DEMONATTACK2 = { 0x1718, 0x19F4 };
    private static final int[] S_DEMONATTACK3 = { 0x1722, 0x19FE };
    private static final int[] S_DEMONOUCH = { 0x172C, 0x1A08 };
    private static final int[] S_DEMONDIE1 = { 0x1736, 0x1A12 };
    private static final int[] S_DEMONDIE2 = { 0x1740, 0x1A1C };
    private static final int[] S_DEMONDIE3 = { 0x1A26, 0x1A26 };
    private static final int[] S_MSHOT1 = { 0x1754, 0x1A30 };
    private static final int[] S_MSHOT2 = { 0x175E, 0x1A3A };
    private static final int[] S_MAGEPAUSE = { 0x1768, 0x1A44 };
    private static final int[] S_MAGE1 = { 0x1772, 0x1A4E };
    private static final int[] S_MAGE2 = { 0x177C, 0x1A58 };
    private static final int[] S_MAGEATTACK1 = { 0x1786, 0x1A62 };
    private static final int[] S_MAGEATTACK2 = { 0x1790, 0x1A6C };
    private static final int[] S_MAGEATTACK3 = { 0x179A, 0x1A76 };
    private static final int[] S_MAGEOUCH = { 0x17A4, 0x1A80 };
    private static final int[] S_MAGEDIE1 = { 0x17AE, 0x1A8A };
    private static final int[] S_MAGEDIE2 = { 0x1A94, 0x1A94 };
    private static final int[] S_GRELPAUSE = { 0x17C2, 0x1A9E };
    private static final int[] S_GREL1 = { 0x17CC, 0x1AA8 };
    private static final int[] S_GREL2 = { 0x17D6, 0x1AB2 };
    private static final int[] S_GRELATTACK1 = { 0x17E0, 0x1ABC };
    private static final int[] S_GRELATTACK2 = { 0x17EA, 0x1AC6 };
    private static final int[] S_GRELATTACK3 = { 0x17F4, 0x1AD0 };
    private static final int[] S_GRELOUCH = { 0x17FE, 0x1ADA };
    private static final int[] S_GRELDIE1 = { 0x1808, 0x1AE4 };
    private static final int[] S_GRELDIE2 = { 0x1812, 0x1AEE };
    private static final int[] S_GRELDIE3 = { 0x181C, 0x1AF8 };
    private static final int[] S_GRELDIE4 = { 0x1826, 0x1B02 };
    private static final int[] S_GRELDIE5 = { 0x1830, 0x1B0C };
    private static final int[] S_GRELDIE6 = { 0x1B16, 0x1B16 };
    private static final int[] S_BAT1 = { 0x1844, 0x1B20 };
    private static final int[] S_BAT2 = { 0x184E, 0x1B2A };
    private static final int[] S_BAT3 = { 0x1858, 0x1B34 };
    private static final int[] S_BAT4 = { 0x1862, 0x1B3E };
    private static final int[] S_BATPAST = { 0x186C, 0x1B48 };
    private static final int[] S_BATDIE1 = { 0x1876, 0x1B52 };
    private static final int[] S_BATDIE2 = { 0x1880, 0x1B5C };
    private static final int[] S_BOUNCE1 = { 0x188A, 0x1B66 };
    private static final int[] S_BOUNCE2 = { 0x1894, 0x1B70 };

    public SavedGameConverterCatacomb3D(GameId gameId) {
        this.gameId = gameId;
    }

    private int getActorIdOfBonus(int state16, int temp1) {
        int i = getGameIndex();
        int actorId =
            (state16 == S_BOLTBONUS[i] || state16 == S_BOLTBONUS2[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_BOLT :
            (state16 == S_NUKEBONUS[i] || state16 == S_NUKEBONUS2[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_NUKE :
            (state16 == S_POTIONBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_POTION :
            (state16 == S_RKEYBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_KEY_RED :
            (state16 == S_YKEYBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_KEY_YELLOW :
            (state16 == S_GKEYBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_KEY_GREEN :
            (state16 == S_BKEYBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_KEY_BLUE :
            (state16 == S_SCROLLBONUS[i] && temp1 == 7) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL1 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 8) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL2 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 9) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL3 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 10) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL4 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 11) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL5 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 12) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL6 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 13) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL7 :
            (state16 == S_SCROLLBONUS[i] && temp1 == 14) ? DecorateCatacomb3D.ACTOR_ID_BONUS_SCROLL8 :
            (state16 == S_CHESTBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_BONUS_CHEST :
            (state16 == S_GOALBONUS[i]) ? DecorateCatacomb3D.ACTOR_ID_GRELMINAR :
            0;

        return actorId;
    }

    private int getActorIdOfGate(int state16, int temp1) {
        int actorId = 0;
        if (temp1 == 0)
        {
            actorId = DecorateCatacomb3D.ACTOR_ID_WARP_TO_LEVEL;
        }
        else
        {
            int i = getGameIndex();
            actorId =
                (state16 == S_GATE1[i] || state16 == S_FGATE1[i]) ? DecorateCatacomb3D.ACTOR_ID_WARP_PORTAL1 :
                (state16 == S_GATE2[i] || state16 == S_FGATE2[i]) ? DecorateCatacomb3D.ACTOR_ID_WARP_PORTAL2 :
                (state16 == S_GATE3[i] || state16 == S_FGATE3[i]) ? DecorateCatacomb3D.ACTOR_ID_WARP_PORTAL3 :
                (state16 == S_GATE4[i] || state16 == S_FGATE4[i]) ? DecorateCatacomb3D.ACTOR_ID_WARP_PORTAL4 :
                0;
        }
        return actorId;
    }

    @Override
    public int getActorId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        int actorId = 0;
        switch (dosObject.obclass)
        {
        case OBCLASS_PLAYER:
            actorId = DecorateCatacomb3D.ACTOR_ID_PLAYER;
            break;
        case OBCLASS_BONUS:
            actorId = getActorIdOfBonus(dosObject.state16, dosObject.temp1);
            break;
        case OBCLASS_ORC:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_ORC;
            break;
        case OBCLASS_BAT:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_BAT;
            break;
        case OBCLASS_SKELETON:
            // Not used in Catacomb 3D.
            break;
        case OBCLASS_TROLL:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_TROLL;
            break;
        case OBCLASS_DEMON:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_DEMON;
            break;
        case OBCLASS_MAGE:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_MAGE;
            break;
        case OBCLASS_PLAYER_SHOT:
            actorId = DecorateCatacomb3D.ACTOR_ID_PROJECTILE_PLAYER_SHOT;
            break;
        case OBCLASS_BIG_PLAYER_SHOT:
            actorId = DecorateCatacomb3D.ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT;
            break;
        case OBCLASS_MAGE_SHOT:
            actorId = DecorateCatacomb3D.ACTOR_ID_PROJECTILE_MAGE_SHOT;
            break;
        case OBCLASS_INERT:
            actorId = getActorIdOfInert(dosObject.state16);
            break;
        case OBCLASS_BOUNCE:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_BOUNCE;
            break;
        case OBCLASS_GRELMINAR:
            actorId = DecorateCatacomb3D.ACTOR_ID_MONSTER_NEMESIS;
            break;
        case OBCLASS_GATE:
            actorId = getActorIdOfGate(dosObject.state16, dosObject.temp1);
            break;
        }
        return actorId;
    }

    @Override
    public boolean isInertObject(int obclass) {
        return obclass == OBCLASS_INERT;
    }

    private int getActorIdOfInert(int state16) {
        int i = getGameIndex();
        int actorId =
            (state16 == S_WALLDIE1[i] || state16 == S_WALLDIE2[i] || state16 == S_WALLDIE3[i] || state16 == S_WALLDIE4[i] || state16 == S_WALLDIE5[i] || state16 == S_WALLDIE6[i]) ? DecorateCatacomb3D.ACTOR_ID_EXPLODING_WALL :
            (state16 == S_TROLLDIE1[i] || state16 == S_TROLLDIE2[i] || state16 == S_TROLLDIE3[i]) ? DecorateCatacomb3D.ACTOR_ID_MONSTER_TROLL :
            (state16 == S_ORCDIE1[i] || state16 == S_ORCDIE2[i] || state16 == S_ORCDIE3[i]) ? DecorateCatacomb3D.ACTOR_ID_MONSTER_ORC :
            (state16 == S_DEMONDIE1[i] || state16 == S_DEMONDIE2[i] || state16 == S_DEMONDIE3[i]) ? DecorateCatacomb3D.ACTOR_ID_MONSTER_DEMON :
            (state16 == S_MAGEDIE1[i] || state16 == S_MAGEDIE2[i]) ? DecorateCatacomb3D.ACTOR_ID_MONSTER_MAGE :
            (state16 == S_GRELDIE1[i] || state16 == S_GRELDIE2[i] || state16 == S_GRELDIE3[i] || state16 == S_GRELDIE4[i] || state16 == S_GRELDIE5[i] || state16 == S_GRELDIE6[i]) ? DecorateCatacomb3D.ACTOR_ID_MONSTER_NEMESIS :
            (state16 == S_BATDIE1[i] || state16 == S_BATDIE2[i]) ? DecorateCatacomb3D.ACTOR_ID_MONSTER_BAT :
            0;
        return actorId;
    }

    @Override
    public Decorate.DecorateStateId getDecorateStateId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        Decorate.DecorateStateId stateId = Decorate.DecorateStateId.STATE_ID_WALK;
        int state16 = dosObject.state16;
        int i = getGameIndex();

        if (
            state16 == S_ORC1[i] ||
            state16 == S_ORC2[i] ||
            state16 == S_ORC3[i] ||
            state16 == S_ORC4[i] ||
            state16 == S_TROLL1[i] ||
            state16 == S_TROLL2[i] ||
            state16 == S_TROLL3[i] ||
            state16 == S_TROLL4[i] ||
            state16 == S_DEMON1[i] ||
            state16 == S_DEMON2[i] ||
            state16 == S_DEMON3[i] ||
            state16 == S_DEMON4[i] ||
            state16 == S_GREL1[i] ||
            state16 == S_GREL2[i] ||
            state16 == S_BAT1[i] ||
            state16 == S_BAT2[i] ||
            state16 == S_BAT3[i] ||
            state16 == S_BAT4[i] ||
            state16 == S_MAGE1[i] ||
            state16 == S_MAGE2[i] ||
            state16 == S_PLAYER[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_WALK;
        }
        else if (
            state16 == S_TROLLATTACK1[i] ||
            state16 == S_TROLLATTACK2[i] ||
            state16 == S_TROLLATTACK3[i] ||
            state16 == S_ORCATTACK1[i] ||
            state16 == S_ORCATTACK2[i] ||
            state16 == S_ORCATTACK3[i] ||
            state16 == S_DEMONATTACK1[i] ||
            state16 == S_DEMONATTACK2[i] ||
            state16 == S_DEMONATTACK3[i] ||
            state16 == S_BATPAST[i] ||
            state16 == S_MAGEATTACK1[i] ||
            state16 == S_MAGEATTACK2[i] ||
            state16 == S_MAGEATTACK3[i] ||
            state16 == S_GRELATTACK1[i] ||
            state16 == S_GRELATTACK2[i] ||
            state16 == S_GRELATTACK3[i] ||
            state16 == S_TROLLPAUSE[i] ||
            state16 == S_TROLLPAUSE[i] ||
            state16 == S_DEMONPAUSE[i] ||
            state16 == S_MAGEPAUSE[i] ||
            state16 == S_GRELPAUSE[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_ATTACK;
        }
        else if (
            state16 == S_TROLLOUCH[i] ||
            state16 == S_ORCOUCH[i] ||
            state16 == S_DEMONOUCH[i] ||
            state16 == S_MAGEOUCH[i] ||
            state16 == S_GRELOUCH[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_PAIN;
        }
        else if (
            state16 == S_ORCDIE1[i] ||
            state16 == S_ORCDIE2[i] ||
            state16 == S_TROLLDIE1[i] ||
            state16 == S_TROLLDIE2[i] ||
            state16 == S_DEMONDIE1[i] ||
            state16 == S_DEMONDIE2[i] ||
            state16 == S_MAGEDIE1[i] ||
            state16 == S_GRELDIE1[i] ||
            state16 == S_GRELDIE2[i] ||
            state16 == S_GRELDIE3[i] ||
            state16 == S_GRELDIE4[i] ||
            state16 == S_GRELDIE5[i] ||
            state16 == S_BATDIE1[i] ||
            state16 == S_BATDIE2[i] ||
            state16 == S_SHOTEXPLODE[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_DYING;
        }
        else if (
            state16 == S_WALLDIE1[i] ||
            state16 == S_WALLDIE2[i] ||
            state16 == S_WALLDIE3[i] ||
            state16 == S_WALLDIE4[i] ||
            state16 == S_WALLDIE5[i] ||
            state16 == S_WALLDIE6[i] ||
            state16 == S_ORCDIE3[i] ||
            state16 == S_TROLLDIE3[i] ||
            state16 == S_DEMONDIE3[i] ||
            state16 == S_MAGEDIE2[i] ||
            state16 == S_GRELDIE6[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_DEAD;
        }
        else if (
            state16 == S_PSHOT1[i] ||
            state16 == S_PSHOT2[i] ||
            state16 == S_BIGPSHOT1[i] ||
            state16 == S_BIGPSHOT2[i] ||
            state16 == S_MSHOT1[i] ||
            state16 == S_MSHOT2[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY;
        }
        else if (
            state16 == S_BOLTBONUS[i] ||
            state16 == S_BOLTBONUS2[i] ||
            state16 == S_NUKEBONUS[i] ||
            state16 == S_NUKEBONUS2[i] ||
            state16 == S_POTIONBONUS[i] ||
            state16 == S_RKEYBONUS[i] ||
            state16 == S_YKEYBONUS[i] ||
            state16 == S_GKEYBONUS[i] ||
            state16 == S_BKEYBONUS[i] ||
            state16 == S_SCROLLBONUS[i] ||
            state16 == S_CHESTBONUS[i] ||
            state16 == S_GOALBONUS[i] ||
            state16 == S_GATE1[i] ||
            state16 == S_GATE2[i] ||
            state16 == S_GATE3[i] ||
            state16 == S_GATE4[i] ||
            state16 == S_FGATE1[i] ||
            state16 == S_FGATE2[i] ||
            state16 == S_FGATE3[i] ||
            state16 == S_FGATE4[i]
            )
        {
            stateId = Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP;
        }

        return stateId;
    }

    @Override
    public int getAnimationFrame(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        int state16 = dosObject.state16;
        int i = getGameIndex();

        int animationFrame = 0;
        if (
            state16 == S_ORC1[i] ||
            state16 == S_TROLL1[i] ||
            state16 == S_DEMON1[i] ||
            state16 == S_GREL1[i] ||
            state16 == S_BAT1[i] ||
            state16 == S_MAGE1[i] ||
            state16 == S_BOUNCE1[i] ||
            state16 == S_TROLLATTACK1[i] ||
            state16 == S_ORCATTACK1[i] ||
            state16 == S_ORCATTACK2[i] ||
            state16 == S_DEMONATTACK1[i] ||
            state16 == S_BATPAST[i] ||
            state16 == S_MAGEATTACK1[i] ||
            state16 == S_GRELATTACK1[i] ||
            state16 == S_TROLLOUCH[i] ||
            state16 == S_BOUNCE1[i] ||
            state16 == S_ORCOUCH[i] ||
            state16 == S_DEMONOUCH[i] ||
            state16 == S_MAGEOUCH[i] ||
            state16 == S_GRELOUCH[i] ||
            state16 == S_PLAYER[i] ||
            state16 == S_ORCDIE1[i] ||
            state16 == S_TROLLDIE1[i] ||
            state16 == S_DEMONDIE1[i] ||
            state16 == S_MAGEDIE1[i] ||
            state16 == S_GRELDIE1[i] ||
            state16 == S_BATDIE1[i] ||
            state16 == S_MAGEDIE2[i] ||
            state16 == S_ORCDIE3[i] ||
            state16 == S_TROLLDIE3[i] ||
            state16 == S_DEMONDIE3[i] ||
            state16 == S_GRELDIE6[i] ||
            state16 == S_SHOTEXPLODE[i] ||
            state16 == S_WALLDIE1[i] ||
            state16 == S_WALLDIE2[i] ||
            state16 == S_PSHOT1[i] ||
            state16 == S_BIGPSHOT1[i] ||
            state16 == S_MSHOT1[i] ||
            state16 == S_BOLTBONUS[i] ||
            state16 == S_NUKEBONUS[i] ||
            state16 == S_POTIONBONUS[i] ||
            state16 == S_RKEYBONUS[i] ||
            state16 == S_YKEYBONUS[i] ||
            state16 == S_GKEYBONUS[i] ||
            state16 == S_BKEYBONUS[i] ||
            state16 == S_SCROLLBONUS[i] ||
            state16 == S_CHESTBONUS[i] ||
            state16 == S_GOALBONUS[i] ||
            state16 == S_GATE1[i] ||
            state16 == S_FGATE1[i]
            )
        {
            animationFrame = 0;
        }
        else if (
            state16 == S_ORC2[i] ||
            state16 == S_TROLL2[i] ||
            state16 == S_DEMON2[i] ||
            state16 == S_GREL2[i] ||
            state16 == S_BAT2[i] ||
            state16 == S_MAGE2[i] ||
            state16 == S_BOUNCE2[i] ||
            state16 == S_TROLLATTACK2[i] ||
            state16 == S_TROLLATTACK3[i] ||
            state16 == S_DEMONATTACK2[i] ||
            state16 == S_MAGEATTACK2[i] ||
            state16 == S_MAGEATTACK3[i] ||
            state16 == S_GRELATTACK2[i] ||
            state16 == S_GRELATTACK3[i] ||
            state16 == S_ORCDIE2[i] ||
            state16 == S_TROLLDIE2[i] ||
            state16 == S_DEMONDIE2[i] ||
            state16 == S_GRELDIE2[i] ||
            state16 == S_BATDIE2[i] ||
            state16 == S_WALLDIE3[i] ||
            state16 == S_WALLDIE4[i] ||
            state16 == S_PSHOT2[i] ||
            state16 == S_BIGPSHOT2[i] ||
            state16 == S_MSHOT2[i] ||
            state16 == S_BOLTBONUS2[i] ||
            state16 == S_NUKEBONUS2[i] ||
            state16 == S_GATE2[i] ||
            state16 == S_FGATE2[i]
            )
        {
            animationFrame = 1;
        }
        else if (
            state16 == S_ORC3[i] ||
            state16 == S_ORCPAUSE[i] ||
            state16 == S_TROLL3[i] ||
            state16 == S_DEMON3[i] ||
            state16 == S_BAT3[i] ||
            state16 == S_TROLLPAUSE[i] ||
            state16 == S_ORCATTACK3[i] ||
            state16 == S_DEMONATTACK3[i] ||
            state16 == S_MAGEPAUSE[i] ||
            state16 == S_GRELPAUSE[i] ||
            state16 == S_GRELDIE3[i] ||
            state16 == S_WALLDIE5[i] ||
            state16 == S_WALLDIE6[i] ||
            state16 == S_GATE3[i] ||
            state16 == S_FGATE3[i]
            )
        {
            animationFrame = 2;
        }
        else if (
            state16 == S_ORC4[i] ||
            state16 == S_TROLL4[i] ||
            state16 == S_DEMON4[i] ||
            state16 == S_BAT4[i] ||
            state16 == S_DEMONPAUSE[i] ||
            state16 == S_GRELDIE4[i] ||
            state16 == S_GATE4[i] ||
            state16 == S_FGATE4[i]
            )
        {
                animationFrame = 3;
        }
        else if (
            state16 == S_GRELDIE5[i]
            )
        {
            animationFrame = 4;
        }
        return animationFrame;
    }

    private int getGameIndex() {
        return (gameId == GameId.CATACOMB_3D_V100) ? 0 : 1;
    }

    @Override
    public boolean isActive(int dosObjectActive) {
        return dosObjectActive == 1;
    }

    @Override
    public void setFarPointerOffset(long playerState32) {
        // No far pointer offset used.
    }

    @Override
    public boolean shouldAlwaysDropItem() {
        return false;
    }

}
