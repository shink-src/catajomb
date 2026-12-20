package org.catajomb.cat3d;

import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.GuiElementBase;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Picture;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;

/**
 * Authentic Catacomb 3-D framed menu page header and footer instructions.
 */
public class GuiPageFrameCat3D extends GuiElementBase {
    public enum MenuHeader {
        MAIN,
        NEW_GAME,
        OPTIONS,
        VIDEO,
        MOUSE_KEYBOARD,
        GAME_CONTROLLER,
        SOUND,
        MUSIC,
        GAMEPLAY,
        LOAD_GAME,
        SAVE_GAME
    }

    private final MenuHeader menuHeader;
    private final RenderableText renderableText;
    private final Picture pictureMainMenu;
    private final Picture pictureNewGame;
    private final Picture pictureOptions;
    private final Picture pictureControls;
    private final Picture pictureSound;
    private final Picture pictureMusic;
    private final Picture pictureLoadGame;
    private final Picture pictureSaveGame;
    private final Picture pictureKeyboard;
    private String instructionsFirstLine = "";
    private String instructionsSecondLine = "";
    private String instructionsThirdLine = "";

    public GuiPageFrameCat3D(
            PlayerInput playerInput,
            EgaGraph egaGraph,
            MenuHeader menuHeader,
            RenderableText renderableText) {
        super(playerInput);
        this.menuHeader = menuHeader;
        this.renderableText = renderableText;
        this.pictureMainMenu = egaGraph.getPicture(EgaGraphCatacomb3D.CP_MAINMENUPIC);
        this.pictureNewGame = egaGraph.getPicture(EgaGraphCatacomb3D.CP_NEWGAMEMENUPIC);
        this.pictureOptions = egaGraph.getPicture(EgaGraphCatacomb3D.CP_OPTIONSMENUPIC);
        this.pictureControls = egaGraph.getPicture(EgaGraphCatacomb3D.CP_KEYBUTTONPIC);
        this.pictureSound = egaGraph.getPicture(EgaGraphCatacomb3D.CP_SOUNDMENUPIC);
        this.pictureMusic = egaGraph.getPicture(EgaGraphCatacomb3D.CP_MUSICMENUPIC);
        this.pictureLoadGame = egaGraph.getPicture(EgaGraphCatacomb3D.CP_LOADMENUPIC);
        this.pictureSaveGame = egaGraph.getPicture(EgaGraphCatacomb3D.CP_SAVEMENUPIC);
        this.pictureKeyboard = egaGraph.getPicture(EgaGraphCatacomb3D.CP_KEYBOARDMENUPIC);
    }

    @Override
    public void draw(IRenderer renderer) {
        renderer.render2DBar(77, 55, 154, 1, EgaColor.EGA_BRIGHT_RED);
        renderer.render2DBar(77, 133, 154, 1, EgaColor.EGA_BRIGHT_RED);
        switch (menuHeader) {
            case MAIN -> renderer.render2DPicture(pictureMainMenu, 80, 48);
            case NEW_GAME -> renderer.render2DPicture(pictureNewGame, 80, 48);
            case OPTIONS -> renderer.render2DPicture(pictureOptions, 80, 48);
            case VIDEO -> {
                renderer.render2DPictureSegment(pictureSaveGame, 80, 48, 16, 0, 8, 12);
                renderer.render2DPictureSegment(pictureMainMenu, 88, 48, 19, 0, 3, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 91, 48, 24, 0, 7, 12);
                renderer.render2DPictureSegment(pictureSaveGame, 98, 48, 24, 0, 7, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 105, 48, 10, 0, 7, 12);
                renderer.render2DPictureSegment(pictureMainMenu, 112, 48, 30, 0, 34, 12);
            }
            case MOUSE_KEYBOARD -> {
                renderer.render2DPictureSegment(pictureMainMenu, 80, 48, 30, 0, 11, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 91, 48, 10, 0, 7, 12);
                renderer.render2DPictureSegment(pictureMainMenu, 98, 48, 54, 0, 7, 12);
                renderer.render2DPictureSegment(pictureOptions, 105, 48, 41, 0, 7, 12);
                renderer.render2DPictureSegment(pictureSaveGame, 112, 48, 24, 0, 7, 12);
                renderer.render2DPictureSegment(pictureMusic, 119, 48, 34, 0, 3, 12);
                renderer.render2DPictureSegment(pictureKeyboard, 122, 48, 3, 0, 55, 12);
                renderer.render2DPictureSegment(pictureControls, 177, 48, 44, 0, 40, 12);
            }
            case GAME_CONTROLLER -> {
                renderer.render2DPictureSegment(pictureNewGame, 80, 48, 26, 0, 31, 12);
                renderer.render2DPictureSegment(pictureMusic, 111, 48, 34, 0, 3, 12);
                renderer.render2DPictureSegment(pictureMusic, 114, 48, 28, 0, 7, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 121, 48, 10, 0, 7, 12);
                renderer.render2DPictureSegment(pictureNewGame, 128, 48, 3, 0, 7, 12);
                renderer.render2DPictureSegment(pictureOptions, 135, 48, 17, 0, 7, 12);
                renderer.render2DPictureSegment(pictureKeyboard, 142, 48, 44, 0, 7, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 149, 48, 10, 0, 7, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 156, 48, 3, 0, 7, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 163, 48, 3, 0, 7, 12);
                renderer.render2DPictureSegment(pictureSaveGame, 170, 48, 24, 0, 7, 12);
                renderer.render2DPictureSegment(pictureKeyboard, 177, 48, 44, 0, 7, 12);
                renderer.render2DPictureSegment(pictureControls, 184, 48, 44, 0, 40, 12);
            }
            case SOUND -> renderer.render2DPicture(pictureSound, 80, 48);
            case MUSIC -> renderer.render2DPicture(pictureMusic, 80, 48);
            case LOAD_GAME -> renderer.render2DPicture(pictureLoadGame, 80, 48);
            case SAVE_GAME -> renderer.render2DPicture(pictureSaveGame, 80, 48);
            case GAMEPLAY -> {
                renderer.render2DPictureSegment(pictureNewGame, 80, 48, 26, 0, 29, 12);
                renderer.render2DPictureSegment(pictureOptions, 109, 48, 9, 0, 8, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 117, 48, 3, 0, 7, 12);
                renderer.render2DPictureSegment(pictureLoadGame, 124, 48, 17, 0, 7, 12);
                renderer.render2DPictureSegment(pictureKeyboard, 131, 48, 16, 0, 7, 12);
                renderer.render2DPictureSegment(pictureMainMenu, 138, 48, 30, 0, 34, 12);
            }
        }

        renderableText.leftAligned(instructionsFirstLine, EgaColor.EGA_RED, 78, 135);
        renderableText.leftAligned(instructionsSecondLine, EgaColor.EGA_RED, 163, 135);
        renderableText.centered(instructionsThirdLine, EgaColor.EGA_RED, 154, 144);
    }

    public void setInstructions(String firstLine, String secondLine, String thirdLine) {
        this.instructionsFirstLine = firstLine;
        this.instructionsSecondLine = secondLine;
        this.instructionsThirdLine = thirdLine;
    }
}
