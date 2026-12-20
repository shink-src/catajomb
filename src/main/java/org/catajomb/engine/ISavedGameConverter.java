package org.catajomb.engine;

/**
 * Converts DOS saved-game object records into CatacombGL actors/states.
 */
public interface ISavedGameConverter {
    int getActorId(SavedGameInDosFormat.ObjectInDosFormat dosObject);

    Decorate.DecorateStateId getDecorateStateId(SavedGameInDosFormat.ObjectInDosFormat dosObject);

    int getAnimationFrame(SavedGameInDosFormat.ObjectInDosFormat dosObject);

    boolean isInertObject(int obclass);

    boolean isActive(int dosObjectActive);

    void setFarPointerOffset(long playerState32);

    boolean shouldAlwaysDropItem();
}
