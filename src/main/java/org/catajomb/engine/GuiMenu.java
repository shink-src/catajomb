package org.catajomb.engine;

import java.util.ArrayList;
import java.util.List;

/**
 * Multi-page GUI navigation controller maintaining page back-stack.
 */
public class GuiMenu extends GuiElementBase {
    private static final GuiEvent NONE_EVENT = new GuiEvent(GuiEvent.GUI_ACTION_NONE, 0);

    private final List<GuiElementBase> elements = new ArrayList<>();
    private final List<Integer> previouslyOpen = new ArrayList<>();
    private int elementOpenIndex = 0;

    public GuiMenu(PlayerInput playerInput) {
        super(playerInput);
    }

    @Override
    public GuiEvent processInput() {
        if (elementOpenIndex >= elements.size()) {
            return getEvent();
        }
        GuiEvent event = elements.get(elementOpenIndex).processInput();
        if (event.guiAction == GuiEvent.GUI_ACTION_NAVIGATE_TO) {
            int targetIndex = getIndexFromId(event.guiParameter);
            if (targetIndex < elements.size()) {
                previouslyOpen.add(elements.get(elementOpenIndex).getId());
                elementOpenIndex = targetIndex;
            }
            return NONE_EVENT;
        } else if (event.guiAction == GuiEvent.GUI_ACTION_CLOSE && !previouslyOpen.isEmpty()) {
            elementOpenIndex = getIndexFromId(previouslyOpen.remove(previouslyOpen.size() - 1));
            return NONE_EVENT;
        }
        return event;
    }

    @Override
    public void draw(IRenderer renderer) {
        if (elementOpenIndex < elements.size()) {
            elements.get(elementOpenIndex).draw(renderer);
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

    public void open(int id) {
        int index = getIndexFromId(id);
        if (index < elements.size()) {
            elementOpenIndex = index;
            previouslyOpen.clear();
            if (index != 0) {
                previouslyOpen.add(elements.get(0).getId());
            }
        }
    }

    private int getIndexFromId(int id) {
        for (int i = 0; i < elements.size(); i++) {
            if (elements.get(i).getId() == id) {
                return i;
            }
        }
        return elements.size();
    }
}
