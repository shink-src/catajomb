package org.catajomb.engine;

/**
 * 8-way cardinal/diagonal movement directions plus NODIR.
 */
public enum ActorDirection {
    NORTH,
    EAST,
    SOUTH,
    WEST,
    NORTHEAST,
    SOUTHEAST,
    SOUTHWEST,
    NORTHWEST,
    NODIR;

    public static ActorDirection fromOrdinal(int ordinal) {
        ActorDirection[] values = values();
        return (ordinal >= 0 && ordinal < values.length) ? values[ordinal] : NODIR;
    }
}
