package org.catajomb.system;

import java.nio.IntBuffer;
import java.util.Objects;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.EngineCore;
import org.catajomb.engine.GameController;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Logging;
import org.catajomb.engine.PlayerInput;
import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.GlfwKeyMapper;
import org.lwjgl.glfw.Callbacks;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWGamepadState;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWVulkan;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

/**
 * Manages the GLFW window, OpenGL context creation, screen mode switching, and GLFW input/gamepad callbacks.
 */
public class WindowGLFW {
    private GLFWErrorCallback errorCallback;
    private long window = MemoryUtil.NULL;
    private int currentScreenMode = ConfigurationSettings.CVAR_ITEM_ID_SCREEN_MODE_WINDOWED;
    private int windowedWidth = 800;
    private int windowedHeight = 600;
    private int windowedPosX = 100;
    private int windowedPosY = 100;
    private boolean mouseCaptured = false;
    private boolean vulkanMode = false;
    private double lastMouseX = 0.0;
    private double lastMouseY = 0.0;
    private boolean firstMouseSample = true;

    private final GlfwGamepadBackend gamepadBackend = new GlfwGamepadBackend();

    public long getWindowHandle() {
        return window;
    }

    public boolean createVulkanWindow(
            int width,
            int height,
            IRenderer renderer,
            PlayerInput playerInput,
            ConfigurationSettings config) {
        this.vulkanMode = true;
        this.windowedWidth = Math.max(320, width);
        this.windowedHeight = Math.max(200, height);

        errorCallback = GLFWErrorCallback.createPrint(System.err);
        errorCallback.set();

        if (!GLFW.glfwInit()) {
            Logging.getInstance().addLogMessage("Failed to initialize GLFW");
            return false;
        }
        if (!GLFWVulkan.glfwVulkanSupported()) {
            Logging.getInstance().addLogMessage("Vulkan is not supported by the current GLFW/system environment");
            GLFW.glfwTerminate();
            return false;
        }

        GLFW.glfwDefaultWindowHints();
        GLFW.glfwWindowHint(GLFW.GLFW_CLIENT_API, GLFW.GLFW_NO_API);
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_TRUE);

        String title = "Catajomb " + EngineCore.getVersionInfo() + " (Vulkan)";
        window = GLFW.glfwCreateWindow(windowedWidth, windowedHeight, title, MemoryUtil.NULL, MemoryUtil.NULL);
        if (window == MemoryUtil.NULL) {
            Logging.getInstance().addLogMessage("Failed to create GLFW Vulkan window");
            GLFW.glfwTerminate();
            return false;
        }

        long monitor = GLFW.glfwGetPrimaryMonitor();
        if (monitor != MemoryUtil.NULL) {
            GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);
            if (vidMode != null) {
                windowedPosX = (vidMode.width() - windowedWidth) / 2;
                windowedPosY = (vidMode.height() - windowedHeight) / 2;
                GLFW.glfwSetWindowPos(window, windowedPosX, windowedPosY);
            }
        }

        installCallbacks(renderer, playerInput, config);
        GLFW.glfwShowWindow(window);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer fbW = stack.mallocInt(1);
            IntBuffer fbH = stack.mallocInt(1);
            GLFW.glfwGetFramebufferSize(window, fbW, fbH);
            renderer.setWindowDimensions(Math.max(1, fbW.get(0)), Math.max(1, fbH.get(0)));
        }

        int desiredMode = config.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_MODE).getItemIndex();
        setScreenMode(desiredMode);
        return true;
    }

    public boolean createGLWindow(
            int width,
            int height,
            IRenderer renderer,
            PlayerInput playerInput,
            ConfigurationSettings config) {
        this.vulkanMode = false;
        this.windowedWidth = Math.max(320, width);
        this.windowedHeight = Math.max(200, height);

        errorCallback = GLFWErrorCallback.createPrint(System.err);
        errorCallback.set();

        if (!GLFW.glfwInit()) {
            Logging.getInstance().addLogMessage("Failed to initialize GLFW");
            return false;
        }

        GLFW.glfwDefaultWindowHints();
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_TRUE);
        GLFW.glfwWindowHint(GLFW.GLFW_RED_BITS, 8);
        GLFW.glfwWindowHint(GLFW.GLFW_GREEN_BITS, 8);
        GLFW.glfwWindowHint(GLFW.GLFW_BLUE_BITS, 8);
        GLFW.glfwWindowHint(GLFW.GLFW_ALPHA_BITS, 8);
        GLFW.glfwWindowHint(GLFW.GLFW_DEPTH_BITS, 24);
        GLFW.glfwWindowHint(GLFW.GLFW_STENCIL_BITS, 8);
        GLFW.glfwWindowHint(GLFW.GLFW_DOUBLEBUFFER, GLFW.GLFW_TRUE);

        String title = "Catajomb " + EngineCore.getVersionInfo();
        window = GLFW.glfwCreateWindow(windowedWidth, windowedHeight, title, MemoryUtil.NULL, MemoryUtil.NULL);
        if (window == MemoryUtil.NULL) {
            Logging.getInstance().addLogMessage("Failed to create GLFW window");
            GLFW.glfwTerminate();
            return false;
        }

        long monitor = GLFW.glfwGetPrimaryMonitor();
        if (monitor != MemoryUtil.NULL) {
            GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);
            if (vidMode != null) {
                windowedPosX = (vidMode.width() - windowedWidth) / 2;
                windowedPosY = (vidMode.height() - windowedHeight) / 2;
                GLFW.glfwSetWindowPos(window, windowedPosX, windowedPosY);
            }
        }

        GLFW.glfwMakeContextCurrent(window);
        GLFW.glfwSwapInterval(1);
        GL.createCapabilities();

        installCallbacks(renderer, playerInput, config);
        GLFW.glfwShowWindow(window);

        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer fbW = stack.mallocInt(1);
            IntBuffer fbH = stack.mallocInt(1);
            GLFW.glfwGetFramebufferSize(window, fbW, fbH);
            resizeGLScene(renderer, fbW.get(0), fbH.get(0));
        }

        int desiredMode = config.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_MODE).getItemIndex();
        setScreenMode(desiredMode);
        return true;
    }

    private void installCallbacks(IRenderer renderer, PlayerInput playerInput, ConfigurationSettings config) {
        GLFW.glfwSetFramebufferSizeCallback(window, (win, w, h) -> {
            if (vulkanMode) {
                renderer.setWindowDimensions(Math.max(0, w), Math.max(0, h));
            } else {
                resizeGLScene(renderer, w, h);
            }
        });

        GLFW.glfwSetWindowSizeCallback(window, (win, w, h) -> {
            if (currentScreenMode == ConfigurationSettings.CVAR_ITEM_ID_SCREEN_MODE_WINDOWED && w >= 320 && h >= 200) {
                windowedWidth = w;
                windowedHeight = h;
                config.getCVarInt(ConfigurationSettings.CVAR_ID_WINDOWED_SCREEN_WIDTH).setValue(w);
                config.getCVarInt(ConfigurationSettings.CVAR_ID_WINDOWED_SCREEN_HEIGHT).setValue(h);
            }
        });

        GLFW.glfwSetKeyCallback(window, (win, key, scancode, action, mods) -> {
            if (action == GLFW.GLFW_PRESS || action == GLFW.GLFW_REPEAT) {
                playerInput.setKeyPressed(GlfwKeyMapper.toKeyCode(key), true);
            } else if (action == GLFW.GLFW_RELEASE) {
                playerInput.setKeyPressed(GlfwKeyMapper.toKeyCode(key), false);
            }
        });

        GLFW.glfwSetMouseButtonCallback(window, (win, button, action, mods) -> {
            int mapped = GlfwKeyMapper.toMouseButton(button);
            if (action == GLFW.GLFW_PRESS) {
                playerInput.setMouseButtonPressed(mapped, true);
            } else if (action == GLFW.GLFW_RELEASE) {
                playerInput.setMouseButtonPressed(mapped, false);
            }
        });

        GLFW.glfwSetCursorPosCallback(window, (win, xpos, ypos) -> {
            if (firstMouseSample) {
                lastMouseX = xpos;
                lastMouseY = ypos;
                firstMouseSample = false;
            }
            if (mouseCaptured) {
                double dx = xpos - lastMouseX;
                double dy = ypos - lastMouseY;
                playerInput.setRelativeMouseXPos(playerInput.getRelativeMouseXPos() + (float) dx);
                playerInput.setRelativeMouseYPos(playerInput.getRelativeMouseYPos() + (float) dy);
            }
            lastMouseX = xpos;
            lastMouseY = ypos;
            playerInput.setMouseXPos((int) Math.round(xpos));
            playerInput.setMouseYPos((int) Math.round(ypos));
        });

        GLFW.glfwSetWindowFocusCallback(window, (win, focused) -> {
            playerInput.setHasFocus(focused);
            if (!focused) {
                playerInput.clearAll();
            }
            firstMouseSample = true;
        });
    }

    public static void resizeGLScene(IRenderer renderer, int width, int height) {
        int safeHeight = (height == 0) ? 1 : height;
        int safeWidth = (width == 0) ? 1 : width;
        renderer.setWindowDimensions(safeWidth, safeHeight);
        GL11.glViewport(0, 0, safeWidth, safeHeight);
    }

    public void setScreenMode(int screenMode) {
        if (window == MemoryUtil.NULL || screenMode == currentScreenMode) {
            return;
        }
        long monitor = GLFW.glfwGetPrimaryMonitor();
        GLFWVidMode vidMode = (monitor != MemoryUtil.NULL) ? GLFW.glfwGetVideoMode(monitor) : null;

        if (currentScreenMode == ConfigurationSettings.CVAR_ITEM_ID_SCREEN_MODE_WINDOWED) {
            try (MemoryStack stack = MemoryStack.stackPush()) {
                IntBuffer px = stack.mallocInt(1);
                IntBuffer py = stack.mallocInt(1);
                GLFW.glfwGetWindowPos(window, px, py);
                windowedPosX = px.get(0);
                windowedPosY = py.get(0);
            }
        }

        if (screenMode == ConfigurationSettings.CVAR_ITEM_ID_SCREEN_MODE_FULLSCREEN && vidMode != null) {
            GLFW.glfwSetWindowMonitor(window, monitor, 0, 0, vidMode.width(), vidMode.height(), vidMode.refreshRate());
        } else if (screenMode == ConfigurationSettings.CVAR_ITEM_ID_SCREEN_MODE_BORDERLESS_WINDOWED && vidMode != null) {
            GLFW.glfwSetWindowAttrib(window, GLFW.GLFW_DECORATED, GLFW.GLFW_FALSE);
            GLFW.glfwSetWindowMonitor(window, MemoryUtil.NULL, 0, 0, vidMode.width(), vidMode.height(), GLFW.GLFW_DONT_CARE);
        } else {
            GLFW.glfwSetWindowAttrib(window, GLFW.GLFW_DECORATED, GLFW.GLFW_TRUE);
            GLFW.glfwSetWindowMonitor(window, MemoryUtil.NULL, windowedPosX, windowedPosY,
                    windowedWidth, windowedHeight, GLFW.GLFW_DONT_CARE);
        }
        currentScreenMode = screenMode;
    }

    public void setMouseCaptured(boolean capture) {
        if (window == MemoryUtil.NULL || capture == mouseCaptured) {
            return;
        }
        this.mouseCaptured = capture;
        this.firstMouseSample = true;
        GLFW.glfwSetInputMode(window, GLFW.GLFW_CURSOR,
                capture ? GLFW.GLFW_CURSOR_DISABLED : GLFW.GLFW_CURSOR_NORMAL);
        if (GLFW.glfwRawMouseMotionSupported()) {
            GLFW.glfwSetInputMode(window, GLFW.GLFW_RAW_MOUSE_MOTION,
                    capture ? GLFW.GLFW_TRUE : GLFW.GLFW_FALSE);
        }
    }

    public void pollEvents(PlayerInput playerInput) {
        playerInput.clearJustPressed();
        playerInput.setRelativeMouseXPos(0.0f);
        playerInput.setRelativeMouseYPos(0.0f);
        GLFW.glfwPollEvents();
        gamepadBackend.update(playerInput);
    }

    public void swapBuffers() {
        if (!vulkanMode && window != MemoryUtil.NULL) {
            GLFW.glfwSwapBuffers(window);
        }
    }

    public boolean shouldClose() {
        return window == MemoryUtil.NULL || GLFW.glfwWindowShouldClose(window);
    }

    public void destroy() {
        if (window != MemoryUtil.NULL) {
            Callbacks.glfwFreeCallbacks(window);
            GLFW.glfwDestroyWindow(window);
            window = MemoryUtil.NULL;
        }
        gamepadBackend.close();
        GLFW.glfwTerminate();
        if (errorCallback != null) {
            errorCallback.free();
            errorCallback = null;
        }
    }

    public GameController.Backend getGameControllerBackend() {
        return gamepadBackend;
    }

    private static final class GlfwGamepadBackend implements GameController.Backend {
        private final GLFWGamepadState state = GLFWGamepadState.create();
        private boolean detected = false;

        void update(PlayerInput playerInput) {
            int activeJid = -1;
            for (int jid = GLFW.GLFW_JOYSTICK_1; jid <= GLFW.GLFW_JOYSTICK_LAST; jid++) {
                if (GLFW.glfwJoystickPresent(jid) && GLFW.glfwJoystickIsGamepad(jid)) {
                    activeJid = jid;
                    break;
                }
            }

            if (activeJid < 0) {
                detected = false;
                playerInput.setGameControllerDetected(false);
                return;
            }

            detected = GLFW.glfwGetGamepadState(activeJid, state);
            playerInput.setGameControllerDetected(detected);
            if (!detected) {
                return;
            }

            for (int b = 0; b <= GLFW.GLFW_GAMEPAD_BUTTON_LAST; b++) {
                GamepadButton mapped = GlfwKeyMapper.toGamepadButton(b);
                if (mapped != null) {
                    playerInput.setGameControllerButtonPressed(mapped, state.buttons(b) == GLFW.GLFW_PRESS);
                }
            }
            for (int a = 0; a <= GLFW.GLFW_GAMEPAD_AXIS_LAST; a++) {
                GamepadAxis mapped = GlfwKeyMapper.toGamepadAxis(a);
                if (mapped != null) {
                    float raw = state.axes(a);
                    if (mapped == GamepadAxis.LEFT_TRIGGER || mapped == GamepadAxis.RIGHT_TRIGGER) {
                        raw = (raw + 1.0f) * 0.5f;
                    }
                    int scaled = Math.max(-32768, Math.min(32767, Math.round(raw * 32767.0f)));
                    playerInput.setGameControllerAxisPressed(mapped, (short) scaled);
                }
            }
        }

        @Override
        public boolean isDetected() {
            return detected;
        }

        @Override
        public boolean isButtonPressed(GamepadButton button) {
            if (!detected || button == null) {
                return false;
            }
            Integer glfwButton = mapButtonToGlfw(button);
            return glfwButton != null && state.buttons(glfwButton) == GLFW.GLFW_PRESS;
        }

        @Override
        public short getAxis(GamepadAxis axis) {
            if (!detected || axis == null) {
                return 0;
            }
            Integer glfwAxis = mapAxisToGlfw(axis);
            if (glfwAxis == null) {
                return 0;
            }
            float raw = state.axes(glfwAxis);
            if (axis == GamepadAxis.LEFT_TRIGGER || axis == GamepadAxis.RIGHT_TRIGGER) {
                raw = (raw + 1.0f) * 0.5f;
            }
            return (short) Math.max(-32768, Math.min(32767, Math.round(raw * 32767.0f)));
        }

        void close() {
            state.free();
        }

        private static Integer mapButtonToGlfw(GamepadButton button) {
            return switch (button) {
                case SOUTH -> GLFW.GLFW_GAMEPAD_BUTTON_A;
                case EAST -> GLFW.GLFW_GAMEPAD_BUTTON_B;
                case WEST -> GLFW.GLFW_GAMEPAD_BUTTON_X;
                case NORTH -> GLFW.GLFW_GAMEPAD_BUTTON_Y;
                case LEFT_SHOULDER -> GLFW.GLFW_GAMEPAD_BUTTON_LEFT_BUMPER;
                case RIGHT_SHOULDER -> GLFW.GLFW_GAMEPAD_BUTTON_RIGHT_BUMPER;
                case BACK -> GLFW.GLFW_GAMEPAD_BUTTON_BACK;
                case START -> GLFW.GLFW_GAMEPAD_BUTTON_START;
                case GUIDE -> GLFW.GLFW_GAMEPAD_BUTTON_GUIDE;
                case LEFT_STICK -> GLFW.GLFW_GAMEPAD_BUTTON_LEFT_THUMB;
                case RIGHT_STICK -> GLFW.GLFW_GAMEPAD_BUTTON_RIGHT_THUMB;
                case DPAD_UP -> GLFW.GLFW_GAMEPAD_BUTTON_DPAD_UP;
                case DPAD_RIGHT -> GLFW.GLFW_GAMEPAD_BUTTON_DPAD_RIGHT;
                case DPAD_DOWN -> GLFW.GLFW_GAMEPAD_BUTTON_DPAD_DOWN;
                case DPAD_LEFT -> GLFW.GLFW_GAMEPAD_BUTTON_DPAD_LEFT;
                default -> null;
            };
        }

        private static Integer mapAxisToGlfw(GamepadAxis axis) {
            return switch (axis) {
                case LEFTX -> GLFW.GLFW_GAMEPAD_AXIS_LEFT_X;
                case LEFTY -> GLFW.GLFW_GAMEPAD_AXIS_LEFT_Y;
                case RIGHTX -> GLFW.GLFW_GAMEPAD_AXIS_RIGHT_X;
                case RIGHTY -> GLFW.GLFW_GAMEPAD_AXIS_RIGHT_Y;
                case LEFT_TRIGGER -> GLFW.GLFW_GAMEPAD_AXIS_LEFT_TRIGGER;
                case RIGHT_TRIGGER -> GLFW.GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER;
            };
        }
    }

    public int getScreenMode() {
        return currentScreenMode;
    }

    public boolean equalsMode(int mode) {
        return Objects.equals(currentScreenMode, mode);
    }
}
