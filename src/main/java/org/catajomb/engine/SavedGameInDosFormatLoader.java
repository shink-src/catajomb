package org.catajomb.engine;

import java.util.Map;

/**
 * Loads player and world actors from a parsed DOS saved game.
 */
public class SavedGameInDosFormatLoader {
    private final SavedGameInDosFormat savedGameInDosFormat;
    private final ISavedGameConverter savedGameConverter;
    private final Map<Integer, Decorate.DecorateActor> decorateActors;

    public SavedGameInDosFormatLoader(
            SavedGameInDosFormat savedGameInDosFormat,
            ISavedGameConverter savedGameConverter,
            Map<Integer, Decorate.DecorateActor> decorateActors) {
        this.savedGameInDosFormat = savedGameInDosFormat;
        this.savedGameConverter = savedGameConverter;
        this.decorateActors = decorateActors;
    }

    private static ActorDirection dosDirToDirection(int dir) {
        return switch (dir) {
            case 0 -> ActorDirection.NORTH;
            case 1 -> ActorDirection.EAST;
            case 2 -> ActorDirection.SOUTH;
            case 3 -> ActorDirection.WEST;
            case 4 -> ActorDirection.NORTHEAST;
            case 5 -> ActorDirection.SOUTHEAST;
            case 6 -> ActorDirection.SOUTHWEST;
            case 7 -> ActorDirection.NORTHWEST;
            default -> ActorDirection.NODIR;
        };
    }

    private static float dosToGLCoordinate(int dosCoordinate) {
        return (float) dosCoordinate / 65536.0f;
    }

    private static float dosToGLAngle(int dosAngle) {
        return (float) (((360 + 90 - dosAngle) % 360 + 360) % 360);
    }

    private static boolean isSolid(Decorate.DecorateStateId stateId) {
        return stateId == Decorate.DecorateStateId.STATE_ID_WALK
                || stateId == Decorate.DecorateStateId.STATE_ID_ATTACK
                || stateId == Decorate.DecorateStateId.STATE_ID_PAIN
                || stateId == Decorate.DecorateStateId.STATE_ID_RISE
                || stateId == Decorate.DecorateStateId.STATE_ID_SINK
                || stateId == Decorate.DecorateStateId.STATE_ID_DECORATION;
    }

    private static boolean canDropItem(Decorate.DecorateActor decorateActor) {
        for (Decorate.DecorateState state : decorateActor.states.values()) {
            for (Decorate.DecorateAnimationFrame frame : state.animation()) {
                if (frame.action() == Decorate.ActorAction.ACTION_DROP_ITEM) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean spawnsAsStatue(Decorate.DecorateActor decorateActor) {
        Decorate.DecorateState hiddenState = decorateActor.states.get(Decorate.DecorateStateId.STATE_ID_HIDDEN);
        return hiddenState != null && !hiddenState.animation().isEmpty()
                && hiddenState.animation().get(0).pictureIndex() != 0;
    }

    private static boolean spawnsAsBunny(Decorate.DecorateActor decorateActor) {
        return decorateActor.initialState == Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE;
    }

    private static boolean isPortal(Decorate.DecorateActor decorateActor) {
        Decorate.DecorateState pickupState = decorateActor.states.get(Decorate.DecorateStateId.STATE_ID_PICKUP);
        return pickupState != null && !pickupState.animation().isEmpty()
                && pickupState.animation().get(0).action() == Decorate.ActorAction.ACTION_WARP_TO_OTHER_LEVEL;
    }

    private static boolean isTimeLord(Decorate.DecorateActor decorateActor) {
        return decorateActor.initialHealth == 16;
    }

    public Actor loadPlayerActor() {
        SavedGameInDosFormat.ObjectInDosFormat playerObject = savedGameInDosFormat.getObject(0);
        float playerX = dosToGLCoordinate(playerObject.x);
        float playerY = dosToGLCoordinate(playerObject.y);
        Actor playerActor = new Actor(playerX, playerY, 0L, decorateActors.get(11));
        playerActor.setAngle(dosToGLAngle(playerObject.angle));
        playerActor.setHealth(savedGameInDosFormat.getBody());
        playerActor.setTile(playerObject.tilex, playerObject.tiley);
        return playerActor;
    }

    public void loadActors(
            Actor[] blockingActors,
            Actor[] nonBlockingActors,
            int levelWidth,
            int levelHeight) {
        int nonBlockingIndex = 0;
        for (int i = 1; i < savedGameInDosFormat.getNumberOfObjects(); i++) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = savedGameInDosFormat.getObject(i);
            if (dosObject.active <= 3 && dosObject.obclass != 0 && dosObject.obclass < 40) {
                int actorId = savedGameConverter.getActorId(dosObject);
                Decorate.DecorateActor decorateActor = decorateActors.get(actorId);
                if (decorateActor != null) {
                    float x = dosToGLCoordinate(dosObject.x);
                    float y = dosToGLCoordinate(dosObject.y);
                    Actor actor = new Actor(x, y, 0L, decorateActor);
                    actor.setTile(dosObject.tilex, dosObject.tiley);
                    actor.setAngle(dosToGLAngle(dosObject.angle));
                    actor.setActive(savedGameConverter.isActive(dosObject.active));
                    actor.setHealth(dosObject.hitpoints);
                    actor.setTemp1(dosObject.temp1);
                    actor.setTemp2(dosObject.temp2);
                    actor.setDirection(dosDirToDirection(dosObject.dir));
                    actor.setState(savedGameConverter.getDecorateStateId(dosObject), 0L);
                    actor.setAnimationFrame(savedGameConverter.getAnimationFrame(dosObject));
                    actor.setTimeToNextAction(0L);
                    actor.setSolid(isSolid(actor.getState()));
                    actor.setActionPerformed(true);

                    if (canDropItem(decorateActor)) {
                        if (savedGameConverter.shouldAlwaysDropItem() || actor.getTemp1() != 0) {
                            actor.setTemp1(35);
                        }
                    }

                    if (spawnsAsStatue(decorateActor) && actor.getState() == Decorate.DecorateStateId.STATE_ID_HIDDEN) {
                        actor.setHealth(decorateActor.initialHealth);
                        if (actor.getTemp1() > 0 && actor.getTemp2() == 0) {
                            actor.setTemp2(actor.getTemp1());
                        }
                    }

                    if (isPortal(decorateActor) && actor.getState() == Decorate.DecorateStateId.STATE_ID_HIDDEN) {
                        if (actor.getTemp1() > 0 && actor.getTemp2() == 0) {
                            actor.setTemp2(actor.getTemp1());
                        }
                    }

                    if (isTimeLord(decorateActor) && actor.getTemp1() == 0) {
                        actor.setState(Decorate.DecorateStateId.STATE_ID_HIDDEN, 0L);
                        actor.setHealth(decorateActor.initialHealth);
                    }

                    if (spawnsAsBunny(decorateActor)
                            && (actor.getState() == Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE
                            || actor.getState() == Decorate.DecorateStateId.STATE_ID_PEEK)) {
                        actor.setHealth(decorateActor.initialHealth);
                        actor.setTemp2(actor.getTemp2() * 20);
                    }

                    if (actor.getAction() == Decorate.ActorAction.ACTION_FAKE_WALL) {
                        actor.setActive(true);
                    }

                    if (decorateActor.initialState == Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY
                            || savedGameConverter.isInertObject(dosObject.obclass)) {
                        if (nonBlockingIndex < nonBlockingActors.length) {
                            nonBlockingActors[nonBlockingIndex] = actor;
                            nonBlockingIndex++;
                        }
                    } else {
                        int idx = (dosObject.tiley * levelWidth) + dosObject.tilex;
                        if (idx >= 0 && idx < blockingActors.length) {
                            blockingActors[idx] = actor;
                        }
                    }
                } else {
                    String warning = "WARNING: Unidentified actor at (" + dosObject.tilex + "," + dosObject.tiley
                            + ") with state16=" + StringUtility.intToHexadecimal(dosObject.state16)
                            + " and state32=" + StringUtility.intToHexadecimal((int) dosObject.state32);
                    Logging.getInstance().addLogMessage(warning);
                }
            }
        }
    }

    public long getPlayerState32() {
        return savedGameInDosFormat.getObject(0).state32;
    }
}
