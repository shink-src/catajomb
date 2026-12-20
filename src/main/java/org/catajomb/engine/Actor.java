package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

/**
 * Represents a dynamic entity in a level (monster, pickup, decoration, projectile, or player).
 */
public class Actor {
    private float x;
    private float y;
    private int tileX;
    private int tileY;
    private long timestamp;
    private boolean solid;
    private int health;
    private int temp1;
    private int temp2;
    private ActorDirection direction;
    private boolean active;
    private Decorate.DecorateStateId stateId;
    private int animationFrame;
    private boolean actionPerformed;
    private long timeToNextAction;
    private float angle;
    private final Decorate.DecorateActor decorateActor;

    public Actor(float x, float y, long timestamp, Decorate.DecorateActor decorateActor) {
        this.x = x;
        this.y = y;
        this.tileX = (int) x;
        this.tileY = (int) y;
        this.timestamp = timestamp;
        this.direction = ActorDirection.NODIR;
        this.active = false;
        this.stateId = Decorate.DecorateStateId.STATE_ID_HIDDEN;
        this.animationFrame = 0;
        this.timeToNextAction = 0L;
        this.decorateActor = decorateActor;
        this.health = decorateActor.initialHealth;
        this.angle = 0.0f;
        this.temp1 = 0;
        this.temp2 = 0;
        this.actionPerformed = false;

        setState(decorateActor.initialState, this.timestamp);
        this.solid = (this.stateId != Decorate.DecorateStateId.STATE_ID_HIDDEN
                && this.stateId != Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP
                && this.stateId != Decorate.DecorateStateId.STATE_ID_ARCH
                && this.stateId != Decorate.DecorateStateId.STATE_ID_PEEK
                && this.stateId != Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE);
    }

    public Actor(InputStream in, Map<Integer, Decorate.DecorateActor> decorateActors) throws IOException {
        this.decorateActor = getDecorateActorFromFile(in, decorateActors);
        this.x = LittleEndianStream.readFloat(in);
        this.y = LittleEndianStream.readFloat(in);
        this.tileX = LittleEndianStream.readUInt8(in);
        this.tileY = LittleEndianStream.readUInt8(in);
        this.timestamp = LittleEndianStream.readUInt32(in);
        this.solid = LittleEndianStream.readBoolean(in);
        this.health = LittleEndianStream.readInt16(in);
        this.temp1 = LittleEndianStream.readInt16(in);
        this.temp2 = LittleEndianStream.readInt16(in);
        this.direction = ActorDirection.fromOrdinal(LittleEndianStream.readUInt8(in));
        this.active = LittleEndianStream.readBoolean(in);
        int stateOrd = LittleEndianStream.readUInt8(in);
        Decorate.DecorateStateId[] stateIds = Decorate.DecorateStateId.values();
        this.stateId = (stateOrd >= 0 && stateOrd < stateIds.length)
                ? stateIds[stateOrd]
                : Decorate.DecorateStateId.STATE_ID_HIDDEN;
        this.animationFrame = LittleEndianStream.readUInt16(in);
        this.actionPerformed = LittleEndianStream.readBoolean(in);
        this.timeToNextAction = LittleEndianStream.readUInt32(in);
        this.angle = LittleEndianStream.readFloat(in);
    }

    private static Decorate.DecorateActor getDecorateActorFromFile(
            InputStream in,
            Map<Integer, Decorate.DecorateActor> decorateActors) throws IOException {
        int actorId = LittleEndianStream.readUInt16(in);
        Decorate.DecorateActor actor = decorateActors.get(actorId);
        return (actor != null) ? actor : decorateActors.values().iterator().next();
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public int getTileX() {
        return tileX;
    }

    public int getTileY() {
        return tileY;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTile(int x, int y) {
        this.tileX = x & 0xFF;
        this.tileY = y & 0xFF;
    }

    public float getDistanceToTarget() {
        float distanceX = Math.abs(x - (float) tileX - 0.5f);
        float distanceY = Math.abs(y - (float) tileY - 0.5f);
        return Math.max(distanceX, distanceY);
    }

    public boolean targetReached() {
        return getDistanceToTarget() < 0.1f;
    }

    public int getPictureIndex() {
        Decorate.DecorateState state = decorateActor.states.get(stateId);
        if (state == null || state.animation().isEmpty()) {
            return 0;
        }
        return state.animation().get(animationFrame).pictureIndex();
    }

    public void think(long currentTimestamp) {
        int deltaTicks = (int) GameMath.millisecondsToTicks(currentTimestamp - timestamp);
        Decorate.DecorateState currentState = decorateActor.states.get(stateId);
        if (currentState == null) {
            return;
        }
        Decorate.DecorateAnimationFrame currentFrame = currentState.animation().get(animationFrame);
        if (deltaTicks > currentFrame.durationInTics()) {
            timestamp = currentTimestamp;
            actionPerformed = false;

            if (currentFrame.action() != Decorate.ActorAction.ACTION_BURNING_TREE) {
                animationFrame++;
                if (currentState.animation().size() <= animationFrame) {
                    stateId = currentState.nextState();
                    animationFrame = 0;
                }
            }
        }
    }

    public boolean isSolid() {
        return solid;
    }

    public Decorate.ActorAction getAction() {
        Decorate.DecorateState currentState = decorateActor.states.get(stateId);
        if (currentState == null) {
            return Decorate.ActorAction.ACTION_NONE;
        }
        return currentState.animation().get(animationFrame).action();
    }

    public boolean wouldCollideWithActor(float otherX, float otherY, float otherSize) {
        return solid
                && Math.abs(otherX - this.x) < (otherSize + decorateActor.size)
                && Math.abs(otherY - this.y) < (otherSize + decorateActor.size);
    }

    public ActorDirection getDirection() {
        return direction;
    }

    public void setDirection(ActorDirection direction) {
        this.direction = direction;
    }

    public void damage(int points) {
        if (decorateActor.states.containsKey(Decorate.DecorateStateId.STATE_ID_DYING)) {
            health -= points;
            if (health < 0) {
                health = 0;
            }
        }
    }

    public void damageInEasyMode(int points) {
        if (decorateActor.states.containsKey(Decorate.DecorateStateId.STATE_ID_DYING)) {
            int healthReductionFactorInEasyMode = 4;
            int healthInEasyMode = health / healthReductionFactorInEasyMode;
            health = (healthInEasyMode - points) * healthReductionFactorInEasyMode;
            if (health < 0) {
                health = 0;
            }
        }
    }

    public boolean isDead() {
        return health <= 0;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getTemp1() {
        return temp1;
    }

    public int getTemp2() {
        return temp2;
    }

    public void setHealth(int health) {
        this.health = (short) health;
    }

    public int getHealth() {
        return health;
    }

    public Decorate.DecorateActor getDecorateActor() {
        return decorateActor;
    }

    public void setState(Decorate.DecorateStateId state, long timestamp) {
        if (decorateActor.states.containsKey(state)) {
            this.stateId = state;
            this.timestamp = timestamp;
            this.animationFrame = 0;
            this.actionPerformed = false;
        }
    }

    public Decorate.DecorateStateId getState() {
        return stateId;
    }

    public void setSolid(boolean solid) {
        this.solid = solid;
    }

    public boolean isActionPerformed() {
        return actionPerformed;
    }

    public void setActionPerformed(boolean performed) {
        this.actionPerformed = performed;
    }

    public void setTimeToNextAction(long timeToRise) {
        this.timeToNextAction = timeToRise;
    }

    public long getTimeToNextAction() {
        return timeToNextAction;
    }

    public void setTemp1(int temp1) {
        this.temp1 = (short) temp1;
    }

    public void setTemp2(int temp2) {
        this.temp2 = (short) temp2;
    }

    public float getAngle() {
        return angle;
    }

    public void setAngle(float angle) {
        this.angle = angle;
        if (this.angle > 360.0f) {
            this.angle -= 360.0f;
        } else if (this.angle < 0.0f) {
            this.angle += 360.0f;
        }
    }

    public int getAnimationFrame() {
        return animationFrame;
    }

    public void setAnimationFrame(int frame) {
        Decorate.DecorateState decorateState = decorateActor.states.get(stateId);
        if (decorateState != null && frame >= 0 && frame < decorateState.animation().size()) {
            this.animationFrame = frame;
        }
    }

    public void storeToFile(OutputStream out) throws IOException {
        LittleEndianStream.writeUInt16(out, decorateActor.id);
        LittleEndianStream.writeFloat(out, x);
        LittleEndianStream.writeFloat(out, y);
        LittleEndianStream.writeUInt8(out, tileX);
        LittleEndianStream.writeUInt8(out, tileY);
        LittleEndianStream.writeUInt32(out, timestamp);
        LittleEndianStream.writeBoolean(out, solid);
        LittleEndianStream.writeUInt16(out, health);
        LittleEndianStream.writeUInt16(out, temp1);
        LittleEndianStream.writeUInt16(out, temp2);
        LittleEndianStream.writeUInt8(out, direction.ordinal());
        LittleEndianStream.writeBoolean(out, active);
        LittleEndianStream.writeUInt8(out, stateId.ordinal());
        LittleEndianStream.writeUInt16(out, animationFrame);
        LittleEndianStream.writeBoolean(out, actionPerformed);
        LittleEndianStream.writeUInt32(out, timeToNextAction);
        LittleEndianStream.writeFloat(out, angle);
    }

    public boolean isMonsterAndAlive() {
        boolean isMonster = decorateActor.states.containsKey(Decorate.DecorateStateId.STATE_ID_ATTACK)
                && decorateActor.states.containsKey(Decorate.DecorateStateId.STATE_ID_DYING)
                && health > 0;
        if (!isMonster) {
            Decorate.DecorateState riseState = decorateActor.states.get(Decorate.DecorateStateId.STATE_ID_RISE);
            if (riseState != null && !riseState.animation().isEmpty()
                    && riseState.animation().get(0).action() == Decorate.ActorAction.ACTION_SPAWN_SKELETON) {
                isMonster = true;
            }
        }
        return isMonster;
    }

    public boolean isItem() {
        Decorate.DecorateState pickupState = decorateActor.states.get(Decorate.DecorateStateId.STATE_ID_PICKUP);
        if (pickupState != null && !pickupState.animation().isEmpty()) {
            Decorate.ActorAction lastAction = pickupState.animation().get(pickupState.animation().size() - 1).action();
            return lastAction == Decorate.ActorAction.ACTION_REMOVE;
        }
        Decorate.DecorateState dyingState = decorateActor.states.get(Decorate.DecorateStateId.STATE_ID_DYING);
        if (dyingState != null && !dyingState.animation().isEmpty()
                && stateId != Decorate.DecorateStateId.STATE_ID_DEAD) {
            Decorate.ActorAction lastAction = dyingState.animation().get(dyingState.animation().size() - 1).action();
            return (lastAction == Decorate.ActorAction.ACTION_DROP_ITEM) && (temp1 != 0);
        }
        return false;
    }
}
