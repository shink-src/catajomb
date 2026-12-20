package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

import java.nio.file.Path;
import java.util.List;

/**
 * Displays paginated catalog / hint SHP images.
 */
public class GuiCatalog extends GuiElementBase {
    private static final GuiEvent CLOSE_EVENT = new GuiEvent(GuiEvent.GUI_ACTION_CLOSE, 0);

    private final Shape[] shapes;
    private final List<String> catalogFilenames;
    private final IRenderer renderer;
    private final Path gameFolder;
    private int currentPage = 0;
    private int mostRecentPageWithFullscreenImage = 0;

    public GuiCatalog(
            PlayerInput playerInput,
            IRenderer renderer,
            List<String> catalogFilenames,
            Path gameFolder) {
        super(playerInput);
        this.renderer = renderer;
        this.catalogFilenames = catalogFilenames;
        this.gameFolder = gameFolder;
        this.shapes = new Shape[catalogFilenames.size()];
    }

    @Override
    public GuiEvent processInput() {
        int lastPage = catalogFilenames.size() - 1;
        if (playerInput.isKeyJustPressed(KeyCode.ESCAPE)
                || playerInput.isMouseButtonJustPressed(MouseButton.RIGHT)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.EAST)) {
            mostRecentPageWithFullscreenImage = 0;
            currentPage = 0;
            return CLOSE_EVENT;
        } else if (playerInput.isKeyJustPressed(KeyCode.LEFT)
                || playerInput.isKeyJustPressed(KeyCode.UP)
                || playerInput.isKeyJustPressed(KeyCode.PAGEUP)
                || playerInput.isKeyJustPressed(KeyCode.KP_9)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_LEFT)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_UP)
                || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.LEFTX)
                || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.RIGHTX)
                || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.LEFTY)
                || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.RIGHTY)) {
            currentPage = (currentPage > 0) ? (currentPage - 1) : lastPage;
        } else if (playerInput.isKeyJustPressed(KeyCode.RIGHT)
                || playerInput.isKeyJustPressed(KeyCode.DOWN)
                || playerInput.isKeyJustPressed(KeyCode.PAGEDOWN)
                || playerInput.isKeyJustPressed(KeyCode.KP_3)
                || playerInput.isMouseButtonJustPressed(MouseButton.LEFT)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_RIGHT)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_DOWN)
                || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.LEFTX)
                || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.RIGHTX)
                || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.LEFTY)
                || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.RIGHTY)) {
            currentPage = (currentPage < lastPage) ? (currentPage + 1) : 0;
        } else if (playerInput.isKeyJustPressed(KeyCode.HOME) || playerInput.isKeyJustPressed(KeyCode.KP_7)) {
            currentPage = 0;
        } else if (playerInput.isKeyJustPressed(KeyCode.END) || playerInput.isKeyJustPressed(KeyCode.KP_1)) {
            currentPage = lastPage;
        }

        if (shapes[currentPage] == null) {
            shapes[currentPage] = new Shape(renderer);
            shapes[currentPage].loadFromFile(gameFolder.resolve(catalogFilenames.get(currentPage)));
        }
        Picture pic = shapes[currentPage].getPicture();
        if (pic != null && pic.getImageHeight() == 200) {
            mostRecentPageWithFullscreenImage = currentPage;
        }

        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        Shape shape = shapes[currentPage];
        if (shape != null) {
            Picture pic = shape.getPicture();
            if (pic != null) {
                if (currentPage > 0 && pic.getImageHeight() < 200) {
                    Shape bgShape = shapes[mostRecentPageWithFullscreenImage];
                    if (bgShape != null && bgShape.getPicture() != null) {
                        renderer.render2DPicture(bgShape.getPicture(), 0, 0);
                    }
                }
                renderer.render2DPicture(pic, 0, 0);
            }
        }
    }
}
