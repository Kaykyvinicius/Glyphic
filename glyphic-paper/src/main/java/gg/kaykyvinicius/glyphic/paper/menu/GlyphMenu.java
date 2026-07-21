package gg.kaykyvinicius.glyphic.paper.menu;

import dev.triumphteam.gui.guis.Gui;
import gg.kaykyvinicius.glyphic.layout.Layout;
import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;
import java.util.Objects;
import org.bukkit.entity.Player;

/**
 * A built menu wrapping a Triumph {@code Gui}. Callers interact only with this type;
 * Triumph is reachable solely through the {@link #triumph()} escape hatch.
 */
public final class GlyphMenu {

    private final Gui gui;
    private final Layout layout;

    GlyphMenu(Gui gui, Layout layout) {
        this.gui = gui;
        this.layout = layout;
    }

    public static GlyphMenuBuilder builder() {
        return new GlyphMenuBuilder();
    }

    public void open(Player player) {
        gui.open(player);
    }

    /** Live edit of a slot, e.g. {@code menu.slot(13).glyph("my_button")}. */
    public SlotEditor slot(int index) {
        return new SlotEditor(this, index);
    }

    public GlyphMenu set(int index, GlyphItem item) {
        gui.setItem(index, item.toGuiItem());
        return this;
    }

    public void update() {
        gui.update();
    }

    public Layout layout() {
        return layout;
    }

    /** Escape hatch to the underlying Triumph {@code Gui} for advanced use. */
    public Gui triumph() {
        return gui;
    }

    void live(int index, GlyphItem item) {
        Objects.requireNonNull(item, "item");
        gui.updateItem(index, item.toGuiItem());
    }
}