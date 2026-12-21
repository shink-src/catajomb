package org.catajomb.cat3d;

import java.util.List;
import java.util.function.BooleanSupplier;
import org.catajomb.engine.AudioPlayer;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.ControlAction;
import org.catajomb.engine.ControlsMap;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.GuiElementBase;
import org.catajomb.engine.GuiElementHighScores;
import org.catajomb.engine.GuiElementList;
import org.catajomb.engine.GuiEvent;
import org.catajomb.engine.GuiMenu;
import org.catajomb.engine.GuiPage;
import org.catajomb.engine.HighScores;
import org.catajomb.engine.IMenu;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;
import org.catajomb.engine.SavedGameInDosFormat;
import org.catajomb.engine.SavedGamesInDosFormat;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

/**
 * Authentic Catacomb 3-D framed control panel menu, extended with Catajomb video/RT options.
 */
public class Catacomb3DMenu implements IMenu {
    private static final int BROWSE_MENU_SOUND = 0;

    private static final int RESTORE_GAME_LIST_ID = 1;
    private static final int SAVE_GAME_LIST_ID = 2;
    private static final int PAGE_MAIN_ID = 3;
    private static final int PAGE_VIDEO_ID = 4;
    private static final int PAGE_CUSTOMIZE_MOUSE_AND_KEYBOARD_ID = 5;
    private static final int PAGE_CUSTOMIZE_GAME_CONTROLLER_ID = 6;
    private static final int PAGE_SOUND_ID = 7;
    private static final int PAGE_MUSIC_ID = 8;
    private static final int PAGE_GAMEPLAY_ID = 9;
    private static final int PAGE_RESTORE_GAME_ID = 10;
    private static final int PAGE_SAVE_GAME_ID = 11;
    private static final int PAGE_HIGH_SCORES_ID = 12;
    private static final int PAGE_SKULL_N_BONES_ID = 13;
    private static final int PAGE_NEW_GAME_ID = 14;
    private static final int PAGE_OPTIONS_ID = 15;
    private static final int GO_TO_SAVE_GAME_ID = 16;
    private static final int END_GAME_ID = 17;
    private static final int SELECT_VSYNC_ID = 18;
    private static final int SELECT_SCREEN_RESOLUTION_ID = 19;
    private static final int SELECT_GAME_CONTROLLER_ID = 20;
    private static final int SELECT_RAY_TRACING_ID = 21;
    private static final int SELECT_RT_REFLECTIONS_ID = 22;
    private static final int SELECT_SURFACE_RELIEF_ID = 23;
    private static final int SELECT_VOLUMETRIC_FOG_ID = 24;
    private static final int SELECT_PATH_TRACING_ID = 25;
    private static final int SELECT_RT_DENOISING_ID = 26;

    private static final List<String> ENUM_NAMES_SOUND =
            List.of("NO SOUND EFFECTS", "PC SPEAKER", "ADLIB/SOUNDBLASTER");
    private static final List<String> ENUM_NAMES_MUSIC =
            List.of("NO MUSIC", "ADLIB/SOUNDBLASTER");

    private final boolean gameControllerDetected;
    private boolean menuActive = false;
    private boolean saveGameEnabled = false;
    private final ConfigurationSettings configurationSettings;
    private final AudioPlayer audioPlayer;
    private final List<String> savedGames;
    private final StringBuilder newSaveGameNameBuilder = new StringBuilder();
    private String selectedSaveGameName = "";
    private boolean askForOverwrite = false;
    private boolean askForReset = false;
    private boolean askForResetClassic = false;
    private boolean askForEndGame = false;
    private int askForEndGameGuiAction = GuiEvent.GUI_ACTION_NONE;
    private boolean askForQuit = false;
    private final HighScores highScores;
    private long menuActivatedTimestamp = 0L;
    private long savingPopupTimestamp = 0L;
    private String savingPopupName = "";
    private final GuiMenu guiMenu;
    private final RenderableText renderableText;
    private final RenderableText renderableTextDefaultFont;
    private final RenderableTiles renderableTiles;
    private boolean flashIcon = false;
    private long timeStamp = 0L;
    private final GuiElementButtonCat3D returnToGameButton;
    private final SavedGamesInDosFormat savedGamesInDosFormat;
    private final BooleanSupplier flashSupplier = () -> flashIcon;

    public Catacomb3DMenu(
            ConfigurationSettings configurationSettings,
            AudioPlayer audioPlayer,
            PlayerInput playerInput,
            EgaGraph egaGraph,
            List<String> savedGames,
            HighScores highScores,
            SavedGamesInDosFormat savedGamesInDosFormat,
            IRenderer renderer) {
        this.gameControllerDetected = playerInput.isGameControllerDetected();
        this.configurationSettings = configurationSettings;
        this.audioPlayer = audioPlayer;
        this.savedGames = savedGames;
        this.highScores = highScores;
        this.savedGamesInDosFormat = savedGamesInDosFormat;
        this.guiMenu = new GuiMenu(playerInput);
        this.renderableText = new RenderableText(egaGraph.getFont(4));
        this.renderableTextDefaultFont = new RenderableText(egaGraph.getDefaultFont(7));
        this.renderableTiles = new RenderableTiles(egaGraph.getTilesSize8());

        String firstInstruction = gameControllerDetected ? "D-pad move" : "Arrows move";
        String secondInstruction = gameControllerDetected ? "(A) selects" : "Enter selects";
        String thirdInstruction = gameControllerDetected ? "(B) to back out" : "Esc to back out";

        int buttonWidth = 148;
        int buttonHeight = 8;

        // Main menu
        GuiPage guiPageMain = new GuiPage(playerInput);
        guiPageMain.setId(PAGE_MAIN_ID);
        GuiPageFrameCat3D pageFrameMain = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.MAIN, renderableText);
        pageFrameMain.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageMain.addChild(pageFrameMain);

        GuiElementList elementListMain = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, null, BROWSE_MENU_SOUND);
        elementListMain.addChild(new GuiElementButtonCat3D(playerInput, "NEW GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_NEW_GAME_ID), renderableText, renderableTiles, flashSupplier));
        elementListMain.addChild(new GuiElementButtonCat3D(playerInput, "LOAD GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_RESTORE_GAME_ID), renderableText, renderableTiles, flashSupplier));
        GuiElementButtonCat3D goToSaveGameButton = new GuiElementButtonCat3D(playerInput, "SAVE GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_SAVE_GAME_ID), renderableText, renderableTiles, flashSupplier);
        goToSaveGameButton.setId(GO_TO_SAVE_GAME_ID);
        elementListMain.addChild(goToSaveGameButton);
        elementListMain.addChild(new GuiElementButtonCat3D(playerInput, "OPTIONS", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_OPTIONS_ID), renderableText, renderableTiles, flashSupplier));
        returnToGameButton = new GuiElementButtonCat3D(playerInput, "RETURN TO DEMO", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_CLOSE, 0), renderableText, renderableTiles, flashSupplier);
        elementListMain.addChild(returnToGameButton);
        GuiElementButtonCat3D endGameButton = new GuiElementButtonCat3D(playerInput, "END GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_END_GAME, PAGE_NEW_GAME_ID), renderableText, renderableTiles, flashSupplier);
        endGameButton.setId(END_GAME_ID);
        elementListMain.addChild(endGameButton);
        elementListMain.addChild(new GuiElementButtonCat3D(playerInput, "SKULL 'N' BONES", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_SKULL_N_BONES_ID), renderableText, renderableTiles, flashSupplier));
        elementListMain.addChild(new GuiElementButtonCat3D(playerInput, "QUIT", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_QUIT, 0), renderableText, renderableTiles, flashSupplier));
        guiPageMain.addChild(elementListMain, 112, 62, 0);

        // Options menu
        GuiPage guiPageOptions = new GuiPage(playerInput);
        guiPageOptions.setId(PAGE_OPTIONS_ID);
        GuiPageFrameCat3D pageFrameOptions = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.OPTIONS, renderableText);
        pageFrameOptions.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageOptions.addChild(pageFrameOptions);

        GuiElementList elementListOptions = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, null, BROWSE_MENU_SOUND);
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "MOUSE KEYBOARD", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_CUSTOMIZE_MOUSE_AND_KEYBOARD_ID), renderableText, renderableTiles, flashSupplier));
        GuiElementButtonCat3D goToControllerButton = new GuiElementButtonCat3D(playerInput, "GAME CONTROLLER", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_CUSTOMIZE_GAME_CONTROLLER_ID), renderableText, renderableTiles, flashSupplier);
        goToControllerButton.setId(SELECT_GAME_CONTROLLER_ID);
        elementListOptions.addChild(goToControllerButton);
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "VIDEO", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_VIDEO_ID), renderableText, renderableTiles, flashSupplier));
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "SOUND", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_SOUND_ID), renderableText, renderableTiles, flashSupplier));
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "MUSIC", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_MUSIC_ID), renderableText, renderableTiles, flashSupplier));
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "GAMEPLAY", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_GAMEPLAY_ID), renderableText, renderableTiles, flashSupplier));
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "RESET TO DEFAULTS", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_RESET_TO_DEFAULTS, 0), renderableText, renderableTiles, flashSupplier));
        elementListOptions.addChild(new GuiElementButtonCat3D(playerInput, "RESET TO CLASSIC LOOK", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_RESET_TO_CLASSIC, 0), renderableText, renderableTiles, flashSupplier));
        guiPageOptions.addChild(elementListOptions, 88, 62, 0);

        // New game menu
        GuiPage guiPageNewGame = new GuiPage(playerInput);
        guiPageNewGame.setId(PAGE_NEW_GAME_ID);
        GuiPageFrameCat3D pageFrameNewGame = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.NEW_GAME, renderableText);
        pageFrameNewGame.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageNewGame.addChild(pageFrameNewGame);

        GuiElementList elementListNewGame = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, null, BROWSE_MENU_SOUND);
        elementListNewGame.addChild(new GuiElementButtonCat3D(playerInput, "BEGIN EASY GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NEW_GAME_EASY, 0), renderableText, renderableTiles, flashSupplier));
        elementListNewGame.addChild(new GuiElementButtonCat3D(playerInput, "BEGIN NORMAL GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NEW_GAME_NORMAL, 0), renderableText, renderableTiles, flashSupplier));
        elementListNewGame.addChild(new GuiElementButtonCat3D(playerInput, "BEGIN HARD GAME", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NEW_GAME_HARD, 0), renderableText, renderableTiles, flashSupplier));
        guiPageNewGame.addChild(elementListNewGame, 88, 62, 0);

        // Video menu (includes Catajomb lighting, wall height, upscaling, and RT toggles)
        GuiPage guiPageVideo = new GuiPage(playerInput);
        guiPageVideo.setId(PAGE_VIDEO_ID);
        GuiPageFrameCat3D pageFrameVideo = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.VIDEO, renderableText);
        pageFrameVideo.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageVideo.addChild(pageFrameVideo);

        GuiElementListCat3D elementListVideo = new GuiElementListCat3D(
                playerInput, 8, buttonWidth, buttonHeight, null, BROWSE_MENU_SOUND);
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_MODE), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        GuiElementEnumSelectionCat3D resSel = new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_RESOLUTION), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        resSel.setId(SELECT_SCREEN_RESOLUTION_ID);
        elementListVideo.addChild(resSel);
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_ASPECT_RATIO), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementIntSelectionCat3D(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_FOV), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_FILTER), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_UPSCALE), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_DEPTH_SHADING), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        GuiElementBoolSelectionCat3D rtSel = new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_RAY_TRACING), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        rtSel.setId(SELECT_RAY_TRACING_ID);
        elementListVideo.addChild(rtSel);
        GuiElementBoolSelectionCat3D ptSel = new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_PATH_TRACING), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        ptSel.setId(SELECT_PATH_TRACING_ID);
        elementListVideo.addChild(ptSel);
        GuiElementBoolSelectionCat3D rtReflSel = new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_RT_REFLECTIONS), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        rtReflSel.setId(SELECT_RT_REFLECTIONS_ID);
        elementListVideo.addChild(rtReflSel);
        GuiElementBoolSelectionCat3D reliefSel = new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_SURFACE_RELIEF), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        reliefSel.setId(SELECT_SURFACE_RELIEF_ID);
        elementListVideo.addChild(reliefSel);
        GuiElementBoolSelectionCat3D fogSel = new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        fogSel.setId(SELECT_VOLUMETRIC_FOG_ID);
        elementListVideo.addChild(fogSel);
        GuiElementEnumSelectionCat3D denoiseSel = new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        denoiseSel.setId(SELECT_RT_DENOISING_ID);
        elementListVideo.addChild(denoiseSel);
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SHOW_FPS_MODE), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        GuiElementBoolSelectionCat3D vSyncSel = new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_VSYNC), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier);
        vSyncSel.setId(SELECT_VSYNC_ID);
        elementListVideo.addChild(vSyncSel);
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        elementListVideo.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_CAMERA_POSITION), 104, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        guiPageVideo.addChild(elementListVideo, 76, 62, 0);

        // Mouse and keyboard menu
        GuiPage guiPageMouseAndKeyboard = new GuiPage(playerInput);
        guiPageMouseAndKeyboard.setId(PAGE_CUSTOMIZE_MOUSE_AND_KEYBOARD_ID);
        GuiPageFrameCat3D pageFrameMk = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.MOUSE_KEYBOARD, renderableText);
        pageFrameMk.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageMouseAndKeyboard.addChild(pageFrameMk);
        GuiElementListCat3D listMk = new GuiElementListCat3D(
                playerInput, 8, 150, buttonHeight, null, BROWSE_MENU_SOUND);
        listMk.addChild(new GuiElementEnumSelectionCat3D(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_MOUSE_LOOK), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        listMk.addChild(new GuiElementIntSelectionCat3D(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_MOUSE_SENSITIVITY), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        listMk.addChild(new GuiElementIntSelectionCat3D(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_TURN_SPEED), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        ControlsMap controlsMap = configurationSettings.getControlsMap();
        for (ControlAction action : ControlAction.values()) {
            if (action == ControlAction.NONE) {
                continue;
            }
            listMk.addChild(new GuiElementBindKeyCat3D(
                    playerInput, buttonWidth, buttonHeight, controlsMap, action, 84,
                    renderableText, renderableTiles, flashSupplier));
        }
        guiPageMouseAndKeyboard.addChild(listMk, 76, 62, 0);

        // Game controller menu
        GuiPage guiPageGc = new GuiPage(playerInput);
        guiPageGc.setId(PAGE_CUSTOMIZE_GAME_CONTROLLER_ID);
        GuiPageFrameCat3D pageFrameGc = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.GAME_CONTROLLER, renderableText);
        pageFrameGc.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageGc.addChild(pageFrameGc);
        GuiElementListCat3D listGc = new GuiElementListCat3D(
                playerInput, 8, 150, buttonHeight, null, BROWSE_MENU_SOUND);
        listGc.addChild(new GuiElementIntSelectionCat3D(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_TURN_SPEED), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        for (ControlAction action : ControlAction.values()) {
            if (action == ControlAction.NONE) {
                continue;
            }
            listGc.addChild(new GuiElementBindGameControllerCat3D(
                    playerInput, buttonWidth, buttonHeight, controlsMap, action, 84,
                    renderableText, renderableTiles, flashSupplier));
        }
        guiPageGc.addChild(listGc, 76, 62, 0);

        // Gameplay menu
        GuiPage guiPageGameplay = new GuiPage(playerInput);
        guiPageGameplay.setId(PAGE_GAMEPLAY_ID);
        GuiPageFrameCat3D pageFrameGameplay = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.GAMEPLAY, renderableText);
        pageFrameGameplay.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageGameplay.addChild(pageFrameGameplay);
        GuiElementListCat3D listGameplay = new GuiElementListCat3D(
                playerInput, 8, buttonWidth, buttonHeight, null, BROWSE_MENU_SOUND);
        listGameplay.addChild(new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_ALWAYS_RUN), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        listGameplay.addChild(new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_AUTO_FIRE), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        listGameplay.addChild(new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MANA_BAR), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        listGameplay.addChild(new GuiElementBoolSelectionCat3D(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_STICKY_WALLS), 84, buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier));
        guiPageGameplay.addChild(listGameplay, 76, 62, 0);

        // Restore game menu
        GuiPage guiPageLoadGame = new GuiPage(playerInput);
        guiPageLoadGame.setId(PAGE_RESTORE_GAME_ID);
        GuiPageFrameCat3D pageFrameLoadGame = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.LOAD_GAME, renderableText);
        pageFrameLoadGame.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageLoadGame.addChild(pageFrameLoadGame);

        GuiElementListCat3D listRestoreGame = new GuiElementListCat3D(
                playerInput, 6, 150, 11, null, BROWSE_MENU_SOUND);
        listRestoreGame.setId(RESTORE_GAME_LIST_ID);
        for (int i = 0; i < savedGames.size(); i++) {
            listRestoreGame.addChild(new GuiElementSaveSlotStaticCat3D(playerInput, savedGames.get(i), 150, 11,
                    new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, i), renderableText, flashSupplier));
        }
        List<SavedGameInDosFormat> dosSaves = savedGamesInDosFormat.getSavedGameInDosFormat();
        for (int i = 0; i < dosSaves.size(); i++) {
            String dosName = dosSaves.get(i).getName() + " [DOS]";
            listRestoreGame.addChild(new GuiElementSaveSlotStaticCat3D(playerInput, dosName, 150, 11,
                    new GuiEvent(GuiEvent.GUI_ACTION_LOAD_DOS_GAME, i), renderableText, flashSupplier));
        }
        guiPageLoadGame.addChild(listRestoreGame, 80, 60, 0);

        // Save game menu
        GuiPage guiPageSaveGame = new GuiPage(playerInput);
        guiPageSaveGame.setId(PAGE_SAVE_GAME_ID);
        GuiPageFrameCat3D pageFrameSaveGame = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.SAVE_GAME, renderableText);
        pageFrameSaveGame.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageSaveGame.addChild(pageFrameSaveGame);

        GuiElementListCat3D listSaveGame = new GuiElementListCat3D(
                playerInput, 6, 150, 11, null, BROWSE_MENU_SOUND);
        listSaveGame.setId(SAVE_GAME_LIST_ID);
        listSaveGame.addChild(new GuiElementSaveSlotEditableCat3D(
                playerInput, 150, 11, newSaveGameNameBuilder, "<< new saved game >>", 20,
                renderableText, new GuiEvent(GuiEvent.GUI_ACTION_SAVE_GAME, -1), flashSupplier, pageFrameSaveGame));
        for (int i = 0; i < savedGames.size(); i++) {
            listSaveGame.addChild(new GuiElementSaveSlotStaticCat3D(playerInput, savedGames.get(i), 150, 11,
                    new GuiEvent(GuiEvent.GUI_ACTION_SAVE_GAME, i), renderableText, flashSupplier));
        }
        guiPageSaveGame.addChild(listSaveGame, 80, 60, 0);

        // Sound menu
        GuiPage guiPageSound = new GuiPage(playerInput);
        guiPageSound.setId(PAGE_SOUND_ID);
        GuiPageFrameCat3D pageFrameSound = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.SOUND, renderableText);
        pageFrameSound.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageSound.addChild(pageFrameSound);
        guiPageSound.addChild(new GuiElementEnumSelectionCat3DRadio(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SOUND_MODE),
                buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier, ENUM_NAMES_SOUND), 88, 62, 0);

        // Music menu
        GuiPage guiPageMusic = new GuiPage(playerInput);
        guiPageMusic.setId(PAGE_MUSIC_ID);
        GuiPageFrameCat3D pageFrameMusic = new GuiPageFrameCat3D(
                playerInput, egaGraph, GuiPageFrameCat3D.MenuHeader.MUSIC, renderableText);
        pageFrameMusic.setInstructions(firstInstruction, secondInstruction, thirdInstruction);
        guiPageMusic.addChild(pageFrameMusic);
        guiPageMusic.addChild(new GuiElementEnumSelectionCat3DRadio(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_MUSIC_MODE),
                buttonWidth, buttonHeight, renderableText, renderableTiles, flashSupplier, ENUM_NAMES_MUSIC), 88, 62, 0);

        // High scores
        GuiPage guiPageHighScores = new GuiPage(playerInput);
        guiPageHighScores.setId(PAGE_HIGH_SCORES_ID);
        guiPageHighScores.addChild(new GuiElementHighScores(playerInput, highScores, () -> timeStamp));

        // Skull 'n' Bones minigame
        SkullNBones skullNBones = new SkullNBones(playerInput, audioPlayer, egaGraph, () -> timeStamp, renderableText);
        skullNBones.setId(PAGE_SKULL_N_BONES_ID);

        guiMenu.addChild(guiPageMain);
        guiMenu.addChild(guiPageOptions);
        guiMenu.addChild(guiPageNewGame);
        guiMenu.addChild(guiPageVideo);
        guiMenu.addChild(guiPageMouseAndKeyboard);
        guiMenu.addChild(guiPageGc);
        guiMenu.addChild(guiPageSound);
        guiMenu.addChild(guiPageMusic);
        guiMenu.addChild(guiPageGameplay);
        guiMenu.addChild(guiPageLoadGame);
        guiMenu.addChild(guiPageSaveGame);
        guiMenu.addChild(guiPageHighScores);
        guiMenu.addChild(skullNBones);

        guiMenu.setEnabled(gameControllerDetected, SELECT_GAME_CONTROLLER_ID);
        if (renderer != null) {
            guiMenu.setEnabled(renderer.isVSyncSupported(), SELECT_VSYNC_ID);
            guiMenu.setEnabled(renderer.isOriginalScreenResolutionSupported(), SELECT_SCREEN_RESOLUTION_ID);
            boolean rtSupported = renderer.isRayTracingSupported();
            guiMenu.setEnabled(rtSupported, SELECT_RAY_TRACING_ID);
            guiMenu.setEnabled(rtSupported, SELECT_PATH_TRACING_ID);
            guiMenu.setEnabled(rtSupported, SELECT_RT_REFLECTIONS_ID);
            guiMenu.setEnabled(rtSupported, SELECT_SURFACE_RELIEF_ID);
            guiMenu.setEnabled(rtSupported, SELECT_VOLUMETRIC_FOG_ID);
            guiMenu.setEnabled(rtSupported, SELECT_RT_DENOISING_ID);
        }
    }

    @Override
    public boolean isActive() {
        return menuActive;
    }

    @Override
    public void setActive(boolean active) {
        this.menuActive = active;
        if (!active) {
            guiMenu.open(PAGE_MAIN_ID);
        }
    }

    @Override
    public MenuCommand processInput(PlayerInput playerInput) {
        MenuCommand command = MenuCommand.NONE;
        KeyCode keyCode = playerInput.getFirstKeyPressed();
        int mouseButton = playerInput.getFirstMouseButtonPressed();
        GamepadButton gamepadButton = playerInput.getFirstGameControllerButtonPressed();

        if (askForOverwrite) {
            if (repliedWithYes(keyCode, mouseButton, gamepadButton)) {
                askForOverwrite = false;
                command = MenuCommand.SAVE_GAME;
            } else if (repliedWithNo(keyCode, mouseButton, gamepadButton)) {
                askForOverwrite = false;
            }
        } else if (askForReset) {
            if (repliedWithYes(keyCode, mouseButton, gamepadButton)) {
                configurationSettings.resetToDefaults();
                askForReset = false;
            } else if (repliedWithNo(keyCode, mouseButton, gamepadButton)) {
                askForReset = false;
            }
        } else if (askForResetClassic) {
            if (repliedWithYes(keyCode, mouseButton, gamepadButton)) {
                configurationSettings.resetToClassic();
                askForResetClassic = false;
            } else if (repliedWithNo(keyCode, mouseButton, gamepadButton)) {
                askForResetClassic = false;
            }
        } else if (askForQuit) {
            if (repliedWithYes(keyCode, mouseButton, gamepadButton)) {
                command = MenuCommand.EXIT_GAME;
                askForQuit = false;
            } else if (repliedWithNo(keyCode, mouseButton, gamepadButton)) {
                askForQuit = false;
            }
        } else if (askForEndGame) {
            if (repliedWithYes(keyCode, mouseButton, gamepadButton)) {
                askForEndGame = false;
                command = switch (askForEndGameGuiAction) {
                    case GuiEvent.GUI_ACTION_NEW_GAME_EASY -> MenuCommand.START_NEW_GAME_EASY;
                    case GuiEvent.GUI_ACTION_NEW_GAME_NORMAL -> MenuCommand.START_NEW_GAME_NORMAL;
                    case GuiEvent.GUI_ACTION_NEW_GAME_HARD -> MenuCommand.START_NEW_GAME_HARD;
                    case GuiEvent.GUI_ACTION_LOAD_GAME -> MenuCommand.LOAD_GAME;
                    case GuiEvent.GUI_ACTION_LOAD_DOS_GAME -> MenuCommand.LOAD_DOS_GAME;
                    default -> MenuCommand.END_GAME;
                };
            } else if (repliedWithNo(keyCode, mouseButton, gamepadButton)) {
                askForEndGame = false;
            }
        } else {
            GuiEvent guiEvent = guiMenu.processInput();
            switch (guiEvent.guiAction) {
                case GuiEvent.GUI_ACTION_CLOSE -> command = MenuCommand.CLOSE_MENU;
                case GuiEvent.GUI_ACTION_END_GAME -> {
                    askForEndGame = true;
                    askForEndGameGuiAction = GuiEvent.GUI_ACTION_END_GAME;
                }
                case GuiEvent.GUI_ACTION_HIGH_SCORE_FINISHED -> command = MenuCommand.END_GAME;
                case GuiEvent.GUI_ACTION_QUIT -> askForQuit = true;
                case GuiEvent.GUI_ACTION_SAVE_GAME -> {
                    selectedSaveGameName = (guiEvent.guiParameter == -1)
                            ? newSaveGameNameBuilder.toString()
                            : savedGames.get(guiEvent.guiParameter);
                    if (isNewSaveGameNameAlreadyInUse()) {
                        askForOverwrite = true;
                    } else if (!selectedSaveGameName.isEmpty()) {
                        command = MenuCommand.SAVE_GAME;
                    }
                }
                case GuiEvent.GUI_ACTION_LOAD_GAME -> {
                    selectedSaveGameName = savedGames.get(guiEvent.guiParameter);
                    if (saveGameEnabled) {
                        askForOverwrite = false;
                        askForEndGame = true;
                        askForEndGameGuiAction = guiEvent.guiAction;
                    } else {
                        command = MenuCommand.LOAD_GAME;
                    }
                }
                case GuiEvent.GUI_ACTION_LOAD_DOS_GAME -> {
                    selectedSaveGameName = savedGamesInDosFormat.getSavedGameInDosFormat()
                            .get(guiEvent.guiParameter).getName();
                    if (saveGameEnabled) {
                        askForOverwrite = false;
                        askForEndGame = true;
                        askForEndGameGuiAction = guiEvent.guiAction;
                    } else {
                        command = MenuCommand.LOAD_DOS_GAME;
                    }
                }
                case GuiEvent.GUI_ACTION_NEW_GAME_EASY,
                        GuiEvent.GUI_ACTION_NEW_GAME_NORMAL,
                        GuiEvent.GUI_ACTION_NEW_GAME_HARD -> {
                    if (saveGameEnabled) {
                        askForEndGame = true;
                        askForEndGameGuiAction = guiEvent.guiAction;
                    } else {
                        command = (guiEvent.guiAction == GuiEvent.GUI_ACTION_NEW_GAME_EASY)
                                ? MenuCommand.START_NEW_GAME_EASY
                                : (guiEvent.guiAction == GuiEvent.GUI_ACTION_NEW_GAME_NORMAL)
                                ? MenuCommand.START_NEW_GAME_NORMAL
                                : MenuCommand.START_NEW_GAME_HARD;
                    }
                }
                case GuiEvent.GUI_ACTION_RESET_TO_DEFAULTS -> askForReset = true;
                case GuiEvent.GUI_ACTION_RESET_TO_CLASSIC -> askForResetClassic = true;
                case GuiEvent.GUI_ACTION_PLAY_SOUND -> audioPlayer.play(guiEvent.guiParameter);
                default -> {
                }
            }
        }
        return command;
    }

    private static void drawConfirmationDialog(
            IRenderer renderer, EgaGraph egaGraph, int width, String message1, String message2, String message3) {
        int offsetX = 154 - (width / 2);
        RenderableText rt = new RenderableText(egaGraph.getFont(4));
        renderer.render2DPicture(egaGraph.getMaskedPicture(EgaGraphCatacomb3D.CP_MENUMASKPICM), 74, 48);
        renderer.render2DBar(offsetX + 1, 81, width - 2, 36, EgaColor.EGA_BLACK);
        renderer.render2DBar(offsetX, 80, width, 1, EgaColor.EGA_RED);
        renderer.render2DBar(offsetX, 117, width, 1, EgaColor.EGA_RED);
        renderer.render2DBar(offsetX, 81, 1, 36, EgaColor.EGA_RED);
        renderer.render2DBar(offsetX + width - 1, 81, 1, 36, EgaColor.EGA_RED);

        rt.centered(message1, EgaColor.EGA_BRIGHT_RED, 154, 89);
        renderer.render2DBar(offsetX + 4, 102, width - 8, 1, EgaColor.EGA_RED);
        rt.centered(message2, EgaColor.EGA_RED, 154, 104);
        rt.centered(message3, EgaColor.EGA_RED, 154, 111);
        renderer.renderText(rt);
    }

    private static void drawCenteredTiledWindow(IRenderer renderer, EgaGraph egaGraph, int width, int height) {
        int x = (40 - width) / 2;
        int y = (25 - height) / 2;
        renderer.render2DBar(x * 8, y * 8, width * 8, height * 8, EgaColor.EGA_BRIGHT_WHITE);
        RenderableTiles tiles = new RenderableTiles(egaGraph.getTilesSize8Masked());
        tiles.drawWindow(x, y, width, height);
        renderer.renderTiles(tiles);
    }

    @Override
    public void draw(IRenderer renderer, EgaGraph egaGraph, int menuCursorPic, long timeStamp) {
        this.timeStamp = timeStamp;
        this.flashIcon = ((timeStamp / 300L) % 2L) == 0L;

        if (menuActivatedTimestamp == 0L) {
            menuActivatedTimestamp = timeStamp;
        }
        if (!savingPopupName.isEmpty() && savingPopupTimestamp + 1000L < timeStamp) {
            savingPopupName = "";
        }

        long loadingDuration = 500L;
        if (timeStamp < menuActivatedTimestamp + loadingDuration) {
            drawCenteredTiledWindow(renderer, egaGraph, 20, 8);
            RenderableText rt = new RenderableText(egaGraph.getFont(3));
            rt.centered("Loading", EgaColor.EGA_BLACK, 160, 65);
            rt.centered("Control Panel", EgaColor.EGA_BRIGHT_RED, 160, 75);
            renderer.renderText(rt);

            int thx = 88;
            int thy = 96;
            RenderableTiles tiles = new RenderableTiles(egaGraph.getTilesSize8());
            tiles.drawDialog(thx, thy, 18);
            renderer.renderTiles(tiles);

            int progress = (int) (((timeStamp - menuActivatedTimestamp) * 136L) / loadingDuration);
            renderer.render2DBar(thx + 4, thy + 5, progress, 14, EgaColor.EGA_BRIGHT_YELLOW);
            return;
        }

        renderer.render2DPicture(egaGraph.getPicture(EgaGraphCatacomb3D.CP_MENUSCREENPIC), 0, 0);
        renderableText.reset();
        renderableTextDefaultFont.reset();
        renderableTiles.reset();
        guiMenu.draw(renderer);
        renderer.renderTiles(renderableTiles);
        renderer.renderText(renderableText);
        renderer.renderText(renderableTextDefaultFont);

        String acceptButton = gameControllerDetected ? "(A)" : "Y";
        String backOutButton = gameControllerDetected ? "(B)" : "ESC";

        if (askForOverwrite) {
            drawConfirmationDialog(renderer, egaGraph, 142,
                    "OVERWRITE '" + selectedSaveGameName + "'?",
                    "PRESS " + acceptButton + " TO OVERWRITE", backOutButton + " TO BACK OUT");
        } else if (askForEndGame) {
            if (askForEndGameGuiAction == GuiEvent.GUI_ACTION_END_GAME) {
                drawConfirmationDialog(renderer, egaGraph, 142,
                        "REALLY END CURRENT GAME?",
                        "PRESS " + acceptButton + " TO END IT", backOutButton + " TO BACK OUT");
            } else if (askForEndGameGuiAction == GuiEvent.GUI_ACTION_LOAD_GAME
                    || askForEndGameGuiAction == GuiEvent.GUI_ACTION_LOAD_DOS_GAME) {
                drawConfirmationDialog(renderer, egaGraph, 142,
                        "YOU'RE IN A GAME",
                        "PRESS " + acceptButton + " TO LOAD GAME", backOutButton + " TO BACK OUT");
            } else {
                drawConfirmationDialog(renderer, egaGraph, 142,
                        "YOU'RE IN A GAME",
                        "PRESS " + acceptButton + " FOR NEW GAME", backOutButton + " TO BACK OUT");
            }
        } else if (askForQuit) {
            drawConfirmationDialog(renderer, egaGraph, 90,
                    "REALLY QUIT?",
                    "PRESS " + acceptButton + " TO QUIT", backOutButton + " TO BACK OUT");
        } else if (askForReset) {
            drawConfirmationDialog(renderer, egaGraph, 120,
                    "RESET TO DEFAULTS?",
                    "PRESS " + acceptButton + " TO CONFIRM", backOutButton + " TO BACK OUT");
        } else if (askForResetClassic) {
            drawConfirmationDialog(renderer, egaGraph, 120,
                    "RESET TO CLASSIC LOOK?",
                    "PRESS " + acceptButton + " TO CONFIRM", backOutButton + " TO BACK OUT");
        }

        if (!savingPopupName.isEmpty()) {
            RenderableText rt = new RenderableText(egaGraph.getFont(4));
            String nameToDisplay = "'" + savingPopupName + "'";
            int widthNeeded = rt.getWidthInPixels(savingPopupName) + 18;
            int width = Math.max(80, widthNeeded);
            int height = 18;
            int offsetX = 154 - (width / 2);
            int offsetY = 88;
            renderer.render2DPicture(egaGraph.getMaskedPicture(EgaGraphCatacomb3D.CP_MENUMASKPICM), 74, 48);
            renderer.render2DBar(offsetX + 1, offsetY + 1, width - 2, height - 2, EgaColor.EGA_BLACK);
            renderer.render2DBar(offsetX, offsetY, width, 1, EgaColor.EGA_RED);
            renderer.render2DBar(offsetX, offsetY + height - 1, width, 1, EgaColor.EGA_RED);
            renderer.render2DBar(offsetX, offsetY + 1, 1, height - 1, EgaColor.EGA_RED);
            renderer.render2DBar(offsetX + width - 1, offsetY + 1, 1, height - 1, EgaColor.EGA_RED);
            rt.centered("Saving", EgaColor.EGA_BRIGHT_RED, 154, offsetY + 3);
            rt.centered(nameToDisplay, EgaColor.EGA_BRIGHT_RED, 154, offsetY + 11);
            renderer.renderText(rt);
        }
    }

    @Override
    public void setSaveGameEnabled(boolean enabled) {
        this.saveGameEnabled = enabled;
        guiMenu.setEnabled(enabled, GO_TO_SAVE_GAME_ID);
        guiMenu.setEnabled(enabled, END_GAME_ID);
        returnToGameButton.setLabel(enabled ? "RETURN TO GAME" : "RETURN TO DEMO");
    }

    @Override
    public String getNewSaveGameName() {
        return selectedSaveGameName;
    }

    @Override
    public void addNewSavedGame(PlayerInput playerInput, String name) {
        int index = savedGames.size() - 1;
        guiMenu.addChild(new GuiElementSaveSlotStaticCat3D(playerInput, name, 150, 8,
                new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, index), renderableText, flashSupplier),
                0, 0, RESTORE_GAME_LIST_ID);
        guiMenu.addChild(new GuiElementSaveSlotStaticCat3D(playerInput, name, 150, 8,
                new GuiEvent(GuiEvent.GUI_ACTION_SAVE_GAME, index), renderableText, flashSupplier),
                0, 0, SAVE_GAME_LIST_ID);
    }

    @Override
    public void openRestoreGameMenu() {
        menuActive = true;
        guiMenu.open(PAGE_RESTORE_GAME_ID);
    }

    @Override
    public void openSaveGameMenu() {
        menuActive = true;
        guiMenu.open(PAGE_SAVE_GAME_ID);
    }

    @Override
    public void openSoundMenu() {
        menuActive = true;
        guiMenu.open(PAGE_SOUND_ID);
    }

    @Override
    public void openDemo() {
    }

    @Override
    public void checkHighScore(int level, long score) {
        guiMenu.open(PAGE_HIGH_SCORES_ID);
        highScores.tryToAddNewScore(score, level + 1);
    }

    @Override
    public void showSavingPopup(String name, long timeStamp) {
        this.savingPopupName = name;
        this.savingPopupTimestamp = timeStamp;
    }

    private boolean isNewSaveGameNameAlreadyInUse() {
        return savedGames.contains(selectedSaveGameName);
    }

    private static boolean repliedWithYes(KeyCode keyCode, int mouseButton, GamepadButton gamepadButton) {
        return keyCode == KeyCode.Y
                || keyCode == KeyCode.RETURN
                || keyCode == KeyCode.KP_ENTER
                || mouseButton == MouseButton.LEFT
                || gamepadButton == GamepadButton.SOUTH;
    }

    private static boolean repliedWithNo(KeyCode keyCode, int mouseButton, GamepadButton gamepadButton) {
        return keyCode == KeyCode.N
                || keyCode == KeyCode.ESCAPE
                || mouseButton == MouseButton.RIGHT
                || gamepadButton == GamepadButton.EAST;
    }
}
