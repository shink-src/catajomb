package org.catajomb.engine;

/**
 * Visualizes nearby active actors as blips on the crystal ball radar.
 */
public class Radar {
    public record RadarBlip(float offsetX, float offsetY, int color) {
    }

    public static final int MAX_BLIPS = 60;

    private static final int RED_GEM = 0;
    private static final int GREEN_GEM = 1;
    private static final int BLUE_GEM = 2;
    private static final int YELLOW_GEM = 3;
    private static final int PURPLE_GEM = 4;

    private static final int[] FLICKERING_COLORS = {
            EgaColor.EGA_RED, EgaColor.EGA_BRIGHT_BLUE, EgaColor.EGA_BRIGHT_YELLOW
    };

    private final RadarBlip[] radarBlips = new RadarBlip[MAX_BLIPS];
    private int numberOfBlips = 0;
    private float playerPosX = 0.0f;
    private float playerPosY = 0.0f;
    private float playerAngle = 0.0f;
    private int flickeringColor = EgaColor.EGA_BLACK;
    private final boolean[] gemPresent = new boolean[5];

    public void resetRadar(Actor player, PlayerInventory playerInventory, long timeStamp) {
        this.playerPosX = player.getX();
        this.playerPosY = player.getY();
        this.playerAngle = player.getAngle();
        this.numberOfBlips = 0;
        int flickeringColorIndex = ((int) ((timeStamp % 1000L) / 14.3)) % 3;
        this.flickeringColor = FLICKERING_COLORS[flickeringColorIndex];
        gemPresent[BLUE_GEM] = playerInventory.getGem(BLUE_GEM);
        gemPresent[RED_GEM] = playerInventory.getGem(RED_GEM);
        gemPresent[YELLOW_GEM] = playerInventory.getGem(YELLOW_GEM);
        gemPresent[GREEN_GEM] = playerInventory.getGem(GREEN_GEM);
        gemPresent[PURPLE_GEM] = playerInventory.getGem(PURPLE_GEM);
    }

    public void addActors(Actor[] actors, int numberOfActors) {
        float playerAngleInRadians = GameMath.degreesToRadians(playerAngle);
        float psin = (float) Math.sin(playerAngleInRadians);
        float pcos = (float) Math.cos(playerAngleInRadians);
        float radarHalfWidth = 25.5f;
        float radarRadius = 17.0f;

        float xl = playerPosX - radarHalfWidth;
        float xh = playerPosX + radarHalfWidth;
        float yl = playerPosY - radarHalfWidth;
        float yh = playerPosY + radarHalfWidth;

        for (int i = 0; i < numberOfActors; i++) {
            if (numberOfBlips == MAX_BLIPS) {
                break;
            }
            Actor actor = actors[i];
            if (actor == null || !actor.isActive() || actor.isDead()
                    || actor.getState() == Decorate.DecorateStateId.STATE_ID_HIDDEN) {
                continue;
            }
            Decorate.ActorRadarVisibility vis = actor.getDecorateActor().radarVisibility;
            if (vis == Decorate.ActorRadarVisibility.NEVER
                    || (vis == Decorate.ActorRadarVisibility.WITH_BLUE_GEM && !gemPresent[BLUE_GEM])
                    || (vis == Decorate.ActorRadarVisibility.WITH_RED_GEM && !gemPresent[RED_GEM])
                    || (vis == Decorate.ActorRadarVisibility.WITH_GREEN_GEM && !gemPresent[GREEN_GEM])
                    || (vis == Decorate.ActorRadarVisibility.WITH_PURPLE_GEM && !gemPresent[PURPLE_GEM])
                    || (vis == Decorate.ActorRadarVisibility.WITH_YELLOW_GEM && !gemPresent[YELLOW_GEM])
                    || (vis == Decorate.ActorRadarVisibility.WITH_ALL_GEMS
                    && (!gemPresent[BLUE_GEM] || !gemPresent[RED_GEM] || !gemPresent[YELLOW_GEM]
                    || !gemPresent[GREEN_GEM] || !gemPresent[PURPLE_GEM]))) {
                continue;
            }

            float oX = actor.getX();
            float oY = actor.getY();
            if (oX >= xl && oX <= xh && oY >= yl && oY <= yh) {
                float dx = playerPosX - oX;
                float dy = playerPosY - oY;
                float oRadius = (float) Math.sqrt((dx * dx) + (dy * dy));
                if (oRadius < radarRadius) {
                    float offY = -(dy * pcos) + (dx * psin);
                    float offX = -(dy * psin) - (dx * pcos);
                    int color = (vis == Decorate.ActorRadarVisibility.FLICKERING)
                            ? flickeringColor : actor.getDecorateActor().radarColor;
                    radarBlips[numberOfBlips++] = new RadarBlip(offX, offY, color);
                }
            }
        }
    }

    public RadarBlip getRadarBlip(int index) {
        return (index >= 0 && index < numberOfBlips) ? radarBlips[index] : new RadarBlip(0.0f, 0.0f, 0);
    }

    public int getNumberOfBlips() {
        return numberOfBlips;
    }
}
