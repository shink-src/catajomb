package org.catajomb.engine;

/**
 * Base class for all menu GUI widgets.
 */
public class GuiElementBase {
    protected final PlayerInput playerInput;
    protected final GuiEvent guiEvent = new GuiEvent(GuiEvent.GUI_ACTION_NONE, 0);
    protected int id = 0;
    protected boolean enabled = true;
    protected int originX = 0;
    protected int originY = 0;
    protected boolean selected = false;

    public GuiElementBase(PlayerInput playerInput) {
        this.playerInput = playerInput;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void addChild(GuiElementBase child, int offsetX, int offsetY, int parentId) {
    }

    public final void addChild(GuiElementBase child) {
        addChild(child, 0, 0, 0);
    }

    public GuiEvent processInput() {
        return guiEvent;
    }

    public void draw(IRenderer renderer) {
    }

    public void setEnabled(boolean enabled, int id) {
        if (id == this.id || id == 0) {
            this.enabled = enabled;
        }
    }

    public final void setEnabled(boolean enabled) {
        setEnabled(enabled, 0);
    }

    public void setOrigin(int originX, int originY) {
        this.originX = originX;
        this.originY = originY;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public String getLabel() {
        return "";
    }

    protected void setEvent(int guiAction, int guiParameter) {
        guiEvent.guiAction = guiAction;
        guiEvent.guiParameter = guiParameter;
    }

    protected GuiEvent getEvent() {
        return guiEvent;
    }

    protected static int getMenuItemColor(boolean selected, boolean supported) {
        if (!supported) {
            return EgaColor.EGA_DARK_GRAY;
        }
        return selected ? EgaColor.EGA_BRIGHT_CYAN : EgaColor.EGA_BRIGHT_WHITE;
    }
}
