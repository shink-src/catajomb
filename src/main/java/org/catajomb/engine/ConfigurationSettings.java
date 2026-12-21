package org.catajomb.engine;

import org.catajomb.engine.ConsoleVariableEnum.EnumItem;
import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConfigurationSettings {
    public static final int CVAR_ID_DEPTH_SHADING = 0;
    public static final int CVAR_ID_VSYNC = 1;
    public static final int CVAR_ID_MOUSE_LOOK = 2;
    public static final int CVAR_ID_ALWAYS_RUN = 3;
    public static final int CVAR_ID_AUTO_FIRE = 4;
    public static final int CVAR_ID_MANA_BAR = 5;
    public static final int CVAR_ID_PATH_ABYSS_V113 = 10;
    public static final int CVAR_ID_PATH_ABYSS_V124 = 11;
    public static final int CVAR_ID_PATH_ARMAGEDDON_V102 = 12;
    public static final int CVAR_ID_PATH_APOCALYPSE_V101 = 13;
    public static final int CVAR_ID_PATH_CATACOMB3D_V122 = 14;
    public static final int CVAR_ID_PATH_CATACOMB3D_V100 = 15;
    public static final int CVAR_ID_PATH_ABYSS_V112 = 16;
    public static final int CVAR_ID_SCREEN_MODE = 20;
    public static final int CVAR_ID_AUTO_MAP_MODE = 21;
    public static final int CVAR_ID_SHOW_FPS_MODE = 22;
    public static final int CVAR_ID_SCREEN_RESOLUTION = 23;
    public static final int CVAR_ID_SOUND_MODE = 24;
    public static final int CVAR_ID_MUSIC_MODE = 25;
    public static final int CVAR_ID_TEXTURE_FILTER = 26;
    public static final int CVAR_ID_ASPECT_RATIO = 27;
    public static final int CVAR_ID_CAMERA_POSITION = 28;
    public static final int CVAR_ID_WINDOWED_SCREEN_WIDTH = 29;
    public static final int CVAR_ID_WINDOWED_SCREEN_HEIGHT = 30;
    public static final int CVAR_ID_FOV = 40;
    public static final int CVAR_ID_MOUSE_SENSITIVITY = 41;
    public static final int CVAR_ID_TURN_SPEED = 42;
    public static final int CVAR_ID_PREVENT_SOFTLOCK = 43;
    public static final int CVAR_ID_STICKY_WALLS = 44;
    public static final int CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY = 45;
    public static final int CVAR_ID_INSTANT_CHESTS = 46;
    public static final int CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY = 47;
    public static final int CVAR_ID_DYNAMIC_LIGHTING = 48;
    public static final int CVAR_ID_WALL_HEIGHT = 49;
    public static final int CVAR_ID_TEXTURE_UPSCALE = 50;
    public static final int CVAR_ID_STATUS_BAR_SIZE = 51;
    public static final int CVAR_ID_RAY_TRACING = 52;
    public static final int CVAR_ID_RT_REFLECTIONS = 53;
    public static final int CVAR_ID_SURFACE_RELIEF = 54;
    public static final int CVAR_ID_VOLUMETRIC_FOG = 55;
    public static final int CVAR_ID_PATH_TRACING = 56;
    public static final int CVAR_ID_RT_DENOISING = 57;

    public static final int CVAR_ITEM_ID_SCREEN_MODE_WINDOWED = 0;
    public static final int CVAR_ITEM_ID_SCREEN_MODE_FULLSCREEN = 1;
    public static final int CVAR_ITEM_ID_SCREEN_MODE_BORDERLESS_WINDOWED = 2;

    public static final int CVAR_ITEM_ID_AUTO_MAP_ORIGINAL = 0;
    public static final int CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN = 1;
    public static final int CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN_HD = 2;
    public static final int CVAR_ITEM_ID_AUTO_MAP_ISOMETRIC = 3;

    public static final int CVAR_ITEM_ID_SHOW_FPS_OFF = 0;
    public static final int CVAR_ITEM_ID_SHOW_FPS_MINIMAL = 1;
    public static final int CVAR_ITEM_ID_SHOW_FPS_EXTENDED = 2;

    public static final int CVAR_ITEM_ID_SCREEN_RESOLUTION_ORIGINAL = 0;
    public static final int CVAR_ITEM_ID_SCREEN_RESOLUTION_HIGH = 1;

    public static final int CVAR_ITEM_ID_SOUND_MODE_OFF = 0;
    public static final int CVAR_ITEM_ID_SOUND_MODE_PC_SPEAKER = 1;
    public static final int CVAR_ITEM_ID_SOUND_MODE_ADLIB = 2;

    public static final int CVAR_ITEM_ID_MUSIC_MODE_OFF = 0;
    public static final int CVAR_ITEM_ID_MUSIC_MODE_ADLIB = 1;

    public static final int CVAR_ITEM_ID_TEXTURE_FILTER_NEAREST = 0;
    public static final int CVAR_ITEM_ID_TEXTURE_FILTER_LINEAR = 1;

    public static final int CVAR_ITEM_ID_ASPECT_RATIO_ORIGINAL = 0;
    public static final int CVAR_ITEM_ID_ASPECT_RATIO_FIT_TO_WINDOW = 1;

    public static final int CVAR_ITEM_ID_CAMERA_AT_PLAYER = 0;
    public static final int CVAR_ITEM_ID_CAMERA_BEHIND_PLAYER = 1;

    public static final int CVAR_ITEM_ID_WALL_HEIGHT_NORMAL = 0;
    public static final int CVAR_ITEM_ID_WALL_HEIGHT_DOUBLE = 1;

    public static final int CVAR_ITEM_ID_TEXTURE_UPSCALE_OFF = 0;
    public static final int CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE2X = 1;
    public static final int CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE4X = 2;

    public static final int CVAR_ITEM_ID_STATUS_BAR_SIZE_NORMAL = 0;
    public static final int CVAR_ITEM_ID_STATUS_BAR_SIZE_MEDIUM = 1;
    public static final int CVAR_ITEM_ID_STATUS_BAR_SIZE_SMALL = 2;

    public static final int CVAR_ITEM_ID_RT_DENOISING_OFF = 0;
    public static final int CVAR_ITEM_ID_RT_DENOISING_STANDARD = 1;
    public static final int CVAR_ITEM_ID_RT_DENOISING_HIGH = 2;

    public static float getStatusBarScale(int itemIndex) {
        return switch (itemIndex) {
            case CVAR_ITEM_ID_STATUS_BAR_SIZE_MEDIUM -> 0.75f;
            case CVAR_ITEM_ID_STATUS_BAR_SIZE_SMALL -> 0.50f;
            default -> 1.0f;
        };
    }

    private final ControlsMap controlsMap = new ControlsMap();

    private final Map<Integer, ConsoleVariableBool> cvarsBool = new HashMap<>();
    private final Map<Integer, ConsoleVariableString> cvarsString = new HashMap<>();
    private final Map<Integer, ConsoleVariableEnum> cvarsEnum = new HashMap<>();
    private final Map<Integer, ConsoleVariableInt> cvarsInt = new HashMap<>();

    private final ConsoleVariableString dummyCvarString = new ConsoleVariableString("Dummy", "Dummy", "");
    private final ConsoleVariableBool dummyCvarBool = new ConsoleVariableBool("Dummy", "Dummy", false);
    private final ConsoleVariableEnum dummyCvarEnum = new ConsoleVariableEnum("Dummy", "Dummy", List.of(new EnumItem("", "", "")), 0);
    private final ConsoleVariableInt dummyCvarInt = new ConsoleVariableInt("Dummy", "Dummy", 0, 0, 0);

    public ConfigurationSettings() {
        cvarsBool.put(CVAR_ID_DEPTH_SHADING, new ConsoleVariableBool("Depth Shading", "depthshading", true));
        cvarsBool.put(CVAR_ID_DYNAMIC_LIGHTING, new ConsoleVariableBool("Dynamic Lighting", "dynamiclighting", true));
        cvarsBool.put(CVAR_ID_RAY_TRACING, new ConsoleVariableBool("Ray Tracing", "raytracing", false));
        cvarsBool.put(CVAR_ID_PATH_TRACING, new ConsoleVariableBool("Path Tracing", "pathtracing", false));
        cvarsBool.put(CVAR_ID_RT_REFLECTIONS, new ConsoleVariableBool("RT Reflections", "rtreflections", true));
        cvarsBool.put(CVAR_ID_SURFACE_RELIEF, new ConsoleVariableBool("Surface Relief", "surfacerelief", true));
        cvarsBool.put(CVAR_ID_VOLUMETRIC_FOG, new ConsoleVariableBool("Volumetric Fog", "volumetricfog", true));
        cvarsBool.put(CVAR_ID_VSYNC, new ConsoleVariableBool("VSync", "vsync", true));
        cvarsBool.put(CVAR_ID_MOUSE_LOOK, new ConsoleVariableBool("Mouse Look", "mlook", true));
        cvarsBool.put(CVAR_ID_ALWAYS_RUN, new ConsoleVariableBool("Always Run", "alwaysRun", false));
        cvarsBool.put(CVAR_ID_AUTO_FIRE, new ConsoleVariableBool("Auto Fire", "autoFire", false));
        cvarsBool.put(CVAR_ID_MANA_BAR, new ConsoleVariableBool("Mana Bar", "manaBar", false));
        cvarsBool.put(CVAR_ID_PREVENT_SOFTLOCK, new ConsoleVariableBool("Prevent Softlock", "preventSoftlock", true));
        cvarsBool.put(CVAR_ID_STICKY_WALLS, new ConsoleVariableBool("Sticky Walls", "stickyWalls", false));
        cvarsBool.put(CVAR_ID_INSTANT_CHESTS, new ConsoleVariableBool("Instant Chests", "instantChests", false));

        cvarsString.put(CVAR_ID_PATH_ABYSS_V112, new ConsoleVariableString("", "pathabyssv112", ""));
        cvarsString.put(CVAR_ID_PATH_ABYSS_V113, new ConsoleVariableString("", "pathabyssv113", ""));
        cvarsString.put(CVAR_ID_PATH_ABYSS_V124, new ConsoleVariableString("", "pathabyssv124", ""));
        cvarsString.put(CVAR_ID_PATH_ARMAGEDDON_V102, new ConsoleVariableString("", "patharmageddonv102", ""));
        cvarsString.put(CVAR_ID_PATH_APOCALYPSE_V101, new ConsoleVariableString("", "pathapocalypsev101", ""));
        cvarsString.put(CVAR_ID_PATH_CATACOMB3D_V100, new ConsoleVariableString("", "pathcatacomb3dv100", ""));
        cvarsString.put(CVAR_ID_PATH_CATACOMB3D_V122, new ConsoleVariableString("", "pathcatacomb3dv122", ""));

        cvarsEnum.put(CVAR_ID_SCREEN_MODE, new ConsoleVariableEnum("Screen Mode", "screenmode", List.of(
                new EnumItem("Windowed", "windowed", ""),
                new EnumItem("Fullscreen", "fullscreen", ""),
                new EnumItem("Borderless", "borderlesswindowed", "")
        ), CVAR_ITEM_ID_SCREEN_MODE_WINDOWED));

        cvarsEnum.put(CVAR_ID_AUTO_MAP_MODE, new ConsoleVariableEnum("Automap", "automapmode", List.of(
                new EnumItem("Original (Debug)", "original", ""),
                new EnumItem("Top down", "topdown", ""),
                new EnumItem("Top down HD", "topdownhd", ""),
                new EnumItem("Isometric", "isometric", "")
        ), CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN_HD));

        cvarsEnum.put(CVAR_ID_SHOW_FPS_MODE, new ConsoleVariableEnum("Show frame rate", "showfps", List.of(
                new EnumItem("Off", "off", "false"),
                new EnumItem("Minimal", "minimal", "true"),
                new EnumItem("Extended", "extended", "")
        ), CVAR_ITEM_ID_SHOW_FPS_OFF));

        cvarsEnum.put(CVAR_ID_SCREEN_RESOLUTION, new ConsoleVariableEnum("Screen Resolution", "screenresolution", List.of(
                new EnumItem("Original", "original", ""),
                new EnumItem("High", "high", "")
        ), CVAR_ITEM_ID_SCREEN_RESOLUTION_HIGH));

        cvarsEnum.put(CVAR_ID_SOUND_MODE, new ConsoleVariableEnum("Sound mode", "soundmode", List.of(
                new EnumItem("Off", "Off", ""),
                new EnumItem("PC Speaker", "PCSpeaker", ""),
                new EnumItem("Adlib", "Adlib", "")
        ), CVAR_ITEM_ID_SOUND_MODE_ADLIB));

        cvarsEnum.put(CVAR_ID_MUSIC_MODE, new ConsoleVariableEnum("MUSIC", "music", List.of(
                new EnumItem("NO MUSIC", "Off", ""),
                new EnumItem("ADLIB/SOUNDBLASTER", "Adlib", "")
        ), CVAR_ITEM_ID_MUSIC_MODE_ADLIB));

        cvarsEnum.put(CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY, new ConsoleVariableEnum("Music mode", "musicadventuretrilogy", List.of(
                new EnumItem("Off", "Off", ""),
                new EnumItem("Adlib", "Adlib", "")
        ), CVAR_ITEM_ID_MUSIC_MODE_OFF));

        cvarsEnum.put(CVAR_ID_TEXTURE_FILTER, new ConsoleVariableEnum("Texture filtering", "texturefilter", List.of(
                new EnumItem("Nearest", "Nearest", ""),
                new EnumItem("Linear", "Linear", "")
        ), CVAR_ITEM_ID_TEXTURE_FILTER_NEAREST));

        cvarsEnum.put(CVAR_ID_ASPECT_RATIO, new ConsoleVariableEnum("Aspect ratio", "aspectratio", List.of(
                new EnumItem("Original (4:3)", "Classic", ""),
                new EnumItem("Fit to window", "FitToScreen", "")
        ), CVAR_ITEM_ID_ASPECT_RATIO_FIT_TO_WINDOW));

        cvarsEnum.put(CVAR_ID_CAMERA_POSITION, new ConsoleVariableEnum("Camera position", "cameraposition", List.of(
                new EnumItem("At player", "AtPlayer", ""),
                new EnumItem("Behind player", "BehindPlayer", "")
        ), CVAR_ITEM_ID_CAMERA_AT_PLAYER));

        cvarsEnum.put(CVAR_ID_WALL_HEIGHT, new ConsoleVariableEnum("Wall Height", "wallheight", List.of(
                new EnumItem("Normal", "Normal", ""),
                new EnumItem("Double", "Double", "")
        ), CVAR_ITEM_ID_WALL_HEIGHT_NORMAL));

        cvarsEnum.put(CVAR_ID_TEXTURE_UPSCALE, new ConsoleVariableEnum("Texture Upscaling", "textureupscale", List.of(
                new EnumItem("Off", "Off", ""),
                new EnumItem("Scale2x", "Scale2x", ""),
                new EnumItem("Scale4x", "Scale4x", "")
        ), CVAR_ITEM_ID_TEXTURE_UPSCALE_OFF));

        cvarsEnum.put(CVAR_ID_STATUS_BAR_SIZE, new ConsoleVariableEnum("Status Bar Size", "statusbarsize", List.of(
                new EnumItem("Normal", "Normal", ""),
                new EnumItem("Medium", "Medium", ""),
                new EnumItem("Small", "Small", "")
        ), CVAR_ITEM_ID_STATUS_BAR_SIZE_NORMAL));

        cvarsEnum.put(CVAR_ID_RT_DENOISING, new ConsoleVariableEnum("RT Denoising", "rtdenoising", List.of(
                new EnumItem("Off", "Off", ""),
                new EnumItem("Standard", "Standard", ""),
                new EnumItem("High", "High", "")
        ), CVAR_ITEM_ID_RT_DENOISING_STANDARD));

        cvarsInt.put(CVAR_ID_FOV, new ConsoleVariableInt("Field Of View (Y)", "fov", 20, 45, 25));
        cvarsInt.put(CVAR_ID_MOUSE_SENSITIVITY, new ConsoleVariableInt("Mouse Sensitiv.", "mouseSensitivity", 1, 20, 10));
        cvarsInt.put(CVAR_ID_TURN_SPEED, new ConsoleVariableInt("Turn Speed", "turnSpeed", 100, 250, 100));
        cvarsInt.put(CVAR_ID_WINDOWED_SCREEN_WIDTH, new ConsoleVariableInt("Win. Screen Width", "WindowedScreenWidth", 320, 8192, 800));
        cvarsInt.put(CVAR_ID_WINDOWED_SCREEN_HEIGHT, new ConsoleVariableInt("Win. Screen Height", "WindowedScreenHeight", 200, 8192, 600));
        cvarsInt.put(CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY, new ConsoleVariableInt("Aim Sensitivity", "controllerAimSensitivity", 5, 20, 10));
    }

    public void loadFromFile(Path configurationFile) {
        if (configurationFile == null || !Files.exists(configurationFile)) {
            return;
        }
        try {
            List<String> lines = Files.readAllLines(configurationFile, StandardCharsets.UTF_8);
            Map<String, String> keyValuePairs = new HashMap<>();
            for (String line : lines) {
                int pos = line.lastIndexOf('=');
                if (pos >= 0) {
                    String key = line.substring(0, pos);
                    String value = line.substring(pos + 1);
                    keyValuePairs.putIfAbsent(key, value);
                }
            }

            for (int id : new int[]{
                    CVAR_ID_PATH_ABYSS_V112, CVAR_ID_PATH_ABYSS_V113, CVAR_ID_PATH_ABYSS_V124,
                    CVAR_ID_PATH_ARMAGEDDON_V102, CVAR_ID_PATH_APOCALYPSE_V101,
                    CVAR_ID_PATH_CATACOMB3D_V100, CVAR_ID_PATH_CATACOMB3D_V122,
                    CVAR_ID_SCREEN_MODE, CVAR_ID_DEPTH_SHADING, CVAR_ID_DYNAMIC_LIGHTING, CVAR_ID_RAY_TRACING, CVAR_ID_PATH_TRACING, CVAR_ID_RT_REFLECTIONS, CVAR_ID_SURFACE_RELIEF, CVAR_ID_VOLUMETRIC_FOG, CVAR_ID_RT_DENOISING, CVAR_ID_WALL_HEIGHT, CVAR_ID_STATUS_BAR_SIZE, CVAR_ID_SHOW_FPS_MODE,
                    CVAR_ID_VSYNC, CVAR_ID_ASPECT_RATIO, CVAR_ID_TEXTURE_FILTER, CVAR_ID_TEXTURE_UPSCALE, CVAR_ID_FOV,
                    CVAR_ID_SCREEN_RESOLUTION, CVAR_ID_CAMERA_POSITION,
                    CVAR_ID_WINDOWED_SCREEN_WIDTH, CVAR_ID_WINDOWED_SCREEN_HEIGHT,
                    CVAR_ID_SOUND_MODE, CVAR_ID_MUSIC_MODE, CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY,
                    CVAR_ID_MOUSE_LOOK, CVAR_ID_MOUSE_SENSITIVITY, CVAR_ID_TURN_SPEED,
                    CVAR_ID_ALWAYS_RUN, CVAR_ID_AUTO_FIRE, CVAR_ID_AUTO_MAP_MODE,
                    CVAR_ID_MANA_BAR, CVAR_ID_PREVENT_SOFTLOCK, CVAR_ID_STICKY_WALLS,
                    CVAR_ID_INSTANT_CHESTS, CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY
            }) {
                deserializeCVar(keyValuePairs, id);
            }

            controlsMap.clear();

            for (Map.Entry<String, String> entry : keyValuePairs.entrySet()) {
                KeyCode keyCode = KeyCode.fromName(entry.getKey());
                if (keyCode != KeyCode.UNKNOWN) {
                    ControlAction action = ControlsMap.stringToAction(entry.getValue());
                    controlsMap.assignActionToKey(action, keyCode);
                }
            }

            for (int i = 1; i < 6; i++) {
                String buttonName = ControlsMap.getMouseButtonName(i);
                String val = keyValuePairs.get(buttonName);
                if (val != null) {
                    controlsMap.assignActionToMouseButton(ControlsMap.stringToAction(val), i);
                }
            }

            for (GamepadButton button : GamepadButton.values()) {
                String buttonName = ControlsMap.getGameControllerButtonName(button);
                String val = keyValuePairs.get(buttonName);
                if (val != null) {
                    controlsMap.assignActionToGameControllerButton(ControlsMap.stringToAction(val), button);
                }
            }

            for (GamepadAxis axis : GamepadAxis.values()) {
                String axisName = ControlsMap.getGameControllerAxisName(axis);
                if (!axisName.isEmpty()) {
                    String val = keyValuePairs.get(axisName);
                    if (val != null) {
                        controlsMap.assignActionToGameControllerAxis(ControlsMap.stringToAction(val), axis);
                    }
                }
            }

            controlsMap.assignUnusedKeysToDefaults();
        } catch (IOException ignored) {
        }
    }

    public void storeToFile(Path configurationFile) {
        if (configurationFile == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("# This file was generated by Catajomb\n");
        sb.append("# Path to game data\n");
        serializeCVar(sb, CVAR_ID_PATH_ABYSS_V112);
        serializeCVar(sb, CVAR_ID_PATH_ABYSS_V113);
        serializeCVar(sb, CVAR_ID_PATH_ABYSS_V124);
        serializeCVar(sb, CVAR_ID_PATH_ARMAGEDDON_V102);
        serializeCVar(sb, CVAR_ID_PATH_APOCALYPSE_V101);
        serializeCVar(sb, CVAR_ID_PATH_CATACOMB3D_V100);
        serializeCVar(sb, CVAR_ID_PATH_CATACOMB3D_V122);
        sb.append("# Video settings\n");
        serializeCVar(sb, CVAR_ID_SCREEN_MODE);
        serializeCVar(sb, CVAR_ID_SCREEN_RESOLUTION);
        serializeCVar(sb, CVAR_ID_ASPECT_RATIO);
        serializeCVar(sb, CVAR_ID_DEPTH_SHADING);
        serializeCVar(sb, CVAR_ID_DYNAMIC_LIGHTING);
        serializeCVar(sb, CVAR_ID_RAY_TRACING);
        serializeCVar(sb, CVAR_ID_PATH_TRACING);
        serializeCVar(sb, CVAR_ID_RT_REFLECTIONS);
        serializeCVar(sb, CVAR_ID_SURFACE_RELIEF);
        serializeCVar(sb, CVAR_ID_VOLUMETRIC_FOG);
        serializeCVar(sb, CVAR_ID_RT_DENOISING);
        serializeCVar(sb, CVAR_ID_WALL_HEIGHT);
        serializeCVar(sb, CVAR_ID_STATUS_BAR_SIZE);
        serializeCVar(sb, CVAR_ID_SHOW_FPS_MODE);
        serializeCVar(sb, CVAR_ID_VSYNC);
        serializeCVar(sb, CVAR_ID_TEXTURE_FILTER);
        serializeCVar(sb, CVAR_ID_TEXTURE_UPSCALE);
        serializeCVar(sb, CVAR_ID_FOV);
        serializeCVar(sb, CVAR_ID_AUTO_MAP_MODE);
        serializeCVar(sb, CVAR_ID_CAMERA_POSITION);
        serializeCVar(sb, CVAR_ID_WINDOWED_SCREEN_WIDTH);
        serializeCVar(sb, CVAR_ID_WINDOWED_SCREEN_HEIGHT);
        sb.append("# Sound settings\n");
        serializeCVar(sb, CVAR_ID_SOUND_MODE);
        serializeCVar(sb, CVAR_ID_MUSIC_MODE);
        serializeCVar(sb, CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY);
        sb.append("# Controls settings\n");
        serializeCVar(sb, CVAR_ID_MOUSE_LOOK);
        serializeCVar(sb, CVAR_ID_MOUSE_SENSITIVITY);
        serializeCVar(sb, CVAR_ID_TURN_SPEED);
        serializeCVar(sb, CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY);
        sb.append("# Gameplay settings\n");
        serializeCVar(sb, CVAR_ID_MANA_BAR);
        serializeCVar(sb, CVAR_ID_PREVENT_SOFTLOCK);
        serializeCVar(sb, CVAR_ID_STICKY_WALLS);
        serializeCVar(sb, CVAR_ID_ALWAYS_RUN);
        serializeCVar(sb, CVAR_ID_AUTO_FIRE);
        serializeCVar(sb, CVAR_ID_INSTANT_CHESTS);
        sb.append("# Mouse and keyboard bindings\n");
        for (ControlAction action : ControlAction.values()) {
            if (action == ControlAction.NONE) {
                continue;
            }
            String actionLabel = action.getLabel();
            for (KeyCode k : controlsMap.getKeysFromAction(action)) {
                sb.append(k.getKeyName()).append('=').append(actionLabel).append('\n');
            }
            for (int b : controlsMap.getMouseButtonsFromAction(action)) {
                sb.append(ControlsMap.getMouseButtonName(b)).append('=').append(actionLabel).append('\n');
            }
        }
        sb.append("# Game controller bindings\n");
        for (ControlAction action : ControlAction.values()) {
            if (action == ControlAction.NONE) {
                continue;
            }
            String actionLabel = action.getLabel();
            for (GamepadButton b : controlsMap.getGameControllerButtonsFromAction(action)) {
                sb.append(ControlsMap.getGameControllerButtonName(b)).append('=').append(actionLabel).append('\n');
            }
            for (GamepadAxis a : controlsMap.getGameControllerAxisFromAction(action)) {
                sb.append(ControlsMap.getGameControllerAxisName(a)).append('=').append(actionLabel).append('\n');
            }
        }

        try {
            if (configurationFile.getParent() != null) {
                Files.createDirectories(configurationFile.getParent());
            }
            Files.writeString(configurationFile, sb.toString(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    public ControlsMap getControlsMap() {
        return controlsMap;
    }

    public ConsoleVariable getCVar(int cvarId) {
        ConsoleVariableBool varBool = getCVarBool(cvarId);
        if (!varBool.getNameInConfigFile().equals(dummyCvarBool.getNameInConfigFile())) {
            return varBool;
        }
        ConsoleVariableString varString = getCVarString(cvarId);
        if (!varString.getNameInConfigFile().equals(dummyCvarString.getNameInConfigFile())) {
            return varString;
        }
        ConsoleVariableEnum varEnum = getCVarEnum(cvarId);
        if (!varEnum.getNameInConfigFile().equals(dummyCvarEnum.getNameInConfigFile())) {
            return varEnum;
        }
        return getCVarInt(cvarId);
    }

    public ConsoleVariableBool getCVarBool(int cvarId) {
        return cvarsBool.getOrDefault(cvarId, dummyCvarBool);
    }

    public ConsoleVariableString getCVarString(int cvarId) {
        return cvarsString.getOrDefault(cvarId, dummyCvarString);
    }

    public ConsoleVariableEnum getCVarEnum(int cvarId) {
        return cvarsEnum.getOrDefault(cvarId, dummyCvarEnum);
    }

    public ConsoleVariableInt getCVarInt(int cvarId) {
        return cvarsInt.getOrDefault(cvarId, dummyCvarInt);
    }

    private void serializeCVar(StringBuilder sb, int cvarId) {
        ConsoleVariable cvar = getCVar(cvarId);
        sb.append(cvar.getNameInConfigFile()).append('=').append(cvar.serialize()).append('\n');
    }

    private void deserializeCVar(Map<String, String> keyValuePairs, int cvarId) {
        ConsoleVariable cvar = getCVar(cvarId);
        String val = keyValuePairs.get(cvar.getNameInConfigFile());
        if (val != null) {
            cvar.deserialize(val);
        }
    }

    public void resetToDefaults() {
        controlsMap.resetToDefaults();
        for (ConsoleVariableInt v : cvarsInt.values()) v.setToDefault();
        for (ConsoleVariableBool v : cvarsBool.values()) v.setToDefault();
        for (ConsoleVariableEnum v : cvarsEnum.values()) v.setToDefault();
    }

    public void resetToClassic() {
        controlsMap.resetToDefaults();
        getCVarBool(CVAR_ID_DEPTH_SHADING).setEnabled(false);
        getCVarBool(CVAR_ID_DYNAMIC_LIGHTING).setEnabled(false);
        getCVarBool(CVAR_ID_RAY_TRACING).setEnabled(false);
        getCVarBool(CVAR_ID_PATH_TRACING).setEnabled(false);
        getCVarBool(CVAR_ID_RT_REFLECTIONS).setEnabled(false);
        getCVarBool(CVAR_ID_SURFACE_RELIEF).setEnabled(false);
        getCVarBool(CVAR_ID_VOLUMETRIC_FOG).setEnabled(false);
        getCVarEnum(CVAR_ID_RT_DENOISING).setItemIndex(CVAR_ITEM_ID_RT_DENOISING_OFF);
        getCVarEnum(CVAR_ID_WALL_HEIGHT).setItemIndex(CVAR_ITEM_ID_WALL_HEIGHT_NORMAL);
        getCVarEnum(CVAR_ID_STATUS_BAR_SIZE).setItemIndex(CVAR_ITEM_ID_STATUS_BAR_SIZE_NORMAL);
        getCVarBool(CVAR_ID_ALWAYS_RUN).setEnabled(false);
        getCVarBool(CVAR_ID_AUTO_FIRE).setEnabled(false);
        getCVarBool(CVAR_ID_MANA_BAR).setEnabled(false);
        getCVarBool(CVAR_ID_PREVENT_SOFTLOCK).setEnabled(false);
        getCVarBool(CVAR_ID_STICKY_WALLS).setEnabled(true);
        getCVarBool(CVAR_ID_INSTANT_CHESTS).setEnabled(false);
        getCVarEnum(CVAR_ID_AUTO_MAP_MODE).setItemIndex(CVAR_ITEM_ID_AUTO_MAP_ORIGINAL);
        getCVarEnum(CVAR_ID_SHOW_FPS_MODE).setItemIndex(CVAR_ITEM_ID_SHOW_FPS_OFF);
        getCVarEnum(CVAR_ID_SCREEN_RESOLUTION).setItemIndex(CVAR_ITEM_ID_SCREEN_RESOLUTION_ORIGINAL);
        getCVarEnum(CVAR_ID_TEXTURE_FILTER).setItemIndex(CVAR_ITEM_ID_TEXTURE_FILTER_NEAREST);
        getCVarEnum(CVAR_ID_TEXTURE_UPSCALE).setItemIndex(CVAR_ITEM_ID_TEXTURE_UPSCALE_OFF);
        getCVarEnum(CVAR_ID_ASPECT_RATIO).setItemIndex(CVAR_ITEM_ID_ASPECT_RATIO_ORIGINAL);
        getCVarEnum(CVAR_ID_CAMERA_POSITION).setItemIndex(CVAR_ITEM_ID_CAMERA_BEHIND_PLAYER);
        getCVarEnum(CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY).setItemIndex(CVAR_ITEM_ID_MUSIC_MODE_OFF);
        getCVarInt(CVAR_ID_FOV).setValue(21);
        getCVarInt(CVAR_ID_TURN_SPEED).setToDefault();
    }
}
