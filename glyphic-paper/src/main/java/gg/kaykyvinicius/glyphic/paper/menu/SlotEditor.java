package gg.kaykyvinicius.glyphic.paper.menu;

import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;

/**
 * Fluent handle returned by {@link GlyphMenu#slot(int)} for live editing of a single slot.
 */
public final class SlotEditor {

    private final GlyphMenu menu;
    private final int index;

    SlotEditor(GlyphMenu menu, int index) {
        this.menu = menu;
        this.index = index;
    }

    public GlyphMenu glyph(String glyphId) {
        return item(GlyphItem.of(glyphId));
    }

    public GlyphMenu item(GlyphItem item) {
        menu.live(index, item);
        return menu;
    }
}