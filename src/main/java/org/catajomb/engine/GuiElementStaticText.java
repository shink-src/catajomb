package org.catajomb.engine;

/**
 * Centered static text label inside a GUI page.
 */
public class GuiElementStaticText extends GuiElementBase {
    private final String text;
    private final int color;
    private final RenderableText renderableText;

    public GuiElementStaticText(PlayerInput playerInput, String text, int color, RenderableText renderableText) {
        super(playerInput);
        this.text = text;
        this.color = color;
        this.renderableText = renderableText;
    }

    @Override
    public GuiEvent processInput() {
        return getEvent();
    }

    @Override
    public void draw(IRenderer renderer) {
        renderableText.centered(text, color, originX, originY);
    }
}
