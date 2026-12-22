package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Holds level tile planes, actors, visibility / fog-of-war maps, AI pathing, and 3D / automap setup.
 */
public class Level {
    public record LevelInfo(
            String name,
            int ceilingColor,
            int floorColor,
            boolean showLightning,
            boolean showDusk) {
        public LevelInfo(String name, int ceilingColor, int floorColor) {
            this(name, ceilingColor, floorColor, false, false);
        }
    }

    public enum WallType {
        WT_OPEN,
        WT_SOLID,
        WT_VICTORY,
        WT_DOOR,
        WT_DOOR_RED_KEY_REQUIRED,
        WT_DOOR_YELLOW_KEY_REQUIRED,
        WT_DOOR_GREEN_KEY_REQUIRED,
        WT_DOOR_BLUE_KEY_REQUIRED,
        WT_INVISIBLE_WALL,
        WT_DESTRUCTABLE
    }

    public static final class WallInfo {
        public final List<Integer> textureLight;
        public final List<Integer> textureDark;
        public final WallType wallType;

        public WallInfo(List<Integer> textureLight, List<Integer> textureDark, WallType wallType) {
            this.textureLight = textureLight;
            this.textureDark = textureDark;
            this.wallType = wallType;
        }
    }

    public enum ChaseTarget {
        CHASE_PLAYER,
        CHASE_TOP_LEFT_CORNER,
        CHASE_TOP_RIGHT_CORNER,
        CHASE_BOTTOM_LEFT_CORNER,
        CHASE_BOTTOM_RIGHT_CORNER
    }

    public enum AutoMapType {
        MAP_VIEW,
        TILE_MAP_VIEW,
        ACTOR_AT_VIEW,
        VIS_VIEW
    }

    private record LevelCoordinate(float x, float y) {
    }

    private static final class LevelWall {
        int x;
        int y;
        boolean isXWall;

        LevelWall() {
        }

        LevelWall(int x, int y, boolean isXWall) {
            this.x = x;
            this.y = y;
            this.isXWall = isXWall;
        }
    }

    private record LocationNameBestPos(int horizontalSpaceInTiles, int verticalSpaceInTiles, int x, int y) {
    }

    private enum TraceState {
        LOOKING_FOR_WALL,
        NO_WALL_FOUND,
        WALL_FOUND,
        WALL_IS_FURTHER_AWAY
    }

    public static final int MAX_NON_BLOCKING_ACTORS = 100;

    private static final int[] SKY_DAY_TO_NIGHT = {
            EgaColor.EGA_BRIGHT_BLUE, EgaColor.EGA_BLUE, EgaColor.EGA_DARK_GRAY, EgaColor.EGA_BLACK
    };
    private static final int[] SKY_LIGHTNING = {
            EgaColor.EGA_BLUE, EgaColor.EGA_BRIGHT_BLUE, EgaColor.EGA_BRIGHT_WHITE,
            EgaColor.EGA_DARK_GRAY, EgaColor.EGA_BLACK
    };

    private static final ActorDirection[] OPPOSITE_DIR = {
            ActorDirection.SOUTH,
            ActorDirection.WEST,
            ActorDirection.NORTH,
            ActorDirection.EAST,
            ActorDirection.SOUTHWEST,
            ActorDirection.NORTHWEST,
            ActorDirection.NORTHEAST,
            ActorDirection.SOUTHEAST,
            ActorDirection.NODIR
    };

    private final int levelWidth;
    private final int levelHeight;
    private final int[] plane0;
    private final int[] plane2;
    private final LevelInfo levelInfo;
    private final List<WallInfo> wallsInfo;
    private long lightningStartTimestamp = 0L;
    private final int levelIndex;
    private final boolean[] visibilityMap;
    private final boolean[] fogOfWarMap;
    private Actor playerActor;
    private final Actor[] blockingActors;
    private final Actor[] nonBlockingActors;
    private final boolean[] wallXVisible;
    private final boolean[] wallYVisible;
    private final Map<Integer, LocationNameBestPos> locationNameBestPositions = new TreeMap<>();

    public Level(
            int mapIndex,
            int mapWidth,
            int mapHeight,
            int[] plane0,
            int[] plane2,
            LevelInfo mapInfo,
            List<WallInfo> wallsInfo) {
        this.levelIndex = mapIndex & 0xFF;
        this.levelWidth = mapWidth;
        this.levelHeight = mapHeight;
        this.levelInfo = mapInfo;
        this.wallsInfo = wallsInfo;

        int mapSize = levelWidth * levelHeight;
        this.plane0 = new int[mapSize];
        this.plane2 = new int[mapSize];
        System.arraycopy(plane0, 0, this.plane0, 0, mapSize);
        System.arraycopy(plane2, 0, this.plane2, 0, mapSize);

        this.visibilityMap = new boolean[mapSize];
        this.fogOfWarMap = new boolean[mapSize];
        this.blockingActors = new Actor[mapSize];
        this.nonBlockingActors = new Actor[MAX_NON_BLOCKING_ACTORS];
        this.wallXVisible = new boolean[mapSize];
        this.wallYVisible = new boolean[mapSize];

        updateLocationNamesBestPositions();
    }

    public boolean loadActorsFromFile(InputStream in, Map<Integer, Decorate.DecorateActor> decorateActors)
            throws IOException {
        playerActor = new Actor(in, decorateActors);
        int initialPlayerHealth = playerActor.getDecorateActor().initialHealth;
        if (playerActor.getHealth() > initialPlayerHealth) {
            playerActor.setHealth(initialPlayerHealth);
        }

        int numberOfBlockingActors = LittleEndianStream.readUInt16(in);
        for (int i = 0; i < numberOfBlockingActors; i++) {
            Actor blockingActor = new Actor(in, decorateActors);
            setBlockingActor(blockingActor.getTileX(), blockingActor.getTileY(), blockingActor);
        }

        int numberOfNonBlockingActors = LittleEndianStream.readUInt16(in);
        if (numberOfNonBlockingActors > MAX_NON_BLOCKING_ACTORS) {
            Logging.getInstance().fatalError("Saved game contains " + numberOfNonBlockingActors
                    + " non-blocking actors, while " + MAX_NON_BLOCKING_ACTORS + " is the maximum");
        }
        for (int i = 0; i < numberOfNonBlockingActors; i++) {
            Actor nonBlockingActor = new Actor(in, decorateActors);
            addNonBlockingActor(nonBlockingActor);
        }
        return true;
    }

    public boolean loadActorsFromDosSavedGame(
            SavedGameInDosFormat savedGameInDosFormat,
            ISavedGameConverter savedGameConverter,
            Map<Integer, Decorate.DecorateActor> decorateActors) {
        SavedGameInDosFormatLoader loader =
                new SavedGameInDosFormatLoader(savedGameInDosFormat, savedGameConverter, decorateActors);
        playerActor = loader.loadPlayerActor();
        savedGameConverter.setFarPointerOffset(loader.getPlayerState32());
        loader.loadActors(blockingActors, nonBlockingActors, levelWidth, levelHeight);
        return true;
    }

    public boolean loadFogOfWarFromFile(InputStream in) throws IOException {
        LittleEndianStream.readBooleanArray(in, fogOfWarMap, levelWidth * levelHeight);
        return true;
    }

    public void storeToFile(OutputStream out) throws IOException {
        LittleEndianStream.writeUInt8(out, levelIndex);
        LittleEndianStream.writeUInt16(out, levelWidth);
        LittleEndianStream.writeUInt16(out, levelHeight);
        LittleEndianStream.writeUInt16Array(out, plane0, levelWidth * levelHeight);
        LittleEndianStream.writeUInt16Array(out, plane2, levelWidth * levelHeight);
        LittleEndianStream.writeUInt32(out, lightningStartTimestamp);
        playerActor.storeToFile(out);

        int numberOfBlockingActors = 0;
        for (Actor blockingActor : blockingActors) {
            if (blockingActor != null) {
                numberOfBlockingActors++;
            }
        }
        LittleEndianStream.writeUInt16(out, numberOfBlockingActors);
        for (Actor blockingActor : blockingActors) {
            if (blockingActor != null) {
                blockingActor.storeToFile(out);
            }
        }

        int numberOfNonBlockingActors = 0;
        for (Actor nonBlockingActor : nonBlockingActors) {
            if (nonBlockingActor != null) {
                numberOfNonBlockingActors++;
            }
        }
        LittleEndianStream.writeUInt16(out, numberOfNonBlockingActors);
        for (Actor nonBlockingActor : nonBlockingActors) {
            if (nonBlockingActor != null) {
                nonBlockingActor.storeToFile(out);
            }
        }

        LittleEndianStream.writeBooleanArray(out, fogOfWarMap, levelWidth * levelHeight);
    }

    public int getLevelWidth() {
        return levelWidth;
    }

    public int getLevelHeight() {
        return levelHeight;
    }

    public int getWallTile(int x, int y) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("GetWallTile(" + x + "," + y
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        return plane0[(y * levelWidth) + x];
    }

    public int getFloorTile(int x, int y) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("GetFloorTile(" + x + "," + y
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        return plane2[(y * levelWidth) + x];
    }

    public void setWallTile(int x, int y, int wallTile) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("SetWallTile(" + x + "," + y + "," + wallTile
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        plane0[(y * levelWidth) + x] = wallTile & 0xFFFF;
    }

    public void setFloorTile(int x, int y, int floorTile) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("SetFloorTile(" + x + "," + y + "," + floorTile
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        plane2[(y * levelWidth) + x] = floorTile & 0xFFFF;
    }

    public boolean isSolidWall(int x, int y) {
        int wallTile = getWallTile(x, y);
        return wallTile < wallsInfo.size() && wallsInfo.get(wallTile).wallType != WallType.WT_OPEN;
    }

    public boolean isVisibleTile(int x, int y) {
        int wallTile = getWallTile(x, y);
        WallType wallType = (wallTile < wallsInfo.size()) ? wallsInfo.get(wallTile).wallType : WallType.WT_OPEN;
        return wallType == WallType.WT_OPEN || wallType == WallType.WT_INVISIBLE_WALL;
    }

    public boolean isExplosiveWall(int x, int y) {
        int wallTile = getWallTile(x, y);
        if (wallTile < wallsInfo.size() && wallsInfo.get(wallTile).wallType == WallType.WT_DESTRUCTABLE) {
            return true;
        }
        int spot = getFloorTile(x, y) >>> 8;
        return spot == 0xFC;
    }

    public boolean isDoor(int x, int y) {
        int wallTile = getWallTile(x, y);
        WallType wallType = (wallTile < wallsInfo.size()) ? wallsInfo.get(wallTile).wallType : WallType.WT_OPEN;
        return wallType == WallType.WT_DOOR
                || wallType == WallType.WT_DOOR_RED_KEY_REQUIRED
                || wallType == WallType.WT_DOOR_YELLOW_KEY_REQUIRED
                || wallType == WallType.WT_DOOR_GREEN_KEY_REQUIRED
                || wallType == WallType.WT_DOOR_BLUE_KEY_REQUIRED;
    }

    public boolean isRemovableDoor(int x, int y) {
        return (getFloorTile(x, y) >>> 8) == 0xFE;
    }

    public boolean isExitDoor(int x, int y) {
        return (getFloorTile(x, y) >>> 8) == 0xFF;
    }

    public boolean isVictoryDoor(int x, int y) {
        int wallTile = getWallTile(x, y);
        return wallTile < wallsInfo.size() && wallsInfo.get(wallTile).wallType == WallType.WT_VICTORY;
    }

    public boolean isBlockedDoor(int x, int y) {
        return (getFloorTile(x, y) >>> 8) == 0xFD;
    }

    public boolean isFakeWall(int x, int y) {
        Actor actor = getBlockingActor(x, y);
        return actor != null && actor.getAction() == Decorate.ActorAction.ACTION_FAKE_WALL;
    }

    public KeyId getRequiredKeyForDoor(int x, int y) {
        int tile = getWallTile(x, y);
        if (tile >= wallsInfo.size()) {
            return KeyId.NO_KEY;
        }
        WallType wallType = wallsInfo.get(tile).wallType;
        if (wallType == WallType.WT_DOOR_RED_KEY_REQUIRED) {
            return KeyId.RED_KEY;
        }
        if (wallType == WallType.WT_DOOR_YELLOW_KEY_REQUIRED) {
            return KeyId.YELLOW_KEY;
        }
        if (wallType == WallType.WT_DOOR_GREEN_KEY_REQUIRED) {
            return KeyId.GREEN_KEY;
        }
        if (wallType == WallType.WT_DOOR_BLUE_KEY_REQUIRED) {
            return KeyId.BLUE_KEY;
        }
        int spot = (y < levelHeight - 1) ? (getFloorTile(x, y + 1) >>> 8) : 0;
        return (spot > 0 && spot < 5) ? KeyId.values()[spot - 1] : KeyId.NO_KEY;
    }

    public LevelInfo getMapInfo() {
        return levelInfo;
    }

    public String getLevelName() {
        return levelInfo.name();
    }

    public int getSkyColor(long timeStamp) {
        if (levelInfo.showDusk() && timeStamp < 2500L * 4L) {
            return SKY_DAY_TO_NIGHT[(int) (timeStamp / 2500L)];
        } else if (levelInfo.showLightning()) {
            if (lightningStartTimestamp < timeStamp) {
                long lightningFrameDuration = GameMath.ticksToMilliseconds(2L);
                long timeSinceStart = timeStamp - lightningStartTimestamp;
                long lightningFrame = timeSinceStart / lightningFrameDuration;
                if (lightningFrame < SKY_LIGHTNING.length) {
                    return SKY_LIGHTNING[(int) lightningFrame];
                } else {
                    long timeToNextLightning = 1000L + ThreadLocalRandom.current().nextInt(9000);
                    lightningStartTimestamp += timeToNextLightning;
                }
            }
        }
        return levelInfo.ceilingColor();
    }

    public int getGroundColor() {
        return levelInfo.floorColor();
    }

    public int getLevelIndex() {
        return levelIndex;
    }

    public void updateVisibilityMap(float cameraX, float cameraY) {
        Arrays.fill(visibilityMap, false);
        Arrays.fill(wallXVisible, false);
        Arrays.fill(wallYVisible, false);

        LevelCoordinate coordinateOnOuterWall = new LevelCoordinate(0.0f, 0.0f);
        boolean done = false;
        LevelWall firstWallBackTraced = new LevelWall(0, 0, true);
        LevelWall firstWallHit = new LevelWall(0, 0, true);
        float previousDistance = -1.0f;
        boolean retryDistance = false;

        while (!done) {
            LevelWall wallHit = new LevelWall();
            rayTraceWall(coordinateOnOuterWall, wallHit, cameraX, cameraY);
            if (firstWallHit.x == 0 && firstWallHit.y == 0) {
                firstWallHit = new LevelWall(wallHit.x, wallHit.y, wallHit.isXWall);
            }
            int wallArrayIndex = (wallHit.y * levelWidth) + wallHit.x;
            done = (!(firstWallBackTraced.x == wallHit.x && firstWallBackTraced.y == wallHit.y
                    && firstWallBackTraced.isXWall == wallHit.isXWall))
                    && ((wallHit.isXWall && wallXVisible[wallArrayIndex])
                    || (!wallHit.isXWall && wallYVisible[wallArrayIndex]));
            if (!done) {
                if (wallHit.isXWall) {
                    wallXVisible[wallArrayIndex] = true;
                } else {
                    wallYVisible[wallArrayIndex] = true;
                }
                LevelCoordinate wallEdge = getRightEdgeOfWall(wallHit, cameraX, cameraY);
                LevelCoordinate intersection = getIntersectionWithOuterWall(wallEdge, cameraX, cameraY);
                float distance = getDistanceOnOuterWall(intersection);
                if (Math.abs(distance - previousDistance) < 0.0000001f) {
                    if (retryDistance) {
                        done = true;
                    } else {
                        retryDistance = true;
                    }
                } else {
                    previousDistance = distance;
                    retryDistance = false;
                }
                backTraceWalls(distance, firstWallBackTraced, cameraX, cameraY);
                float additionalDistance = retryDistance ? 0.01f : 0.001f;
                coordinateOnOuterWall = getOuterWallCoordinate(distance + additionalDistance);
            }
        }

        LevelCoordinate wallEdgeLeft = getLeftEdgeOfWall(firstWallHit, cameraX, cameraY);
        LevelCoordinate intersection2 = getIntersectionWithOuterWall(wallEdgeLeft, cameraX, cameraY);
        float distanceForBackTracing = getDistanceOnOuterWall(intersection2) - 0.001f;
        backTraceWalls(distanceForBackTracing, firstWallBackTraced, cameraX, cameraY);

        for (int x = 1; x < levelWidth - 1; x++) {
            for (int y = 1; y < levelHeight - 1; y++) {
                int tileIndex = (y * levelWidth) + x;
                if (isVisibleTile(x, y)
                        && (wallXVisible[tileIndex]
                        || wallXVisible[tileIndex + 1]
                        || wallYVisible[tileIndex]
                        || wallYVisible[tileIndex + levelWidth])) {
                    visibilityMap[tileIndex] = true;
                }
            }
        }

        for (int x = 0; x < levelWidth; x++) {
            for (int y = 0; y < levelHeight; y++) {
                int tileIndex = (y * levelWidth) + x;
                fogOfWarMap[tileIndex] |= wallXVisible[tileIndex]
                        || wallYVisible[tileIndex]
                        || (y < levelHeight - 1 && wallYVisible[tileIndex + levelWidth])
                        || (x < levelWidth - 1 && wallXVisible[tileIndex + 1]);
            }
        }
    }

    private void backTraceWalls(float distanceOnOuterWall, LevelWall firstWall, float cameraX, float cameraY) {
        firstWall.x = 0;
        firstWall.y = 0;
        firstWall.isXWall = true;

        float distanceForBackTracing = distanceOnOuterWall;
        boolean doneBackTracing = false;
        float previousDistance = distanceOnOuterWall + 1.0f;
        boolean retryDistance = false;

        while (!doneBackTracing) {
            if (Math.abs(distanceForBackTracing - previousDistance) < 0.0000001f) {
                if (retryDistance) {
                    doneBackTracing = true;
                } else {
                    retryDistance = true;
                }
            } else {
                previousDistance = distanceForBackTracing;
                retryDistance = false;
            }
            float additionalDistance = retryDistance ? 0.01f : 0.001f;
            LevelCoordinate leftCoordinate = getOuterWallCoordinate(distanceForBackTracing - additionalDistance);
            LevelWall wallHit = new LevelWall();
            rayTraceWall(leftCoordinate, wallHit, cameraX, cameraY);
            int wallHitIndex = (wallHit.y * levelWidth) + wallHit.x;
            if (firstWall.x == 0 && firstWall.y == 0) {
                firstWall.x = wallHit.x;
                firstWall.y = wallHit.y;
                firstWall.isXWall = wallHit.isXWall;
            }
            doneBackTracing = (wallHit.isXWall && wallXVisible[wallHitIndex])
                    || (!wallHit.isXWall && wallYVisible[wallHitIndex]);
            if (!doneBackTracing) {
                if (wallHit.isXWall) {
                    wallXVisible[wallHitIndex] = true;
                } else {
                    wallYVisible[wallHitIndex] = true;
                }
                LevelCoordinate wallEdgeLeft = getLeftEdgeOfWall(wallHit, cameraX, cameraY);
                LevelCoordinate intersection = getIntersectionWithOuterWall(wallEdgeLeft, cameraX, cameraY);
                distanceForBackTracing = getDistanceOnOuterWall(intersection);
            }
        }
    }

    private LevelCoordinate getOuterWallCoordinate(float distance) {
        float remainingDistance = distance;
        if (remainingDistance < 0.0f) {
            return new LevelCoordinate(0.0f, -remainingDistance);
        }
        if (remainingDistance < (float) levelWidth) {
            return new LevelCoordinate(distance, 0.0f);
        }
        remainingDistance -= (float) levelWidth;
        if (remainingDistance < (float) levelHeight) {
            return new LevelCoordinate((float) levelWidth, remainingDistance);
        }
        remainingDistance -= (float) levelHeight;
        if (remainingDistance < (float) levelWidth) {
            return new LevelCoordinate((float) levelWidth - remainingDistance, (float) levelHeight);
        }
        remainingDistance -= (float) levelWidth;
        if (remainingDistance < (float) levelHeight) {
            return new LevelCoordinate(0.0f, (float) levelHeight - remainingDistance);
        }
        remainingDistance -= (float) levelHeight;
        return new LevelCoordinate(remainingDistance, 0.0f);
    }

    private float getDistanceOnOuterWall(LevelCoordinate coordinate) {
        if (Math.abs(coordinate.y()) < 0.000000001f) {
            return coordinate.x();
        }
        if (Math.abs(coordinate.x() - (float) levelWidth) < 0.000000001f) {
            return (float) levelWidth + coordinate.y();
        }
        if (Math.abs(coordinate.y() - (float) levelHeight) < 0.00000001f) {
            return (float) (2 * levelWidth) + (float) levelHeight - coordinate.x();
        }
        if (Math.abs(coordinate.x()) < 0.000000001f) {
            return (float) (2 * levelWidth) + (float) (2 * levelHeight) - coordinate.y();
        }
        return 0.0f;
    }

    private LevelCoordinate getRightEdgeOfWall(LevelWall wall, float cameraX, float cameraY) {
        float lx = (!wall.isXWall && cameraY > wall.y) ? (float) wall.x + 1.0f : (float) wall.x;
        float ly = (wall.isXWall && cameraX <= wall.x) ? (float) wall.y + 1.0f : (float) wall.y;
        return new LevelCoordinate(lx, ly);
    }

    private LevelCoordinate getLeftEdgeOfWall(LevelWall wall, float cameraX, float cameraY) {
        float lx = (!wall.isXWall && cameraY < wall.y) ? (float) wall.x + 1.0f : (float) wall.x;
        float ly = (wall.isXWall && cameraX >= wall.x) ? (float) wall.y + 1.0f : (float) wall.y;
        return new LevelCoordinate(lx, ly);
    }

    private LevelCoordinate getIntersectionWithOuterWall(LevelCoordinate coordinateInView, float cameraX, float cameraY) {
        boolean hitFound = false;
        LevelCoordinate intersection = new LevelCoordinate(0.0f, 0.0f);
        if (Math.abs(cameraX - coordinateInView.x()) < 0.000001) {
            intersection = (cameraY > coordinateInView.y())
                    ? new LevelCoordinate(cameraX, 0.0f)
                    : new LevelCoordinate(cameraX, (float) levelHeight);
        } else if (Math.abs(cameraY - coordinateInView.y()) < 0.000001) {
            intersection = (cameraX > coordinateInView.x())
                    ? new LevelCoordinate(0.0f, cameraY)
                    : new LevelCoordinate((float) levelWidth, cameraY);
        } else {
            if (coordinateInView.x() < cameraX) {
                float normalY = (coordinateInView.y() - cameraY) / (cameraX - coordinateInView.x());
                float hitWally = (cameraX * normalY) + cameraY;
                if (hitWally >= 0.0f && hitWally <= (float) levelHeight) {
                    intersection = new LevelCoordinate(0.0f, hitWally);
                    hitFound = true;
                }
            } else {
                float normalY = (coordinateInView.y() - cameraY) / (coordinateInView.x() - cameraX);
                float hitWally = (((float) levelWidth - cameraX) * normalY) + cameraY;
                if (hitWally >= 0.0f && hitWally <= (float) levelHeight) {
                    intersection = new LevelCoordinate((float) levelWidth, hitWally);
                    hitFound = true;
                }
            }

            if (!hitFound) {
                if (coordinateInView.y() < cameraY) {
                    float normalX = (coordinateInView.x() - cameraX) / (cameraY - coordinateInView.y());
                    float hitWallx = (cameraY * normalX) + cameraX;
                    if (hitWallx >= 0.0f && hitWallx <= (float) levelWidth) {
                        intersection = new LevelCoordinate(hitWallx, 0.0f);
                    }
                } else {
                    float normalX = (coordinateInView.x() - cameraX) / (coordinateInView.y() - cameraY);
                    float hitWallx = (((float) levelHeight - cameraY) * normalX) + cameraX;
                    if (hitWallx >= 0.0f && hitWallx <= (float) levelWidth) {
                        intersection = new LevelCoordinate(hitWallx, (float) levelHeight);
                    }
                }
            }
        }
        return intersection;
    }

    private void rayTraceWall(LevelCoordinate coordinateInView, LevelWall wallHit, float cameraX, float cameraY) {
        float x = coordinateInView.x();
        float y = coordinateInView.y();

        TraceState traceStateX = (Math.abs(cameraX - x) < 0.000001
                || ((x > cameraX) && x <= (float) (int) (cameraX + 1.0f))
                || ((x < cameraX) && x >= (float) (int) cameraX))
                ? TraceState.NO_WALL_FOUND : TraceState.LOOKING_FOR_WALL;

        TraceState traceStateY = (Math.abs(cameraY - y) < 0.000001
                || ((y > cameraY) && y <= (float) (int) (cameraY + 1.0f))
                || ((y < cameraY) && y >= (float) (int) cameraY))
                ? TraceState.NO_WALL_FOUND : TraceState.LOOKING_FOR_WALL;

        int hitWallXx = 0;
        float hitWallXy = 0.0f;
        int hitWallYy = 0;
        float hitWallYx = 0.0f;
        int tileX = (x >= cameraX) ? (int) (cameraX + 1.0f) : (int) cameraX;
        int tileY = (y >= cameraY) ? (int) (cameraY + 1.0f) : (int) cameraY;

        float squareDistanceX = 0.0f;
        float squareDistanceY = 0.0f;

        float normalX = (Math.abs(cameraY - y) < 0.000001) ? 100000.0f : (x - cameraX) / (y - cameraY);
        float normalY = (Math.abs(cameraX - x) < 0.000001) ? 100000.0f : (y - cameraY) / (x - cameraX);

        while (traceStateX == TraceState.LOOKING_FOR_WALL || traceStateY == TraceState.LOOKING_FOR_WALL) {
            if (traceStateX == TraceState.LOOKING_FOR_WALL
                    && ((traceStateY == TraceState.LOOKING_FOR_WALL && squareDistanceX <= squareDistanceY)
                    || traceStateY != TraceState.LOOKING_FOR_WALL)) {
                boolean traceEast = (x > cameraX && (float) tileX < x);
                boolean traceWest = (x <= cameraX && (float) tileX > x);
                if (traceWest || traceEast) {
                    hitWallXx = tileX;
                    hitWallXy = (((float) tileX - cameraX) * normalY) + cameraY;
                    float deltaXx = Math.abs(cameraX - (float) hitWallXx);
                    float deltaXy = Math.abs(cameraY - hitWallXy);
                    squareDistanceX = (deltaXx * deltaXx) + (deltaXy * deltaXy);

                    int nextTileX = traceEast ? hitWallXx : hitWallXx - 1;
                    if (squareDistanceX > squareDistanceY && traceStateY == TraceState.WALL_FOUND) {
                        traceStateX = TraceState.WALL_IS_FURTHER_AWAY;
                    } else if (!isVisibleTile(nextTileX, (int) hitWallXy)) {
                        traceStateX = TraceState.WALL_FOUND;
                    } else if (squareDistanceX > squareDistanceY && traceStateY == TraceState.LOOKING_FOR_WALL
                            && hitWallYy > 0) {
                        wallYVisible[(hitWallYy * levelWidth) + (int) hitWallYx] = true;
                    } else if (squareDistanceX <= squareDistanceY || traceStateY == TraceState.NO_WALL_FOUND) {
                        wallXVisible[((int) hitWallXy * levelWidth) + hitWallXx] = true;
                    }
                    tileX += traceEast ? 1 : -1;
                } else {
                    traceStateX = TraceState.NO_WALL_FOUND;
                }
            } else {
                boolean traceNorth = (y > cameraY && (float) tileY < y);
                boolean traceSouth = (y <= cameraY && (float) tileY > y);
                if (traceNorth || traceSouth) {
                    hitWallYx = (((float) tileY - cameraY) * normalX) + cameraX;
                    hitWallYy = tileY;
                    float deltaYx = Math.abs(cameraX - hitWallYx);
                    float deltaYy = Math.abs(cameraY - (float) hitWallYy);
                    squareDistanceY = (deltaYx * deltaYx) + (deltaYy * deltaYy);

                    int nextTileY = traceNorth ? hitWallYy : hitWallYy - 1;
                    if (squareDistanceY >= squareDistanceX && traceStateX == TraceState.WALL_FOUND) {
                        traceStateY = TraceState.WALL_IS_FURTHER_AWAY;
                    } else if (!isVisibleTile((int) hitWallYx, nextTileY)) {
                        traceStateY = TraceState.WALL_FOUND;
                    } else if (squareDistanceY > squareDistanceX && traceStateX == TraceState.LOOKING_FOR_WALL
                            && hitWallXx > 0) {
                        wallXVisible[((int) hitWallXy * levelWidth) + hitWallXx] = true;
                    } else if (squareDistanceY <= squareDistanceX || traceStateX == TraceState.NO_WALL_FOUND) {
                        wallYVisible[(hitWallYy * levelWidth) + (int) hitWallYx] = true;
                    }
                    tileY += traceNorth ? 1 : -1;
                } else {
                    traceStateY = TraceState.NO_WALL_FOUND;
                }
            }
        }

        wallHit.isXWall = (traceStateX == TraceState.WALL_FOUND && squareDistanceX <= squareDistanceY)
                || traceStateY != TraceState.WALL_FOUND;
        wallHit.x = wallHit.isXWall ? hitWallXx : (int) hitWallYx;
        wallHit.y = wallHit.isXWall ? (int) hitWallXy : hitWallYy;
    }

    public boolean isTileVisibleForPlayer(int x, int y) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            return false;
        }
        return visibilityMap[y * levelWidth + x];
    }

    public boolean isTileClearFromFogOfWar(int x, int y) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            return false;
        }
        return fogOfWarMap[y * levelWidth + x];
    }

    boolean isActorVisibleForPlayer(Actor actor) {
        float actorSize = actor.getDecorateActor().size;
        int xl = Math.max(0, (int) Math.floor(actor.getX() - actorSize));
        int xh = Math.min(levelWidth - 1, (int) Math.floor(actor.getX() + actorSize));
        int yl = Math.max(0, (int) Math.floor(actor.getY() - actorSize));
        int yh = Math.min(levelHeight - 1, (int) Math.floor(actor.getY() + actorSize));

        boolean visible = false;
        for (int y = yl; y <= yh; y++) {
            for (int x = xl; x <= xh; x++) {
                visible |= visibilityMap[y * levelWidth + x];
            }
        }
        return visible;
    }

    public Actor getPlayerActor() {
        return playerActor;
    }

    public void setPlayerActor(Actor actor) {
        this.playerActor = actor;
    }

    public Actor[] getBlockingActors() {
        return blockingActors;
    }

    public Actor[] getNonBlockingActors() {
        return nonBlockingActors;
    }

    public int getMaxNonBlockingActors() {
        return MAX_NON_BLOCKING_ACTORS;
    }

    public void setBlockingActor(int x, int y, Actor actor) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("SetBlockingActor(" + x + "," + y
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        blockingActors[(y * levelWidth) + x] = actor;
    }

    public Actor getBlockingActor(int x, int y) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("GetBlockingActor(" + x + "," + y
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        return blockingActors[(y * levelWidth) + x];
    }

    public Actor getNonBlockingActor(int index) {
        return nonBlockingActors[index];
    }

    public void addNonBlockingActor(Actor projectile) {
        int maxNonBonusItems = MAX_NON_BLOCKING_ACTORS - 5;
        int maxProjectiles = maxNonBonusItems - 10;
        boolean isBonusItem = projectile.getDecorateActor().initialState == Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP;
        boolean isProjectile = projectile.getDecorateActor().initialState == Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY;
        int maxActorIndex = isBonusItem ? MAX_NON_BLOCKING_ACTORS : (isProjectile ? maxProjectiles : maxNonBonusItems);

        int i = 0;
        while (i < maxActorIndex && nonBlockingActors[i] != null) {
            i++;
        }
        if (i < maxActorIndex) {
            nonBlockingActors[i] = projectile;
        }
    }

    public boolean walk(Actor actor) {
        int tileX = actor.getTileX();
        int tileY = actor.getTileY();
        int nextX = tileX;
        int nextY = tileY;
        switch (actor.getDirection()) {
            case NORTH -> nextY = tileY - 1;
            case NORTHEAST -> {
                nextX = tileX + 1;
                nextY = tileY - 1;
            }
            case EAST -> nextX = tileX + 1;
            case SOUTHEAST -> {
                nextX = tileX + 1;
                nextY = tileY + 1;
            }
            case SOUTH -> nextY = tileY + 1;
            case SOUTHWEST -> {
                nextX = tileX - 1;
                nextY = tileY + 1;
            }
            case WEST -> nextX = tileX - 1;
            case NORTHWEST -> {
                nextX = tileX - 1;
                nextY = tileY - 1;
            }
            case NODIR -> {
                return false;
            }
        }
        if (getBlockingActor(nextX, nextY) != null || isSolidWall(nextX, nextY)) {
            return false;
        }
        actor.setTile(nextX, nextY);
        return true;
    }

    public void chaseThink(Actor actor, boolean diagonal, ChaseTarget target) {
        ActorDirection olddir = actor.getDirection();
        ActorDirection turnaround = OPPOSITE_DIR[olddir.ordinal()];

        float targetX;
        float targetY;
        switch (target) {
            case CHASE_TOP_LEFT_CORNER -> {
                targetX = 0.0f;
                targetY = 0.0f;
            }
            case CHASE_TOP_RIGHT_CORNER -> {
                targetX = 0.0f;
                targetY = (float) levelWidth;
            }
            case CHASE_BOTTOM_LEFT_CORNER -> {
                targetX = (float) levelHeight;
                targetY = 0.0f;
            }
            case CHASE_BOTTOM_RIGHT_CORNER -> {
                targetX = (float) levelHeight;
                targetY = (float) levelWidth;
            }
            default -> {
                targetX = playerActor.getX();
                targetY = playerActor.getY();
            }
        }

        int deltax = (int) targetX - actor.getTileX();
        int deltay = (int) targetY - actor.getTileY();

        ActorDirection d1 = ActorDirection.NODIR;
        ActorDirection d2 = ActorDirection.NODIR;
        if (deltax > 0) {
            d1 = ActorDirection.EAST;
        }
        if (deltax < 0) {
            d1 = ActorDirection.WEST;
        }
        if (deltay > 0) {
            d2 = ActorDirection.SOUTH;
        }
        if (deltay < 0) {
            d2 = ActorDirection.NORTH;
        }
        if (Math.abs(deltay) > Math.abs(deltax)) {
            ActorDirection tmp = d1;
            d1 = d2;
            d2 = tmp;
        }
        if (d1 == turnaround) {
            d1 = ActorDirection.NODIR;
        }
        if (d2 == turnaround) {
            d2 = ActorDirection.NODIR;
        }

        if (diagonal) {
            if (d1 != ActorDirection.NODIR) {
                actor.setDirection(d1);
                if (walk(actor)) {
                    return;
                }
            }
            if (d2 != ActorDirection.NODIR) {
                actor.setDirection(d2);
                if (walk(actor)) {
                    return;
                }
            }
        } else {
            if (d2 != ActorDirection.NODIR) {
                actor.setDirection(d2);
                if (walk(actor)) {
                    return;
                }
            }
            if (d1 != ActorDirection.NODIR) {
                actor.setDirection(d1);
                if (walk(actor)) {
                    return;
                }
            }
        }

        actor.setDirection(olddir);
        if (walk(actor)) {
            return;
        }

        if (ThreadLocalRandom.current().nextInt(2) == 0) {
            for (int i = ActorDirection.NORTH.ordinal(); i <= ActorDirection.WEST.ordinal(); i++) {
                ActorDirection tdir = ActorDirection.fromOrdinal(i);
                if (tdir != turnaround) {
                    actor.setDirection(tdir);
                    if (walk(actor)) {
                        return;
                    }
                }
            }
        } else {
            for (int i = ActorDirection.WEST.ordinal(); i >= ActorDirection.NORTH.ordinal(); i--) {
                ActorDirection tdir = ActorDirection.fromOrdinal(i);
                if (tdir != turnaround) {
                    actor.setDirection(tdir);
                    if (walk(actor)) {
                        return;
                    }
                }
            }
        }

        actor.setDirection(turnaround);
        walk(actor);
    }

    public void moveActor(Actor actor, float distance) {
        switch (actor.getDirection()) {
            case NORTH -> actor.setY(actor.getY() - distance);
            case NORTHEAST -> {
                actor.setX(actor.getX() + distance);
                actor.setY(actor.getY() - distance);
            }
            case EAST -> actor.setX(actor.getX() + distance);
            case SOUTHEAST -> {
                actor.setX(actor.getX() + distance);
                actor.setY(actor.getY() + distance);
            }
            case SOUTH -> actor.setY(actor.getY() + distance);
            case SOUTHWEST -> {
                actor.setX(actor.getX() - distance);
                actor.setY(actor.getY() + distance);
            }
            case WEST -> actor.setX(actor.getX() - distance);
            case NORTHWEST -> {
                actor.setX(actor.getX() - distance);
                actor.setY(actor.getY() - distance);
            }
            case NODIR -> {
            }
        }
    }

    public void runAwayThink(Actor actor) {
        ActorDirection oldDir = actor.getDirection();
        float targetX = playerActor.getX();
        float targetY = playerActor.getY();

        int deltax = (int) targetX - actor.getTileX();
        int deltay = (int) targetY - actor.getTileY();

        ActorDirection d1 = ActorDirection.NODIR;
        ActorDirection d2 = ActorDirection.NODIR;
        if (deltax > 0) {
            d1 = ActorDirection.WEST;
        }
        if (deltax < 0) {
            d1 = ActorDirection.EAST;
        }
        if (deltay > 0) {
            d2 = ActorDirection.NORTH;
        }
        if (deltay < 0) {
            d2 = ActorDirection.SOUTH;
        }
        if (Math.abs(deltay) > Math.abs(deltax)) {
            ActorDirection tmp = d1;
            d1 = d2;
            d2 = tmp;
        }

        actor.setDirection(d1);
        if (walk(actor)) {
            return;
        }
        actor.setDirection(d2);
        if (walk(actor)) {
            return;
        }
        actor.setDirection(oldDir);
        if (walk(actor)) {
            return;
        }

        if (ThreadLocalRandom.current().nextInt(2) == 0) {
            for (int i = ActorDirection.NORTH.ordinal(); i <= ActorDirection.WEST.ordinal(); i++) {
                actor.setDirection(ActorDirection.fromOrdinal(i));
                if (walk(actor)) {
                    return;
                }
            }
        } else {
            for (int i = ActorDirection.WEST.ordinal(); i >= ActorDirection.NORTH.ordinal(); i--) {
                actor.setDirection(ActorDirection.fromOrdinal(i));
                if (walk(actor)) {
                    return;
                }
            }
        }
    }

    public int angleNearPlayer(Actor actor) {
        int angle = -1;
        float dx = playerActor.getX() - actor.getX();
        float dy = playerActor.getY() - actor.getY();
        if (Math.abs(dx) < 0.5) {
            angle = (dy < 0) ? 0 : 180;
        } else if (Math.abs(dy) < 0.5) {
            angle = (dx < 0) ? 270 : 90;
        } else if (Math.abs(Math.abs(dx) - Math.abs(dy)) < 1.0) {
            if (dx > 0) {
                angle = (dy > 0) ? 135 : 45;
            } else {
                angle = (dy > 0) ? 225 : 315;
            }
        }
        return angle;
    }

    public void explodeWall(int x, int y, long timestamp, Decorate.DecorateActor explodingWallActor) {
        if (x < 0 || x >= levelWidth || y < 0 || y >= levelHeight) {
            Logging.getInstance().fatalError("ExplodeWall(" + x + "," + y
                    + ") is outside of bounds (" + levelWidth + "," + levelHeight + ")");
        }
        int idx = (y * levelWidth) + x;
        if (blockingActors[idx] == null) {
            blockingActors[idx] = new Actor(x, y, timestamp, explodingWallActor);
            blockingActors[idx].setActive(true);
        }
    }

    public void spawnExplosion(float x, float y, int delay, long timestamp, Decorate.DecorateActor decorateActor) {
        Actor actor = new Actor(x, y, timestamp, decorateActor);
        actor.setTemp2(delay);
        addNonBlockingActor(actor);
    }

    public void spawnBigExplosion(
            float x, float y, int delay, int range, long timestamp, Decorate.DecorateActor decorateActor) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        spawnExplosion(x - (rng.nextInt(range) / 65536.0f), y + (rng.nextInt(range) / 65536.0f),
                rng.nextInt(delay), timestamp, decorateActor);
        spawnExplosion(x + (rng.nextInt(range) / 65536.0f), y - (rng.nextInt(range) / 65536.0f),
                rng.nextInt(delay), timestamp, decorateActor);
        spawnExplosion(x - (rng.nextInt(range) / 65536.0f), y - (rng.nextInt(range) / 65536.0f),
                rng.nextInt(delay), timestamp, decorateActor);
        spawnExplosion(x + (rng.nextInt(range) / 65536.0f), y + (rng.nextInt(range) / 65536.0f),
                rng.nextInt(delay), timestamp, decorateActor);
    }

    public boolean isWaterLevel() {
        return getGroundColor() == EgaColor.EGA_BLUE;
    }

    public boolean isOutdoorLevel() {
        if (levelInfo == null) {
            return false;
        }
        if (levelInfo.showLightning() || levelInfo.showDusk()) {
            return true;
        }
        int ceil = levelInfo.ceilingColor();
        int floor = levelInfo.floorColor();
        return ceil == EgaColor.EGA_BLUE
                || ceil == EgaColor.EGA_BRIGHT_BLUE
                || ceil == EgaColor.EGA_BRIGHT_CYAN
                || floor == EgaColor.EGA_GREEN
                || floor == EgaColor.EGA_BRIGHT_GREEN;
    }

    private RenderableSprites.SpriteOrientation resolveArchOrientation(Actor actor, int x, int y) {
        int storedOrientation = actor.getTemp1();
        if (storedOrientation == 0) {
            boolean horizontal =
                    (isSolidWall(x - 1, y) && !isExplosiveWall(x - 1, y) && !isDoor(x - 1, y))
                            || (isSolidWall(x + 1, y) && !isExplosiveWall(x + 1, y) && !isDoor(x + 1, y))
                            || (getBlockingActor(x - 1, y) != null
                            && getBlockingActor(x - 1, y).getState() == Decorate.DecorateStateId.STATE_ID_ARCH)
                            || (getBlockingActor(x + 1, y) != null
                            && getBlockingActor(x + 1, y).getState() == Decorate.DecorateStateId.STATE_ID_ARCH);
            storedOrientation = horizontal
                    ? RenderableSprites.SpriteOrientation.ALONG_X_AXIS.ordinal()
                    : RenderableSprites.SpriteOrientation.ALONG_Y_AXIS.ordinal();
            actor.setTemp1(storedOrientation);
        }
        return RenderableSprites.SpriteOrientation.values()[storedOrientation];
    }

    public void setup3DScene(
            EgaGraph egaGraph,
            Renderable3DScene renderable3DScene,
            long timeStamp,
            long ticks) {
        Renderable3DTiles renderable3DTiles = renderable3DScene.get3DTilesMutable();
        for (int y = 1; y < levelHeight - 1; y++) {
            for (int x = 1; x < levelWidth - 1; x++) {
                if (isTileVisibleForPlayer(x, y)) {
                    renderable3DTiles.addTile(new Renderable3DTiles.TileCoordinate(x, y));
                }
            }
        }
        renderable3DTiles.setOnlyFloor(false);
        renderable3DTiles.setFloorColor(getGroundColor());
        renderable3DTiles.setCeilingColor(getSkyColor(timeStamp));
        renderable3DScene.setWaterLevel(isWaterLevel());
        renderable3DScene.setOutdoorLevel(isOutdoorLevel());
        renderable3DScene.setTimeSeconds((timeStamp % 3_600_000L) * 0.001f);

        float x1 = renderable3DScene.getCameraX();
        float y1 = renderable3DScene.getCameraY();
        float x2 = x1 - (float) Math.sin(GameMath.degreesToRadians(playerActor.getAngle() + 270.0f));
        float y2 = y1 + (float) Math.cos(GameMath.degreesToRadians(playerActor.getAngle() + 270.0f));

        for (int y = 1; y < levelHeight; y++) {
            for (int x = 1; x < levelWidth; x++) {
                if (wallYVisible[(y * levelWidth) + x]) {
                    if (isPointVisible(x, y, x1, y1, x2, y2) || isPointVisible(x + 1, y, x1, y1, x2, y2)) {
                        int northWall = getDarkWallPictureIndex(getWallTile(x, y - 1), ticks);
                        if (northWall != 1) {
                            Picture northPic = egaGraph.getPicture(northWall);
                            if (northPic != null) {
                                renderable3DScene.addNorthWall(x, y, northPic.getTextureId());
                            }
                        }
                        int southWall = getDarkWallPictureIndex(getWallTile(x, y), ticks);
                        if (southWall != 1) {
                            Picture southPic = egaGraph.getPicture(southWall);
                            if (southPic != null) {
                                renderable3DScene.addSouthWall(x, y, southPic.getTextureId());
                            }
                        }
                    }
                }

                if (wallXVisible[(y * levelWidth) + x]) {
                    if (isPointVisible(x, y, x1, y1, x2, y2) || isPointVisible(x, y + 1, x1, y1, x2, y2)) {
                        int eastWall = getLightWallPictureIndex(getWallTile(x, y), ticks);
                        if (eastWall != 1) {
                            Picture eastPic = egaGraph.getPicture(eastWall);
                            if (eastPic != null) {
                                renderable3DScene.addEastWall(x, y, eastPic.getTextureId());
                            }
                        }
                        int westWall = getLightWallPictureIndex(getWallTile(x - 1, y), ticks);
                        if (westWall != 1) {
                            Picture westPic = egaGraph.getPicture(westWall);
                            if (westPic != null) {
                                renderable3DScene.addWestWall(x, y, westPic.getTextureId());
                            }
                        }
                    }
                }
            }
        }

        boolean emitDynamicLights = renderable3DScene.getDynamicLighting();
        RenderableSprites renderableSprites = renderable3DScene.getSpritesMutable();
        renderableSprites.reset(renderable3DScene.getCameraX(), renderable3DScene.getCameraY(), playerActor.getAngle());
        for (int y = 1; y < levelHeight - 1; y++) {
            for (int x = 1; x < levelWidth - 1; x++) {
                Actor actor = getBlockingActor(x, y);
                if (actor != null) {
                    if (emitDynamicLights) {
                        emitExplodingWallLights(actor, x, y, timeStamp, renderable3DScene);
                    }
                    Picture actorPicture = (egaGraph != null)
                            ? egaGraph.getPicture(actor.getPictureIndex()) : null;
                    if (actorPicture != null) {
                        RenderableSprites.SpriteOrientation orientation =
                                (actor.getState() == Decorate.DecorateStateId.STATE_ID_ARCH)
                                        ? resolveArchOrientation(actor, x, y)
                                        : RenderableSprites.SpriteOrientation.ROTATED_TOWARDS_PLAYER;
                        float actorSize = actor.getDecorateActor().size;
                        float actorX = actor.getX();
                        float actorY = actor.getY();
                        if (isActorVisibleForPlayer(actor)
                                && (isPointVisible(actorX - actorSize, actorY - actorSize, x1, y1, x2, y2)
                                || isPointVisible(actorX - actorSize, actorY + actorSize, x1, y1, x2, y2)
                                || isPointVisible(actorX + actorSize, actorY - actorSize, x1, y1, x2, y2)
                                || isPointVisible(actorX + actorSize, actorY + actorSize, x1, y1, x2, y2))) {
                            renderableSprites.addSprite(actorPicture, actorX, actorY, orientation);
                        }
                    }
                }
            }
        }

        int playerProjectileId = (playerActor != null) ? playerActor.getDecorateActor().projectileId : 0;
        int playerBigProjectileId = (playerProjectileId != 0) ? (playerProjectileId + 1) : 0;
        for (int i = 0; i < MAX_NON_BLOCKING_ACTORS; i++) {
            Actor projectile = getNonBlockingActor(i);
            if (projectile != null) {
                Picture actorPicture = (egaGraph != null)
                        ? egaGraph.getPicture(projectile.getPictureIndex()) : null;
                if (actorPicture != null && isActorVisibleForPlayer(projectile)) {
                    renderableSprites.addSprite(actorPicture, projectile.getX(), projectile.getY(),
                            RenderableSprites.SpriteOrientation.ROTATED_TOWARDS_PLAYER);
                }
                int actorId = projectile.getDecorateActor().id;
                boolean isStandardShot = playerProjectileId != 0 && actorId == playerProjectileId;
                boolean isBigShot = playerBigProjectileId != 0 && actorId == playerBigProjectileId;
                if (emitDynamicLights && (isStandardShot || isBigShot)) {
                    Decorate.DecorateStateId projState = projectile.getState();
                    if (projState == Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY) {
                        float flicker = 0.92f + 0.08f * (float) Math.sin(timeStamp * 0.03 + i * 1.7);
                        if (isBigShot) {
                            renderable3DScene.addDynamicLight(new DynamicLight(
                                    projectile.getX(),
                                    projectile.getY(),
                                    DynamicLight.PLAYER_Z,
                                    1.0f, 0.60f, 0.22f,
                                    6.5f,
                                    1.05f * flicker));
                        } else {
                            renderable3DScene.addDynamicLight(new DynamicLight(
                                    projectile.getX(),
                                    projectile.getY(),
                                    DynamicLight.PLAYER_Z,
                                    1.0f, 0.72f, 0.35f,
                                    5.5f,
                                    1.15f * flicker));
                        }
                    } else if (projState == Decorate.DecorateStateId.STATE_ID_DYING
                            && projectile.getPictureIndex() != 0) {
                        int frame = projectile.getAnimationFrame();
                        if (isBigShot) {
                            if (frame == 0) {
                                renderable3DScene.addDynamicLight(new DynamicLight(
                                        projectile.getX(), projectile.getY(), DynamicLight.PLAYER_Z,
                                        1.0f, 0.90f, 0.62f, 8.5f, 2.2f));
                            } else if (frame == 1) {
                                renderable3DScene.addDynamicLight(new DynamicLight(
                                        projectile.getX(), projectile.getY(), DynamicLight.PLAYER_Z,
                                        1.0f, 0.62f, 0.22f, 7.0f, 1.4f));
                            } else {
                                renderable3DScene.addDynamicLight(new DynamicLight(
                                        projectile.getX(), projectile.getY(), DynamicLight.PLAYER_Z,
                                        0.98f, 0.40f, 0.12f, 5.5f, 0.70f));
                            }
                        } else {
                            if (frame == 0) {
                                renderable3DScene.addDynamicLight(new DynamicLight(
                                        projectile.getX(), projectile.getY(), DynamicLight.PLAYER_Z,
                                        1.0f, 0.92f, 0.68f, 8.0f, 2.1f));
                            } else if (frame == 1) {
                                renderable3DScene.addDynamicLight(new DynamicLight(
                                        projectile.getX(), projectile.getY(), DynamicLight.PLAYER_Z,
                                        1.0f, 0.65f, 0.24f, 6.8f, 1.35f));
                            } else {
                                renderable3DScene.addDynamicLight(new DynamicLight(
                                        projectile.getX(), projectile.getY(), DynamicLight.PLAYER_Z,
                                        0.98f, 0.42f, 0.12f, 5.0f, 0.65f));
                            }
                        }
                        float frameFrac = Math.min(1.0f, Math.max(0.0f,
                                (timeStamp - projectile.getTimestamp()) / 100.0f));
                        float progress = Math.min(0.99f, (frame + frameFrac) / 3.0f);
                        boolean los = hasLineOfSight(
                                renderable3DScene.getCameraX(),
                                renderable3DScene.getCameraY(),
                                projectile.getX(),
                                projectile.getY());
                        renderable3DScene.addExplosionEffect(new ExplosionEffect(
                                projectile.getX(),
                                projectile.getY(),
                                DynamicLight.PLAYER_Z,
                                progress,
                                isBigShot ? 1.25f : 1.0f,
                                i * 31 + frame * 7,
                                los));
                    }
                }
            }
        }
    }

    public boolean hasLineOfSight(float x0, float y0, float x1, float y1) {
        float dx = x1 - x0;
        float dy = y1 - y0;
        float dist = (float) Math.sqrt(dx * dx + dy * dy);
        float maxDist = dist - 0.25f;
        if (maxDist <= 0.15f) {
            return true;
        }
        float stepX = (dx / dist) * 0.15f;
        float stepY = (dy / dist) * 0.15f;
        float px = x0 + stepX;
        float py = y0 + stepY;
        float traveled = 0.15f;
        while (traveled < maxDist) {
            if (isSolidWall((int) px, (int) py)) {
                return false;
            }
            px += stepX;
            py += stepY;
            traveled += 0.15f;
        }
        return true;
    }

    private void emitExplodingWallLights(
            Actor actor, int x, int y, long timeStamp, Renderable3DScene renderable3DScene) {
        Decorate.ActorAction action = actor.getAction();
        float flicker = 0.93f + 0.07f * (float) Math.sin(timeStamp * 0.04 + x * 1.3 + y * 2.1);
        float r;
        float g;
        float b;
        float radius;
        float intensity;
        boolean centerOnly = false;
        switch (action) {
            case ACTION_EXPLODE_WALL_1 -> {
                r = 1.0f; g = 0.82f; b = 0.40f; radius = 7.5f; intensity = 1.55f * flicker;
            }
            case ACTION_EXPLODE_WALL_2 -> {
                r = 1.0f; g = 0.62f; b = 0.22f; radius = 7.0f; intensity = 1.25f * flicker;
            }
            case ACTION_EXPLODE_WALL_3 -> {
                r = 0.95f; g = 0.44f; b = 0.14f; radius = 5.8f; intensity = 0.85f * flicker;
            }
            case ACTION_EXPLODE_WALL_4 -> {
                r = 0.90f; g = 0.35f; b = 0.10f; radius = 4.5f; intensity = 0.45f;
                centerOnly = true;
            }
            default -> {
                return;
            }
        }

        float cx = x + 0.5f;
        float cy = y + 0.5f;
        if (centerOnly) {
            renderable3DScene.addDynamicLight(new DynamicLight(
                    cx, cy, DynamicLight.PLAYER_Z, r, g, b, radius, intensity));
            return;
        }

        boolean emittedAny = false;
        int[][] dirs = { { 0, -1 }, { 0, 1 }, { -1, 0 }, { 1, 0 } };
        for (int[] dir : dirs) {
            int dx = dir[0];
            int dy = dir[1];
            if (!isSolidWall(x + dx, y + dy)) {
                renderable3DScene.addDynamicLight(new DynamicLight(
                        cx + dx * 0.65f, cy + dy * 0.65f, DynamicLight.PLAYER_Z,
                        r, g, b, radius, intensity));
                emittedAny = true;
            }
        }
        if (!emittedAny) {
            renderable3DScene.addDynamicLight(new DynamicLight(
                    cx, cy, DynamicLight.PLAYER_Z, r, g, b, radius, intensity));
        }
    }

    public void drawAutoMap(
            IRenderer renderer,
            EgaGraph egaGraph,
            int additionalMargin,
            int originX,
            int originY,
            AutoMapType autoMapType,
            boolean cheat) {
        int tileWidth = 16;
        int additionalTilesInMargin = (additionalMargin == 0) ? 0 : (additionalMargin / tileWidth) + 1;
        int firstTileX = -additionalTilesInMargin + originX;
        int lastTileX = (320 / 16) + additionalTilesInMargin + originX;
        int firstTileY = originY;
        int lastTileY = originY + 9;
        RenderableTiles tiles = new RenderableTiles(egaGraph.getTilesSize16());
        RenderableTiles numbers = new RenderableTiles(egaGraph.getTilesSize8());

        for (int y = firstTileY; y < lastTileY; y++) {
            for (int x = firstTileX; x < lastTileX; x++) {
                int sx = (x - originX) * tileWidth;
                int sy = (y - originY) * tileWidth;
                if (x >= 0 && x < levelWidth && y >= 0 && y < levelHeight && (cheat || isTileClearFromFogOfWar(x, y))) {
                    switch (autoMapType) {
                        case MAP_VIEW -> {
                            int wallTile = getWallTile(x, y);
                            int wallIndex = (wallTile < egaGraph.getNumberOfTilesSize16(false)) ? wallTile : 0;
                            tiles.add(sx, sy, wallIndex);
                        }
                        case TILE_MAP_VIEW -> {
                            int wallTile = getWallTile(x, y);
                            int wallIndex = (wallTile < wallsInfo.size()) ? wallTile : 0;
                            tiles.add(sx, sy, wallIndex);
                        }
                        case ACTOR_AT_VIEW -> {
                            int wallIndex = getWallTile(x, y);
                            if (wallIndex < wallsInfo.size()) {
                                tiles.add(sx, sy, wallIndex);
                            } else {
                                Actor blockingActor = getBlockingActor(x, y);
                                if (blockingActor != null) {
                                    int tileIndex = blockingActor.getDecorateActor().spawnOnAllDifficulties;
                                    numbers.add(sx, sy, RenderableTiles.TILE_ID_FIRST_NUMBER + ((tileIndex & 0xF000) >>> 12));
                                    numbers.add(sx + 8, sy, RenderableTiles.TILE_ID_FIRST_NUMBER + ((tileIndex & 0x0F00) >>> 8));
                                    numbers.add(sx, sy + 8, RenderableTiles.TILE_ID_FIRST_NUMBER + ((tileIndex & 0x00F0) >>> 4));
                                    numbers.add(sx + 8, sy + 8, RenderableTiles.TILE_ID_FIRST_NUMBER + (tileIndex & 0x000F));
                                } else {
                                    tiles.add(sx, sy, 0);
                                }
                            }
                        }
                        case VIS_VIEW -> tiles.add(sx, sy, visibilityMap[(y * levelWidth) + x] ? 1 : 0);
                    }
                } else {
                    tiles.add(sx, sy, 0);
                }
            }
        }

        renderer.renderTiles(tiles);
        renderer.renderTiles(numbers);
    }

    public void setupAutoMapIso(
            RenderableAutoMapIso renderableAutoMapIso,
            EgaGraph egaGraph,
            float aspectRatio,
            float originX,
            float originY,
            boolean cheat) {
        renderableAutoMapIso.prepareFrame(aspectRatio, originX, originY);
        renderableAutoMapIso.setPlayerPosition(playerActor.getX(), playerActor.getY(), playerActor.getAngle());

        Renderable3DTiles renderable3DTiles = renderableAutoMapIso.getFloorTilesMutable();
        for (int y = 1; y < levelHeight - 1; y++) {
            for (int x = 1; x < levelWidth - 1; x++) {
                if (isVisibleTile(x, y) && (cheat || isTileClearFromFogOfWar(x, y))) {
                    renderable3DTiles.addTile(new Renderable3DTiles.TileCoordinate(x, y));
                    int northWall = getDarkWallPictureIndex(getWallTile(x, y - 1), 0L);
                    if (northWall != 1) {
                        Picture northPicture = egaGraph.getPicture(northWall);
                        if (northPicture != null) {
                            renderableAutoMapIso.addNorthWall(x, y, northPicture.getTextureId());
                        }
                    }
                    int westWall = getLightWallPictureIndex(getWallTile(x - 1, y), 0L);
                    if (westWall != 1) {
                        Picture westPicture = egaGraph.getPicture(westWall);
                        if (westPicture != null) {
                            renderableAutoMapIso.addWestWall(x, y, westPicture.getTextureId());
                        }
                    }
                }
            }
        }

        renderable3DTiles.setOnlyFloor(true);
        renderable3DTiles.setFloorColor(getGroundColor());

        int wallCapMainColor = getWallCapMainColor();
        for (int y = 0; y < levelHeight; y++) {
            for (int x = 0; x < levelWidth; x++) {
                boolean clear = isTileClearFromFogOfWar(x, y);
                if (!isVisibleTile(x, y) && (cheat || clear)) {
                    renderableAutoMapIso.addWallCap(x, y, wallCapMainColor, getWallCapCenterColor(x, y, cheat));
                } else if (!clear && !cheat) {
                    renderableAutoMapIso.addWallCap(x, y, EgaColor.EGA_BLACK, EgaColor.EGA_BLACK);
                }
            }
        }

        for (int y = 0; y < levelHeight; y++) {
            renderableAutoMapIso.addWallCap(levelWidth, y, EgaColor.EGA_BLACK, EgaColor.EGA_BLACK);
        }
        for (int x = 0; x < levelWidth; x++) {
            renderableAutoMapIso.addWallCap(x, levelHeight, EgaColor.EGA_BLACK, EgaColor.EGA_BLACK);
        }

        RenderableSprites renderableSprites = renderableAutoMapIso.getSpritesMutable();
        for (int y = 1; y < levelHeight - 1; y++) {
            for (int x = 1; x < levelWidth - 1; x++) {
                Actor actor = getBlockingActor(x, y);
                if (actor != null && (actor.isActive() || cheat)) {
                    Picture actorPicture = egaGraph.getPicture(actor.getPictureIndex());
                    if (actorPicture != null) {
                        RenderableSprites.SpriteOrientation orientation =
                                (actor.getState() == Decorate.DecorateStateId.STATE_ID_ARCH)
                                        ? resolveArchOrientation(actor, x, y)
                                        : RenderableSprites.SpriteOrientation.ISOMETRIC;
                        renderableSprites.addSprite(actorPicture, actor.getX(), actor.getY(), orientation);
                    }
                }
            }
        }

        for (int i = 0; i < MAX_NON_BLOCKING_ACTORS; i++) {
            Actor projectile = getNonBlockingActor(i);
            if (projectile != null) {
                Picture actorPicture = egaGraph.getPicture(projectile.getPictureIndex());
                if (actorPicture != null) {
                    renderableSprites.addSprite(actorPicture, projectile.getX(), projectile.getY(),
                            RenderableSprites.SpriteOrientation.ISOMETRIC);
                }
            }
        }

        if (levelIndex < egaGraph.getNumberOfWorldLocationNames()) {
            addLocationNamesThreeLines(
                    renderableAutoMapIso.getTextMutable(), egaGraph, 32, 2, cheat, false);
        }
        renderableAutoMapIso.finalizeFrame();
    }

    public void setupAutoMapTopDown(
            RenderableAutoMapTopDown renderableAutoMapTopDown,
            EgaGraph egaGraph,
            float aspectRatio,
            int tileSize,
            int additionalMargin,
            float originX,
            float originY,
            boolean cheat) {
        int wallsScaleFactor = tileSize / 16;
        int additionalMarginScaled = 2 * additionalMargin * wallsScaleFactor;

        renderableAutoMapTopDown.prepareFrame(aspectRatio, tileSize, originX, originY);
        renderableAutoMapTopDown.setPlayerPosition(playerActor.getX(), playerActor.getY(), playerActor.getAngle());

        Renderable3DTiles floorTiles = renderableAutoMapTopDown.getFloorTilesMutable();
        Renderable3DTiles borderTiles = renderableAutoMapTopDown.getBorderTilesMutable();
        RenderableTiles tilesSize16 = renderableAutoMapTopDown.getTilesSize16Mutable();
        RenderableTiles tilesSize16Masked = renderableAutoMapTopDown.getTilesSize16MaskedMutable();

        int additionalTilesInMargin = (additionalMarginScaled == 0) ? 0 : (additionalMarginScaled / tileSize) + 1;
        int firstTileX = (int) originX;
        int lastTileX = (int) (Math.ceil(renderableAutoMapTopDown.getOriginal3DViewArea().width / 16.0)
                + 1 + additionalTilesInMargin + Math.ceil(originX));
        int firstTileY = (int) originY;
        int lastTileY = (int) Math.ceil(originY + renderableAutoMapTopDown.getOriginal3DViewArea().bottom / 16.0) + 1;

        int wallCapMainColor = getWallCapMainColor();
        int numberOfTilesSize16 = egaGraph.getNumberOfTilesSize16(false);

        for (int y = firstTileY; y < lastTileY; y++) {
            for (int x = firstTileX; x < lastTileX; x++) {
                int sx = (int) ((x - originX) * tileSize);
                int sy = (int) ((y - originY) * tileSize);
                if (x >= 0 && x < levelWidth && y >= 0 && y < levelHeight && (cheat || isTileClearFromFogOfWar(x, y))) {
                    int wallIndex = getWallTile(x, y);
                    int darkWall = getDarkWallPictureIndex(wallIndex, 0L);
                    Picture darkPicture = (darkWall != 1) ? egaGraph.getPicture(darkWall) : null;
                    if (darkPicture != null) {
                        if (tileSize == 64) {
                            renderableAutoMapTopDown.addPicture(darkPicture,
                                    new RenderableAutoMapTopDown.PictureCoordinate(sx, sy));
                        } else {
                            int tileIndex = (wallIndex < numberOfTilesSize16) ? hideDestructibleTiles(wallIndex) : 0;
                            tilesSize16.add(sx, sy, tileIndex);
                        }
                        int centerColor = getWallCapCenterColor(x, y, cheat);
                        if (centerColor != wallCapMainColor) {
                            int border = tileSize / 4;
                            renderableAutoMapTopDown.addWallCap(centerColor,
                                    new RenderableAutoMapTopDown.PictureCoordinate(sx + border, sy + border));
                        }
                    } else {
                        floorTiles.addTile(new Renderable3DTiles.TileCoordinate(sx, sy));
                    }
                } else {
                    borderTiles.addTile(new Renderable3DTiles.TileCoordinate(sx, sy));
                }
            }
        }

        int floorColor = getGroundColor();
        floorTiles.setFloorColor(floorColor);
        borderTiles.setFloorColor((floorColor == EgaColor.EGA_BLACK) ? EgaColor.EGA_DARK_GRAY : EgaColor.EGA_BLACK);

        float actorMinX = (float) (firstTileX - 1);
        float actorMaxX = (float) (lastTileX + 1);
        float actorMinY = (float) (firstTileY - 1);
        float actorMaxY = (float) (lastTileY + 1);
        int numberOfTilesSize16Masked = egaGraph.getNumberOfTilesSize16(true);

        for (int y = 1; y < levelHeight - 1; y++) {
            for (int x = 1; x < levelWidth - 1; x++) {
                Actor actor = getBlockingActor(x, y);
                if (actor != null && (actor.isActive() || cheat)) {
                    if (actor.getX() > actorMinX && actor.getX() < actorMaxX
                            && actor.getY() > actorMinY && actor.getY() < actorMaxY) {
                        if (tileSize == 64) {
                            Picture actorPic = egaGraph.getPicture(actor.getPictureIndex());
                            if (actorPic != null) {
                                int marginX = (tileSize - actorPic.getImageWidth()) / 2;
                                int sx = (int) ((x - originX) * tileSize) + marginX;
                                int sy = (int) ((y - originY) * tileSize);
                                renderableAutoMapTopDown.addPicture(actorPic,
                                        new RenderableAutoMapTopDown.PictureCoordinate(sx, sy));
                            }
                        } else {
                            int tileId = getTileIdFromActor(actor);
                            if (tileId > 0 && tileId < numberOfTilesSize16Masked) {
                                int sx = (int) ((x - originX) * tileSize);
                                int sy = (int) ((y - originY) * tileSize);
                                tilesSize16Masked.add(sx, sy, tileId);
                            }
                        }
                    }
                }
            }
        }

        int halfTileWidth = tileSize / 2;
        for (int i = 0; i < MAX_NON_BLOCKING_ACTORS; i++) {
            Actor projectile = getNonBlockingActor(i);
            if (projectile != null
                    && projectile.getX() > actorMinX && projectile.getX() < actorMaxX
                    && projectile.getY() > actorMinY && projectile.getY() < actorMaxY) {
                if (tileSize == 64) {
                    Picture actorPic = egaGraph.getPicture(projectile.getPictureIndex());
                    if (actorPic != null) {
                        int marginX = (tileSize - actorPic.getImageWidth()) / 2;
                        int sx = (int) ((projectile.getX() - originX) * tileSize + marginX) - halfTileWidth;
                        int sy = (int) ((projectile.getY() - originY) * tileSize) - halfTileWidth;
                        renderableAutoMapTopDown.addPicture(actorPic,
                                new RenderableAutoMapTopDown.PictureCoordinate(sx, sy));
                    }
                } else {
                    int tileId = getTileIdFromActor(projectile);
                    if (tileId > 0 && tileId < numberOfTilesSize16Masked) {
                        int sx = (int) ((projectile.getX() - originX) * tileSize) - halfTileWidth;
                        int sy = (int) ((projectile.getY() - originY) * tileSize) - halfTileWidth;
                        tilesSize16Masked.add(sx, sy, tileId);
                    }
                }
            }
        }

        if (tileSize == 16) {
            float playerAngle = playerActor.getAngle();
            int tileId = (playerAngle > 315 || playerAngle < 45) ? 0
                    : (playerAngle < 135) ? 1 : (playerAngle < 225) ? 2 : 3;
            int tileX = (int) ((playerActor.getX() - originX) * tileSize) - halfTileWidth;
            int tileY = (int) ((playerActor.getY() - originY) * tileSize) - halfTileWidth;
            tilesSize16Masked.add(tileX, tileY, tileId);
        }

        if (levelIndex < egaGraph.getNumberOfWorldLocationNames()) {
            RenderableText locationNames = renderableAutoMapTopDown.getTextMutable();
            if (tileSize == 64) {
                addLocationNamesThreeLines(
                        locationNames, egaGraph, 32, 0, cheat, true, originX, originY);
            } else {
                addLocationNamesTwoLines(locationNames, egaGraph, originX, originY, cheat);
            }
        }
    }

    private static boolean isGarbageLocationName(String msg) {
        return "I".equals(msg)
                || "Description I".equals(msg)
                || "Description L".equals(msg)
                || "Description N".equals(msg)
                || "Description P".equals(msg)
                || "Description Q".equals(msg);
    }

    private void addLocationNamesThreeLines(
            RenderableText locationNames,
            EgaGraph egaGraph,
            int textTileSize,
            int coordOffset,
            boolean cheat,
            boolean useOrigin) {
        addLocationNamesThreeLines(locationNames, egaGraph, textTileSize, coordOffset, cheat, useOrigin, 0.0f, 0.0f);
    }

    private void addLocationNamesThreeLines(
            RenderableText locationNames,
            EgaGraph egaGraph,
            int textTileSize,
            int coordOffset,
            boolean cheat,
            boolean useOrigin,
            float originX,
            float originY) {
        int groundColor = getGroundColor();
        int textColor = (groundColor == EgaColor.EGA_BRIGHT_WHITE || groundColor == EgaColor.EGA_BRIGHT_YELLOW)
                ? EgaColor.EGA_BLACK : EgaColor.EGA_BRIGHT_WHITE;
        LevelLocationNames names = egaGraph.getWorldLocationNames(getLevelIndex());

        for (Map.Entry<Integer, LocationNameBestPos> entry : locationNameBestPositions.entrySet()) {
            String locationMessage = names.getLocationName(entry.getKey());
            LocationNameBestPos pos = entry.getValue();
            if ((cheat || isTileClearFromFogOfWar(pos.x(), pos.y())) && !isGarbageLocationName(locationMessage)) {
                int x = useOrigin
                        ? (int) ((pos.x() - originX) * textTileSize) + (textTileSize / 2)
                        : ((pos.x() + coordOffset) * textTileSize) + (textTileSize / 2);
                int y = useOrigin
                        ? (int) ((pos.y() - originY) * textTileSize)
                        : ((pos.y() + coordOffset) * textTileSize);
                int availableSpaceInPixels = pos.horizontalSpaceInTiles() * textTileSize;

                List<String> subStrings = new ArrayList<>();
                if (locationNames.getWidthInPixels(locationMessage) <= availableSpaceInPixels) {
                    subStrings.add(locationMessage);
                } else {
                    locationNames.splitTextInTwo(locationMessage, subStrings);
                    if (subStrings.size() == 2
                            && (locationNames.getWidthInPixels(subStrings.get(0)) > availableSpaceInPixels
                            || locationNames.getWidthInPixels(subStrings.get(1)) > availableSpaceInPixels)) {
                        locationNames.splitTextInThree(locationMessage, subStrings);
                    }
                }

                if (subStrings.size() == 1) {
                    locationNames.centered(subStrings.get(0), textColor, x, y + 11);
                } else if (subStrings.size() == 2) {
                    locationNames.centered(subStrings.get(0), textColor, x, y + 6);
                    locationNames.centered(subStrings.get(1), textColor, x, y + 16);
                } else {
                    locationNames.centered(subStrings.get(0), textColor, x, y + 1);
                    locationNames.centered(subStrings.get(1), textColor, x, y + 11);
                    locationNames.centered(subStrings.get(2), textColor, x, y + 21);
                }
            }
        }
    }

    private void addLocationNamesTwoLines(
            RenderableText locationNames,
            EgaGraph egaGraph,
            float originX,
            float originY,
            boolean cheat) {
        int groundColor = getGroundColor();
        int textColor = (groundColor == EgaColor.EGA_BRIGHT_WHITE || groundColor == EgaColor.EGA_BRIGHT_YELLOW)
                ? EgaColor.EGA_BLACK : EgaColor.EGA_BRIGHT_WHITE;
        int textTileSize = 16;
        LevelLocationNames names = egaGraph.getWorldLocationNames(getLevelIndex());

        for (Map.Entry<Integer, LocationNameBestPos> entry : locationNameBestPositions.entrySet()) {
            String rawMessage = names.getLocationName(entry.getKey());
            LocationNameBestPos pos = entry.getValue();
            if ((cheat || isTileClearFromFogOfWar(pos.x(), pos.y())) && !isGarbageLocationName(rawMessage)) {
                int x = (int) ((pos.x() - originX) * textTileSize) + (textTileSize / 2);
                int y = (int) ((pos.y() - originY) * textTileSize);
                int availableSpaceInPixels = pos.horizontalSpaceInTiles() * textTileSize;
                String locationMessage = removeTrailingSpaces(rawMessage);

                List<String> subStrings = new ArrayList<>();
                if (locationNames.getWidthInPixels(locationMessage) <= availableSpaceInPixels) {
                    subStrings.add(locationMessage);
                } else {
                    locationNames.splitTextInTwo(locationMessage, subStrings);
                    if (subStrings.size() == 2 && pos.verticalSpaceInTiles() > 2) {
                        if (locationNames.getWidthInPixels(subStrings.get(0)) > availableSpaceInPixels
                                || locationNames.getWidthInPixels(subStrings.get(1))
                                > calculateHorizontalSpaceInTiles(pos.x(), pos.y() + 1) * textTileSize) {
                            subStrings.clear();
                        }
                    } else {
                        subStrings.clear();
                    }
                }

                if (subStrings.size() == 1) {
                    locationNames.centered(subStrings.get(0), textColor, x, y + 3);
                } else if (subStrings.size() == 2) {
                    locationNames.centered(subStrings.get(0), textColor, x, y + 4);
                    locationNames.centered(subStrings.get(1), textColor, x, y + 18);
                }
            }
        }
    }

    private static int getTileIdFromActor(Actor actor) {
        int tileId0 = actor.getDecorateActor().spawnOnAllDifficulties;
        int tileId1 = actor.getDecorateActor().spawnOnNormalAndHard;
        int tileId2 = actor.getDecorateActor().spawnOnHard;
        int firstTileId = (tileId0 > 0 && (tileId0 < tileId1 || tileId1 == 0) && (tileId0 < tileId2 || tileId2 == 0))
                ? tileId0
                : (tileId1 > 0 && (tileId1 < tileId0 || tileId0 == 0) && (tileId1 < tileId2 || tileId2 == 0))
                ? tileId1 : tileId2;
        return (firstTileId > 0) ? firstTileId - 1 : 0;
    }

    private int hideDestructibleTiles(int tileIndex) {
        return (wallsInfo.get(tileIndex).wallType == WallType.WT_DESTRUCTABLE) ? tileIndex - 7 : tileIndex;
    }

    private int getDarkWallPictureIndex(int tileIndex, long ticks) {
        if (tileIndex >= 0 && tileIndex < wallsInfo.size()) {
            return getAnimatedWallTexture(wallsInfo.get(tileIndex).textureDark, ticks);
        }
        return 1;
    }

    private int getLightWallPictureIndex(int tileIndex, long ticks) {
        if (tileIndex >= 0 && tileIndex < wallsInfo.size()) {
            return getAnimatedWallTexture(wallsInfo.get(tileIndex).textureLight, ticks);
        }
        return 1;
    }

    private static int getAnimatedWallTexture(List<Integer> frames, long ticks) {
        int numberOfFrames = frames.size();
        if (numberOfFrames > 1) {
            long frameDurationInTicks = 8L;
            long animDurationInTicks = frameDurationInTicks * numberOfFrames;
            int currentFrame = (int) ((ticks % animDurationInTicks) / frameDurationInTicks);
            return frames.get(currentFrame);
        }
        return frames.get(0);
    }

    public void removeActor(Actor actor) {
        for (int i = 0; i < MAX_NON_BLOCKING_ACTORS; i++) {
            if (nonBlockingActors[i] == actor) {
                nonBlockingActors[i] = null;
            }
        }
        for (int i = 0; i < blockingActors.length; i++) {
            if (blockingActors[i] == actor) {
                blockingActors[i] = null;
            }
        }
    }

    private int getWallCapMainColor() {
        return (getGroundColor() == EgaColor.EGA_LIGHT_GRAY) ? EgaColor.EGA_DARK_GRAY : EgaColor.EGA_LIGHT_GRAY;
    }

    private int getWallCapCenterColor(int x, int y, boolean cheat) {
        int wallCapMainColor = getWallCapMainColor();
        int removableWallColor = (wallCapMainColor == EgaColor.EGA_DARK_GRAY)
                ? EgaColor.EGA_LIGHT_GRAY : EgaColor.EGA_DARK_GRAY;
        KeyId requiredKey = getRequiredKeyForDoor(x, y);
        boolean door = isDoor(x, y);
        if (door && requiredKey == KeyId.RED_KEY) {
            return EgaColor.EGA_RED;
        }
        if (door && requiredKey == KeyId.BLUE_KEY) {
            return EgaColor.EGA_BLUE;
        }
        if (door && requiredKey == KeyId.GREEN_KEY) {
            return EgaColor.EGA_GREEN;
        }
        if (door && requiredKey == KeyId.YELLOW_KEY) {
            return EgaColor.EGA_BRIGHT_YELLOW;
        }
        if (isRemovableDoor(x, y) || (cheat && (isExplosiveWall(x, y) || isFakeWall(x, y)))) {
            return removableWallColor;
        }
        if (isVictoryDoor(x, y)) {
            return EgaColor.EGA_BRIGHT_CYAN;
        }
        return wallCapMainColor;
    }

    private int calculateHorizontalSpaceInTiles(int x, int y) {
        int floorTile = getWallTile(x, y);
        int tilesToTheLeft = 0;
        while (x - tilesToTheLeft > 0 && getWallTile(x - tilesToTheLeft - 1, y) == floorTile) {
            tilesToTheLeft++;
        }
        int tilesToTheRight = 0;
        while (x + tilesToTheRight + 1 < levelWidth && getWallTile(x + tilesToTheRight + 1, y) == floorTile) {
            tilesToTheRight++;
        }
        return (tilesToTheLeft > tilesToTheRight) ? (tilesToTheRight * 2) + 1 : (tilesToTheLeft * 2) + 1;
    }

    private int calculateVerticalSpaceInTiles(int x, int y) {
        int floorTile = getWallTile(x, y);
        int tilesAbove = 0;
        while (y - tilesAbove > 0 && getWallTile(x, y - tilesAbove - 1) == floorTile) {
            tilesAbove++;
        }
        int tilesBelow = 0;
        while (y + tilesBelow + 1 < levelHeight && getWallTile(x, y + tilesBelow + 1) == floorTile) {
            tilesBelow++;
        }
        return (tilesAbove > tilesBelow) ? (tilesBelow * 2) + 1 : (tilesAbove * 2) + 1;
    }

    private void updateLocationNamesBestPositions() {
        locationNameBestPositions.clear();
        for (int y = 0; y < levelHeight; y++) {
            for (int x = 0; x < levelWidth; x++) {
                int wallTile = getWallTile(x, y);
                if (wallTile > 180) {
                    int locationNameIndex = (wallTile - 180) & 0xFF;
                    int hSpace = calculateHorizontalSpaceInTiles(x, y);
                    int vSpace = calculateVerticalSpaceInTiles(x, y);
                    LocationNameBestPos currentPos = new LocationNameBestPos(hSpace, vSpace, x, y);
                    LocationNameBestPos prev = locationNameBestPositions.get(locationNameIndex);
                    if (prev == null
                            || currentPos.horizontalSpaceInTiles() > prev.horizontalSpaceInTiles()
                            || (currentPos.horizontalSpaceInTiles() == prev.horizontalSpaceInTiles()
                            && currentPos.verticalSpaceInTiles() > prev.verticalSpaceInTiles())) {
                        locationNameBestPositions.put(locationNameIndex, currentPos);
                    }
                }
            }
        }
    }

    private static String removeTrailingSpaces(String str) {
        int last = str.length() - 1;
        while (last >= 0 && str.charAt(last) == ' ') {
            last--;
        }
        return str.substring(0, last + 1);
    }

    private static boolean isPointVisible(float pointX, float pointY, float x1, float y1, float x2, float y2) {
        float xv1 = x2 - x1;
        float yv1 = y2 - y1;
        float xv2 = x2 - pointX;
        float yv2 = y2 - pointY;
        return (xv1 * yv2 - yv1 * xv2) > 0.0f;
    }
}
