package org.catajomb.engine;

import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

import java.nio.file.Path;
import java.util.List;

/**
 * Full modern CatacombGL in-game/main menu supporting options, keybindings, saves, and catalog.
 */
public class ExtraMenu implements IMenu {
    private static final int BROWSE_MENU_SOUND = 0;

    private static final int LOAD_GAME_LIST_ID = 1;
    private static final int SAVE_GAME_LIST_ID = 2;
    private static final int PAGE_MAIN_ID = 3;
    private static final int PAGE_OPTIONS_ID = 4;
    private static final int PAGE_CUSTOMIZE_MOUSE_AND_KEYBOARD_ID = 5;
    private static final int PAGE_CUSTOMIZE_GAME_CONTROLLER_ID = 6;
    private static final int PAGE_VIDEO_OPTIONS_ID = 7;
    private static final int PAGE_SOUND_OPTIONS_ID = 8;
    private static final int PAGE_GAMEPLAY_OPTIONS_ID = 9;
    private static final int PAGE_LOAD_GAME_ID = 10;
    private static final int PAGE_SAVE_GAME_ID = 11;
    private static final int PAGE_CATALOG_ID = 12;
    private static final int GO_TO_SAVE_GAME_ID = 13;
    private static final int SELECT_VSYNC_ID = 14;
    private static final int SELECT_SCREEN_RESOLUTION_ID = 15;
    private static final int SELECT_GAME_CONTROLLER_ID = 16;
    private static final int SELECT_RAY_TRACING_ID = 17;
    private static final int SELECT_RT_REFLECTIONS_ID = 18;
    private static final int SELECT_SURFACE_RELIEF_ID = 19;
    private static final int SELECT_VOLUMETRIC_FOG_ID = 20;
    private static final int SELECT_PATH_TRACING_ID = 21;
    private static final int SELECT_RT_DENOISING_ID = 22;

    private boolean menuActive = false;
    private final ConfigurationSettings configurationSettings;
    private final AudioPlayer audioPlayer;
    private final List<String> savedGames;
    private final StringBuilder newSaveGameNameBuilder = new StringBuilder();
    private String selectedSaveGameName = "";
    private boolean askForOverwrite = false;
    private boolean askForReset = false;
    private boolean askForResetClassic = false;
    private long savingPopupTimestamp = 0L;
    private String savingPopupName = "";
    private final GuiMenu guiMenu;
    private final RenderableText renderableText;
    private final RenderableText renderableTextDefaultFont;
    private final SavedGamesInDosFormat savedGamesInDosFormat;

    public ExtraMenu(
            ConfigurationSettings configurationSettings,
            AudioPlayer audioPlayer,
            PlayerInput playerInput,
            EgaGraph egaGraph,
            int menuCursorPic,
            List<String> savedGames,
            IRenderer renderer,
            IGame.CatalogInfo catalogInfo,
            Path gameFolder,
            SavedGamesInDosFormat savedGamesInDosFormat) {
        this.configurationSettings = configurationSettings;
        this.audioPlayer = audioPlayer;
        this.savedGames = savedGames;
        this.guiMenu = new GuiMenu(playerInput);
        this.renderableText = new RenderableText(egaGraph.getFont(3));
        this.renderableTextDefaultFont = new RenderableText(egaGraph.getDefaultFont(10));
        this.savedGamesInDosFormat = savedGamesInDosFormat;

        int buttonWidth = 200;
        int buttonHeight = 10;
        Picture cursorPic = egaGraph.getPicture(menuCursorPic);

        // Main menu
        GuiPage pageMain = new GuiPage(playerInput);
        pageMain.setId(PAGE_MAIN_ID);
        GuiElementList listMain = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listMain.addChild(new GuiElementButton(playerInput, "New Game", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NEW_GAME, 0), renderableText));
        listMain.addChild(new GuiElementButton(playerInput, "Load Game", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_LOAD_GAME_ID), renderableText));
        GuiElementButton goToSaveGameButton = new GuiElementButton(playerInput, "Save Game", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_SAVE_GAME_ID), renderableText);
        goToSaveGameButton.setId(GO_TO_SAVE_GAME_ID);
        listMain.addChild(goToSaveGameButton);
        listMain.addChild(new GuiElementButton(playerInput, "Options", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_OPTIONS_ID), renderableText));
        GuiElementButton catalogButton = new GuiElementButton(playerInput, catalogInfo.label(), buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_CATALOG_ID), renderableText);
        catalogButton.setEnabled(!catalogInfo.filenames().isEmpty());
        listMain.addChild(catalogButton);
        listMain.addChild(new GuiElementButton(playerInput, "Quit", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_QUIT, 0), renderableText));
        pageMain.addChild(listMain, 120, 30, 0);
        pageMain.addChild(new GuiElementStaticText(playerInput, "Main Menu",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Options menu
        GuiPage pageOptions = new GuiPage(playerInput);
        pageOptions.setId(PAGE_OPTIONS_ID);
        GuiElementList listOptions = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listOptions.addChild(new GuiElementButton(playerInput, "Mouse & Keyboard", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_CUSTOMIZE_MOUSE_AND_KEYBOARD_ID), renderableText));
        GuiElementButton goToControllerButton = new GuiElementButton(playerInput, "Game Controller", buttonWidth,
                buttonHeight, new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_CUSTOMIZE_GAME_CONTROLLER_ID), renderableText);
        goToControllerButton.setId(SELECT_GAME_CONTROLLER_ID);
        listOptions.addChild(goToControllerButton);
        listOptions.addChild(new GuiElementButton(playerInput, "Video", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_VIDEO_OPTIONS_ID), renderableText));
        listOptions.addChild(new GuiElementButton(playerInput, "Sound", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_SOUND_OPTIONS_ID), renderableText));
        listOptions.addChild(new GuiElementButton(playerInput, "Gameplay", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_NAVIGATE_TO, PAGE_GAMEPLAY_OPTIONS_ID), renderableText));
        listOptions.addChild(new GuiElementButton(playerInput, "Reset To Defaults", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_RESET_TO_DEFAULTS, 0), renderableText));
        listOptions.addChild(new GuiElementButton(playerInput, "Reset To Classic Look", buttonWidth, buttonHeight,
                new GuiEvent(GuiEvent.GUI_ACTION_RESET_TO_CLASSIC, 0), renderableText));
        pageOptions.addChild(listOptions, 120, 30, 0);
        pageOptions.addChild(new GuiElementStaticText(playerInput, "Options",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Video menu
        GuiPage pageVideo = new GuiPage(playerInput);
        pageVideo.setId(PAGE_VIDEO_OPTIONS_ID);
        GuiElementList listVideo = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_MODE),
                132, buttonWidth, buttonHeight, renderableText));
        GuiElementEnumSelection screenResolutionSel = new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_RESOLUTION),
                132, buttonWidth, buttonHeight, renderableText);
        screenResolutionSel.setId(SELECT_SCREEN_RESOLUTION_ID);
        listVideo.addChild(screenResolutionSel);
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_ASPECT_RATIO),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementIntSelection(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_FOV),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_FILTER),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_UPSCALE),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_DEPTH_SHADING),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING),
                132, buttonWidth, buttonHeight, renderableText));
        GuiElementBoolSelection rayTracingSel = new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_RAY_TRACING),
                132, buttonWidth, buttonHeight, renderableText);
        rayTracingSel.setId(SELECT_RAY_TRACING_ID);
        listVideo.addChild(rayTracingSel);
        GuiElementBoolSelection pathTracingSel = new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_PATH_TRACING),
                132, buttonWidth, buttonHeight, renderableText);
        pathTracingSel.setId(SELECT_PATH_TRACING_ID);
        listVideo.addChild(pathTracingSel);
        GuiElementBoolSelection rtReflectionsSel = new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_RT_REFLECTIONS),
                132, buttonWidth, buttonHeight, renderableText);
        rtReflectionsSel.setId(SELECT_RT_REFLECTIONS_ID);
        listVideo.addChild(rtReflectionsSel);
        GuiElementBoolSelection surfaceReliefSel = new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_SURFACE_RELIEF),
                132, buttonWidth, buttonHeight, renderableText);
        surfaceReliefSel.setId(SELECT_SURFACE_RELIEF_ID);
        listVideo.addChild(surfaceReliefSel);
        GuiElementBoolSelection volumetricFogSel = new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG),
                132, buttonWidth, buttonHeight, renderableText);
        volumetricFogSel.setId(SELECT_VOLUMETRIC_FOG_ID);
        listVideo.addChild(volumetricFogSel);
        GuiElementEnumSelection rtDenoisingSel = new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING),
                132, buttonWidth, buttonHeight, renderableText);
        rtDenoisingSel.setId(SELECT_RT_DENOISING_ID);
        listVideo.addChild(rtDenoisingSel);
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_STATUS_BAR_SIZE),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SHOW_FPS_MODE),
                132, buttonWidth, buttonHeight, renderableText));
        GuiElementBoolSelection vSyncSel = new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_VSYNC),
                132, buttonWidth, buttonHeight, renderableText);
        vSyncSel.setId(SELECT_VSYNC_ID);
        listVideo.addChild(vSyncSel);
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE),
                132, buttonWidth, buttonHeight, renderableText));
        listVideo.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_CAMERA_POSITION),
                132, buttonWidth, buttonHeight, renderableText));
        pageVideo.addChild(listVideo, 60, 30, 0);
        pageVideo.addChild(new GuiElementStaticText(playerInput, "Video Menu",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Mouse & Keyboard menu
        GuiPage pageMouseAndKeyboard = new GuiPage(playerInput);
        pageMouseAndKeyboard.setId(PAGE_CUSTOMIZE_MOUSE_AND_KEYBOARD_ID);
        GuiElementList listMouseAndKeyboard = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        ControlsMap controlsMap = configurationSettings.getControlsMap();
        for (ControlAction action : ControlAction.values()) {
            if (action != ControlAction.NONE) {
                listMouseAndKeyboard.addChild(new GuiElementBindKey(playerInput, buttonWidth, buttonHeight,
                        controlsMap, action, 95, renderableTextDefaultFont));
            }
        }
        listMouseAndKeyboard.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MOUSE_LOOK),
                95, buttonWidth, buttonHeight, renderableText));
        listMouseAndKeyboard.addChild(new GuiElementIntSelection(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_MOUSE_SENSITIVITY),
                95, buttonWidth, buttonHeight, renderableText));
        listMouseAndKeyboard.addChild(new GuiElementIntSelection(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_TURN_SPEED),
                95, buttonWidth, buttonHeight, renderableText));
        pageMouseAndKeyboard.addChild(listMouseAndKeyboard, 60, 30, 0);
        pageMouseAndKeyboard.addChild(new GuiElementStaticText(playerInput, "Mouse & Keyboard Setup",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Game Controller menu
        GuiPage pageGameController = new GuiPage(playerInput);
        pageGameController.setId(PAGE_CUSTOMIZE_GAME_CONTROLLER_ID);
        GuiElementList listGameController = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        for (ControlAction action : ControlAction.values()) {
            if (action != ControlAction.NONE) {
                listGameController.addChild(new GuiElementBindGameController(playerInput, buttonWidth, buttonHeight,
                        controlsMap, action, 95, renderableTextDefaultFont));
            }
        }
        listGameController.addChild(new GuiElementIntSelection(playerInput,
                configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY),
                95, buttonWidth, buttonHeight, renderableText));
        pageGameController.addChild(listGameController, 60, 30, 0);
        pageGameController.addChild(new GuiElementStaticText(playerInput, "Game Controller Setup",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Gameplay menu
        GuiPage pageGameplay = new GuiPage(playerInput);
        pageGameplay.setId(PAGE_GAMEPLAY_OPTIONS_ID);
        GuiElementList listGameplay = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listGameplay.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_ALWAYS_RUN),
                120, buttonWidth, buttonHeight, renderableText));
        listGameplay.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_AUTO_FIRE),
                120, buttonWidth, buttonHeight, renderableText));
        listGameplay.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MANA_BAR),
                120, buttonWidth, buttonHeight, renderableText));
        listGameplay.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_PREVENT_SOFTLOCK),
                120, buttonWidth, buttonHeight, renderableText));
        listGameplay.addChild(new GuiElementBoolSelection(playerInput,
                configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_INSTANT_CHESTS),
                120, buttonWidth, buttonHeight, renderableText));
        pageGameplay.addChild(listGameplay, 60, 30, 0);
        pageGameplay.addChild(new GuiElementStaticText(playerInput, "Gameplay Menu",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Sound menu
        GuiPage pageSound = new GuiPage(playerInput);
        pageSound.setId(PAGE_SOUND_OPTIONS_ID);
        GuiElementList listSound = new GuiElementList(
                playerInput, 8, buttonWidth, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listSound.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SOUND_MODE),
                140, buttonWidth, buttonHeight, renderableText));
        listSound.addChild(new GuiElementEnumSelection(playerInput,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY),
                140, buttonWidth, buttonHeight, renderableText));
        pageSound.addChild(listSound, 60, 30, 0);
        pageSound.addChild(new GuiElementStaticText(playerInput, "Sound Effects Menu",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Load game menu
        GuiPage pageLoadGame = new GuiPage(playerInput);
        pageLoadGame.setId(PAGE_LOAD_GAME_ID);
        GuiElementList listLoadGame = new GuiElementList(
                playerInput, 8, 180, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listLoadGame.setId(LOAD_GAME_LIST_ID);
        for (int i = 0; i < savedGames.size(); i++) {
            listLoadGame.addChild(new GuiElementButton(playerInput, savedGames.get(i), 180, buttonHeight,
                    new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, i), renderableText));
        }
        List<SavedGameInDosFormat> dosSaves = this.savedGamesInDosFormat.getSavedGameInDosFormat();
        for (int i = 0; i < dosSaves.size(); i++) {
            String dosName = dosSaves.get(i).getName() + " [DOS]";
            listLoadGame.addChild(new GuiElementButton(playerInput, dosName, 180, buttonHeight,
                    new GuiEvent(GuiEvent.GUI_ACTION_LOAD_DOS_GAME, i), renderableText));
        }
        pageLoadGame.addChild(listLoadGame, 60, 30, 0);
        pageLoadGame.addChild(new GuiElementStaticText(playerInput, "Load Game",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        // Save game menu
        GuiPage pageSaveGame = new GuiPage(playerInput);
        pageSaveGame.setId(PAGE_SAVE_GAME_ID);
        GuiElementList listSaveGame = new GuiElementList(
                playerInput, 8, 180, buttonHeight, cursorPic, BROWSE_MENU_SOUND);
        listSaveGame.setId(SAVE_GAME_LIST_ID);
        listSaveGame.addChild(new GuiElementEditText(playerInput, 180, buttonHeight,
                newSaveGameNameBuilder, "<< new saved game >>", 20, renderableText,
                new GuiEvent(GuiEvent.GUI_ACTION_SAVE_GAME, -1)));
        for (int i = 0; i < savedGames.size(); i++) {
            listSaveGame.addChild(new GuiElementButton(playerInput, savedGames.get(i), 180, buttonHeight,
                    new GuiEvent(GuiEvent.GUI_ACTION_SAVE_GAME, i), renderableText));
        }
        pageSaveGame.addChild(listSaveGame, 60, 30, 0);
        pageSaveGame.addChild(new GuiElementStaticText(playerInput, "Save Game",
                EgaColor.EGA_BRIGHT_YELLOW, renderableText), 160, 12, 0);

        guiMenu.addChild(pageMain);
        guiMenu.addChild(pageOptions);
        guiMenu.addChild(pageVideo);
        guiMenu.addChild(pageMouseAndKeyboard);
        guiMenu.addChild(pageGameController);
        guiMenu.addChild(pageGameplay);
        guiMenu.addChild(pageSound);
        guiMenu.addChild(pageLoadGame);
        guiMenu.addChild(pageSaveGame);

        if (!catalogInfo.filenames().isEmpty()) {
            GuiCatalog guiCatalog = new GuiCatalog(playerInput, renderer, catalogInfo.filenames(), gameFolder);
            guiCatalog.setId(PAGE_CATALOG_ID);
            guiMenu.addChild(guiCatalog);
        }

        guiMenu.setEnabled(playerInput.isGameControllerDetected(), SELECT_GAME_CONTROLLER_ID);
    }

    @Override
    public boolean isActive() {
        return menuActive;
    }

    @Override
    public void setActive(boolean active) {
        this.menuActive = active;
    }

    @Override
    public MenuCommand processInput(PlayerInput playerInput) {
        MenuCommand command = MenuCommand.NONE;

        KeyCode keyCode = playerInput.getFirstKeyPressed();
        int mouseButtonCode = playerInput.getFirstMouseButtonPressed();
        GamepadButton controllerButton = playerInput.getFirstGameControllerButtonPressed();

        if (askForOverwrite) {
            if (repliedWithYes(keyCode, mouseButtonCode, controllerButton)) {
                askForOverwrite = false;
                command = MenuCommand.SAVE_GAME;
            } else if (repliedWithNo(keyCode, mouseButtonCode, controllerButton)) {
                askForOverwrite = false;
            }
        } else if (askForReset) {
            if (repliedWithYes(keyCode, mouseButtonCode, controllerButton)) {
                configurationSettings.resetToDefaults();
                askForReset = false;
            } else if (repliedWithNo(keyCode, mouseButtonCode, controllerButton)) {
                askForReset = false;
            }
        } else if (askForResetClassic) {
            if (repliedWithYes(keyCode, mouseButtonCode, controllerButton)) {
                configurationSettings.resetToClassic();
                askForResetClassic = false;
            } else if (repliedWithNo(keyCode, mouseButtonCode, controllerButton)) {
                askForResetClassic = false;
            }
        } else {
            GuiEvent event = guiMenu.processInput();
            switch (event.guiAction) {
                case GuiEvent.GUI_ACTION_LOAD_GAME -> {
                    command = MenuCommand.LOAD_GAME;
                    selectedSaveGameName = savedGames.get(event.guiParameter);
                }
                case GuiEvent.GUI_ACTION_LOAD_DOS_GAME -> {
                    command = MenuCommand.LOAD_DOS_GAME;
                    selectedSaveGameName = savedGamesInDosFormat.getSavedGameInDosFormat()
                            .get(event.guiParameter).getName();
                }
                case GuiEvent.GUI_ACTION_SAVE_GAME -> {
                    selectedSaveGameName = (event.guiParameter == -1)
                            ? newSaveGameNameBuilder.toString()
                            : savedGames.get(event.guiParameter);
                    if (isNewSaveGameNameAlreadyInUse()) {
                        askForOverwrite = true;
                    } else if (!selectedSaveGameName.isEmpty()) {
                        command = MenuCommand.SAVE_GAME;
                    }
                }
                case GuiEvent.GUI_ACTION_CLOSE -> command = MenuCommand.CLOSE_MENU;
                case GuiEvent.GUI_ACTION_NEW_GAME -> {
                    command = MenuCommand.START_NEW_GAME;
                    menuActive = false;
                }
                case GuiEvent.GUI_ACTION_QUIT -> command = MenuCommand.EXIT_GAME;
                case GuiEvent.GUI_ACTION_PLAY_SOUND -> audioPlayer.play(event.guiParameter);
                case GuiEvent.GUI_ACTION_RESET_TO_DEFAULTS -> askForReset = true;
                case GuiEvent.GUI_ACTION_RESET_TO_CLASSIC -> askForResetClassic = true;
                default -> {
                }
            }
        }

        return command;
    }

    @Override
    public void draw(IRenderer renderer, EgaGraph egaGraph, int menuCursorPic, long timeStamp) {
        if (!savingPopupName.isEmpty() && savingPopupTimestamp + 1000L < timeStamp) {
            savingPopupName = "";
        }

        if (askForOverwrite) {
            RenderableText rt = new RenderableText(egaGraph.getFont(3));
            rt.centered("Warning!", EgaColor.EGA_BRIGHT_YELLOW, 160, 12);
            rt.centered("Existing stored game", EgaColor.EGA_BRIGHT_YELLOW, 160, 32);
            rt.centered(selectedSaveGameName, EgaColor.EGA_BRIGHT_YELLOW, 160, 42);
            rt.centered("will be overwritten!", EgaColor.EGA_BRIGHT_YELLOW, 160, 52);
            rt.centered("Are you sure?", EgaColor.EGA_BRIGHT_YELLOW, 160, 72);
            rt.centered("Y / N", EgaColor.EGA_BRIGHT_YELLOW, 160, 82);
            renderer.renderText(rt);
            return;
        }

        if (askForReset || askForResetClassic) {
            RenderableText rt = new RenderableText(egaGraph.getFont(3));
            rt.centered(askForReset ? "Reset To Defaults" : "Reset To Classic Look",
                    EgaColor.EGA_BRIGHT_YELLOW, 160, 32);
            rt.centered("Are you sure you want to do this?", EgaColor.EGA_BRIGHT_WHITE, 160, 52);
            rt.centered("Y / N", EgaColor.EGA_BRIGHT_WHITE, 160, 72);
            renderer.renderText(rt);
            return;
        }

        guiMenu.setEnabled(renderer.isVSyncSupported(), SELECT_VSYNC_ID);
        guiMenu.setEnabled(renderer.isOriginalScreenResolutionSupported(), SELECT_SCREEN_RESOLUTION_ID);
        boolean rtSupported = renderer.isRayTracingSupported();
        guiMenu.setEnabled(rtSupported, SELECT_RAY_TRACING_ID);
        guiMenu.setEnabled(rtSupported, SELECT_PATH_TRACING_ID);
        guiMenu.setEnabled(rtSupported, SELECT_RT_REFLECTIONS_ID);
        guiMenu.setEnabled(rtSupported, SELECT_SURFACE_RELIEF_ID);
        guiMenu.setEnabled(rtSupported, SELECT_VOLUMETRIC_FOG_ID);
        guiMenu.setEnabled(rtSupported, SELECT_RT_DENOISING_ID);

        renderableText.reset();
        renderableTextDefaultFont.reset();
        guiMenu.draw(renderer);
        renderer.renderText(renderableText);
        renderer.renderText(renderableTextDefaultFont);

        if (!savingPopupName.isEmpty()) {
            RenderableText rt = new RenderableText(egaGraph.getFont(3));
            String nameToDisplay = "'" + savingPopupName + "'";
            int widthNeeded = rt.getWidthInPixels(savingPopupName) + 18;
            int width = Math.max(80, widthNeeded);
            int height = 26;
            int offsetX = 160 - (width / 2);
            int offsetY = 48;

            renderer.render2DBar(offsetX + 1, offsetY + 1, width - 2, height - 2, EgaColor.EGA_DARK_GRAY);
            renderer.render2DBar(offsetX, offsetY, width, 1, EgaColor.EGA_BRIGHT_CYAN);
            renderer.render2DBar(offsetX, offsetY + height - 1, width, 1, EgaColor.EGA_BRIGHT_CYAN);
            renderer.render2DBar(offsetX, offsetY + 1, 1, height - 1, EgaColor.EGA_BRIGHT_CYAN);
            renderer.render2DBar(offsetX + width - 1, offsetY + 1, 1, height - 1, EgaColor.EGA_BRIGHT_CYAN);
            rt.centered("Saving", EgaColor.EGA_BRIGHT_WHITE, 160, offsetY + 3);
            rt.centered(nameToDisplay, EgaColor.EGA_BRIGHT_WHITE, 160, offsetY + 14);
            renderer.renderText(rt);
        }
    }

    @Override
    public void setSaveGameEnabled(boolean enabled) {
        guiMenu.setEnabled(enabled, GO_TO_SAVE_GAME_ID);
    }

    @Override
    public String getNewSaveGameName() {
        return selectedSaveGameName;
    }

    @Override
    public void addNewSavedGame(PlayerInput playerInput, String name) {
        int idx = savedGames.size() - 1;
        guiMenu.addChild(new GuiElementButton(playerInput, name, 180, 10,
                new GuiEvent(GuiEvent.GUI_ACTION_LOAD_GAME, idx), renderableText), 0, 0, LOAD_GAME_LIST_ID);
        guiMenu.addChild(new GuiElementButton(playerInput, name, 180, 10,
                new GuiEvent(GuiEvent.GUI_ACTION_SAVE_GAME, idx), renderableText), 0, 0, SAVE_GAME_LIST_ID);
    }

    @Override
    public void openRestoreGameMenu() {
        menuActive = true;
        guiMenu.open(PAGE_LOAD_GAME_ID);
    }

    @Override
    public void openSaveGameMenu() {
        menuActive = true;
        guiMenu.open(PAGE_SAVE_GAME_ID);
    }

    @Override
    public void openSoundMenu() {
        menuActive = true;
        guiMenu.open(PAGE_SOUND_OPTIONS_ID);
    }

    @Override
    public void openDemo() {
        menuActive = true;
        guiMenu.open(PAGE_CATALOG_ID);
    }

    @Override
    public void checkHighScore(int level, long score) {
        // Not applicable
    }

    @Override
    public void showSavingPopup(String name, long timeStamp) {
        this.savingPopupName = name;
        this.savingPopupTimestamp = timeStamp;
    }

    private boolean isNewSaveGameNameAlreadyInUse() {
        return savedGames.contains(selectedSaveGameName);
    }

    private static boolean repliedWithYes(KeyCode keyCode, int mouseButtonCode, GamepadButton buttonCode) {
        return keyCode == KeyCode.Y
                || keyCode == KeyCode.RETURN
                || keyCode == KeyCode.KP_ENTER
                || mouseButtonCode == MouseButton.LEFT
                || buttonCode == GamepadButton.SOUTH;
    }

    private static boolean repliedWithNo(KeyCode keyCode, int mouseButtonCode, GamepadButton buttonCode) {
        return keyCode == KeyCode.N
                || keyCode == KeyCode.ESCAPE
                || mouseButtonCode == MouseButton.RIGHT
                || buttonCode == GamepadButton.EAST;
    }
}
