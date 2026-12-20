package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Scrollable menu list widget with keyboard, gamepad, letter jump, and mouse scrollbar support.
 */
public class GuiElementList extends GuiElementBase {
    protected int scrollbarWidth = 10;
    protected int scrollbarHeight = 78;
    protected int scrollbarOffsetX = 200;
    protected final List<GuiElementBase> elements = new ArrayList<>();
    protected final int maxElementsDrawn;
    protected int firstElementDrawn = 0;

    protected final int elementWidth;
    protected final int elementHeight;
    protected int elementSelected = 0;
    private final Picture cursorPicture;
    private final GuiEvent guiEventPlayBrowseSound;

    public GuiElementList(
            PlayerInput playerInput,
            int maxElementsDrawn,
            int elementWidth,
            int elementHeight,
            Picture cursorPicture,
            int soundWhenBrowsing) {
        super(playerInput);
        this.maxElementsDrawn = maxElementsDrawn;
        this.elementWidth = elementWidth;
        this.elementHeight = elementHeight;
        this.cursorPicture = cursorPicture;
        this.guiEventPlayBrowseSound = new GuiEvent(GuiEvent.GUI_ACTION_PLAY_SOUND, soundWhenBrowsing);
    }

    @Override
    public GuiEvent processInput() {
        if (elements.isEmpty()) {
            return getEvent();
        }

        GuiElementBase element = elements.get(elementSelected);
        GuiEvent event = element.processInput();
        boolean makeBrowseSound = false;

        if (event.guiAction == GuiEvent.GUI_ACTION_NONE) {
            boolean isUpJustActivated = playerInput.isKeyJustPressed(KeyCode.UP)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_UP)
                    || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.LEFTY)
                    || playerInput.getGameControllerAxisJustPressedTowardsNegative(GamepadAxis.RIGHTY);
            boolean isDownJustActivated = playerInput.isKeyJustPressed(KeyCode.DOWN)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.DPAD_DOWN)
                    || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.LEFTY)
                    || playerInput.getGameControllerAxisJustPressedTowardsPositive(GamepadAxis.RIGHTY);

            if (isUpJustActivated) {
                if (elementSelected == 0) {
                    elementSelected = elements.size() - 1;
                    firstElementDrawn = (elementSelected >= maxElementsDrawn)
                            ? (elementSelected - maxElementsDrawn + 1) : 0;
                } else {
                    elementSelected--;
                    if (elementSelected < firstElementDrawn) {
                        firstElementDrawn = elementSelected;
                    }
                }
                makeBrowseSound = true;
            } else if (isDownJustActivated) {
                if (elementSelected == elements.size() - 1) {
                    elementSelected = 0;
                    firstElementDrawn = 0;
                } else {
                    elementSelected++;
                    if (elementSelected - firstElementDrawn > maxElementsDrawn - 1) {
                        firstElementDrawn = elementSelected - maxElementsDrawn + 1;
                    }
                }
                makeBrowseSound = true;
            } else if (elements.size() > 1) {
                int numberOfElements = elements.size();
                boolean elementFound = false;
                int elementToCheck = (elementSelected + 1) % numberOfElements;
                while (elementToCheck != elementSelected && !elementFound) {
                    String label = elements.get(elementToCheck).getLabel();
                    if (!label.isEmpty()) {
                        char firstLetterLower = Character.toLowerCase(label.charAt(0));
                        if (firstLetterLower >= 'a' && firstLetterLower <= 'z') {
                            KeyCode keyToCheck = KeyCode.values()[KeyCode.A.ordinal() + (firstLetterLower - 'a')];
                            if (playerInput.isKeyJustPressed(keyToCheck)) {
                                elementFound = true;
                            }
                        }
                    }
                    if (!elementFound) {
                        elementToCheck = (elementToCheck + 1) % numberOfElements;
                    }
                }
                if (elementFound && elementSelected != elementToCheck) {
                    elementSelected = elementToCheck;
                    firstElementDrawn = (elementSelected >= maxElementsDrawn)
                            ? (elementSelected - maxElementsDrawn + 1) : 0;
                    makeBrowseSound = true;
                }
            }

            int mouseX = playerInput.getMouseXPos();
            int mouseY = playerInput.getMouseYPos();

            if (Math.abs(playerInput.getRelativeMouseXPos()) > 0.1f
                    || Math.abs(playerInput.getRelativeMouseYPos()) > 0.1f) {
                int elementsInView = Math.min(elements.size(), maxElementsDrawn);
                for (int index = 0; index < elementsInView; index++) {
                    int offsetY = originY + (index * elementHeight);
                    if (mouseX >= originX && mouseX < originX + elementWidth
                            && mouseY >= offsetY && mouseY < offsetY + elementHeight) {
                        int itemIndex = index + firstElementDrawn;
                        if (itemIndex != elementSelected) {
                            elementSelected = itemIndex;
                            makeBrowseSound = true;
                        }
                    }
                }
            }

            if (elements.size() > maxElementsDrawn) {
                int scrollbarOriginX = originX + scrollbarOffsetX;
                int scrollbarOriginY = originY;
                boolean isMousePressedAboveScrollbar = playerInput.isMouseButtonPressed(MouseButton.LEFT)
                        && mouseX >= scrollbarOriginX && mouseX < scrollbarOriginX + scrollbarWidth
                        && mouseY >= scrollbarOriginY && mouseY < scrollbarOriginY + scrollbarHeight;
                if (isMousePressedAboveScrollbar) {
                    int elementPointedAt;
                    if (mouseY < scrollbarOriginY + 3) {
                        elementPointedAt = 0;
                    } else if (mouseY > scrollbarOriginY + scrollbarHeight - 3) {
                        elementPointedAt = elements.size() - 1;
                    } else {
                        elementPointedAt = ((mouseY - scrollbarOriginY - 3) * elements.size()) / (scrollbarHeight - 6);
                    }
                    int halfList = maxElementsDrawn / 2;
                    firstElementDrawn = (elementPointedAt < halfList)
                            ? 0
                            : Math.min(elementPointedAt - halfList, elements.size() - maxElementsDrawn);
                    if (elementSelected < firstElementDrawn) {
                        elementSelected = firstElementDrawn;
                    } else if (elementSelected > firstElementDrawn + maxElementsDrawn - 1) {
                        elementSelected = firstElementDrawn + maxElementsDrawn - 1;
                    }
                }
            }
        }

        int elementsToDraw = Math.min(elements.size(), maxElementsDrawn);
        for (int index = 0; index < elementsToDraw; index++) {
            int offsetY = originY + (index * elementHeight);
            int itemIndex = index + firstElementDrawn;
            GuiElementBase item = elements.get(itemIndex);
            item.setOrigin(originX, offsetY);
            item.setSelected(itemIndex == elementSelected);
        }

        return makeBrowseSound ? guiEventPlayBrowseSound : event;
    }

    @Override
    public void draw(IRenderer renderer) {
        if (cursorPicture != null) {
            renderer.render2DPicture(cursorPicture, originX - 40,
                    4 + ((elementSelected - firstElementDrawn) * elementHeight));
        }
        int elementsToDraw = Math.min(elements.size(), maxElementsDrawn);
        for (int index = 0; index < elementsToDraw; index++) {
            elements.get(index + firstElementDrawn).draw(renderer);
        }
        drawScrollbar(renderer);
    }

    protected void drawScrollbar(IRenderer renderer) {
        if (elements.size() > maxElementsDrawn) {
            int scrollbarInnerHeight = scrollbarHeight - 6;
            int scrollbarOriginX = originX + scrollbarOffsetX;
            int scrollbarOriginY = originY;

            // Top border
            renderer.render2DBar(scrollbarOriginX, scrollbarOriginY, scrollbarWidth, 1, EgaColor.EGA_BRIGHT_WHITE);
            renderer.render2DBar(scrollbarOriginX + 2, scrollbarOriginY + 2, scrollbarWidth - 4, 1, EgaColor.EGA_BLUE);

            // Right border
            renderer.render2DBar(scrollbarOriginX + scrollbarWidth - 1, scrollbarOriginY + 1, 1,
                    scrollbarHeight - 1, EgaColor.EGA_BRIGHT_WHITE);
            renderer.render2DBar(scrollbarOriginX + scrollbarWidth - 3, scrollbarOriginY + 3, 1,
                    scrollbarHeight - 5, EgaColor.EGA_BLUE);

            // Left border
            renderer.render2DBar(scrollbarOriginX, scrollbarOriginY + 1, 1,
                    scrollbarHeight - 1, EgaColor.EGA_DARK_GRAY);
            renderer.render2DBar(scrollbarOriginX + 2, scrollbarOriginY + 3, 1,
                    scrollbarHeight - 5, EgaColor.EGA_BRIGHT_CYAN);

            // Bottom border
            renderer.render2DBar(scrollbarOriginX + 1, scrollbarOriginY + scrollbarHeight - 1,
                    scrollbarWidth - 2, 1, EgaColor.EGA_DARK_GRAY);
            renderer.render2DBar(scrollbarOriginX + 3, scrollbarOriginY + scrollbarHeight - 3,
                    scrollbarWidth - 6, 1, EgaColor.EGA_BRIGHT_CYAN);

            int visibleSectionHeight = (int) Math.ceil(
                    (double) (scrollbarInnerHeight * maxElementsDrawn) / (double) elements.size());
            int visibleSectionOffset = (scrollbarInnerHeight * firstElementDrawn) / elements.size();
            renderer.render2DBar(scrollbarOriginX + 3, scrollbarOriginY + 3 + visibleSectionOffset,
                    scrollbarWidth - 6, visibleSectionHeight, EgaColor.EGA_BRIGHT_WHITE);
        }
    }

    @Override
    public void addChild(GuiElementBase child, int offsetX, int offsetY, int parentId) {
        if (parentId == getId() || parentId == 0) {
            elements.add(child);
        } else {
            for (GuiElementBase element : elements) {
                element.addChild(child, offsetX, offsetY, parentId);
            }
        }
    }

    @Override
    public void setEnabled(boolean enabled, int id) {
        if (id == getId() || id == 0) {
            this.enabled = enabled;
        } else {
            for (GuiElementBase element : elements) {
                element.setEnabled(enabled, id);
            }
        }
    }
}
