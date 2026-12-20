package org.catajomb.engine;

/**
 * Tracks player score and staged point-rollover updates.
 */
public class Score {
    private long points = 0L;
    private long pointsToAdd = 0L;
    private long pointsAddedTimestamp = 0L;

    public long getPoints() {
        return points;
    }

    public void setPoints(long points) {
        this.points = points;
        this.pointsToAdd = 0L;
        this.pointsAddedTimestamp = 0L;
    }

    public void addPoints(long points) {
        this.pointsToAdd += points;
    }

    public boolean update(long timestamp) {
        if (pointsToAdd > 0 && timestamp - pointsAddedTimestamp > 100L) {
            long addedPoints = (pointsToAdd > 1000L) ? 1000L
                    : (pointsToAdd > 100L) ? 100L
                    : (pointsToAdd < 20L) ? pointsToAdd : 20L;
            points += addedPoints;
            pointsToAdd -= addedPoints;
            pointsAddedTimestamp = timestamp;
            return true;
        }
        return false;
    }

    public void updateAll() {
        points += pointsToAdd;
        pointsToAdd = 0L;
    }

    public void reset() {
        points = 0L;
        pointsToAdd = 0L;
        pointsAddedTimestamp = 0L;
    }
}
