package gg.kaykyvinicius.glyphic.paper.menu;

import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import gg.kaykyvinicius.glyphic.glyph.Glyph;
import gg.kaykyvinicius.glyphic.layout.GridLayout;
import gg.kaykyvinicius.glyphic.layout.Layout;
import gg.kaykyvinicius.glyphic.layout.Region;
import gg.kaykyvinicius.glyphic.paper.Glyphic;
import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;
import gg.kaykyvinicius.glyphic.paper.item.Click;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

/**
 * Fluent builder for a {@link GlyphMenu}. Placements are collected and resolved against the
 * final {@link Layout} at {@link #build()}, so builder call order does not matter.
 *
 * <p>With a named layout the developer thinks in names, not coordinates: {@code button}
 * takes the slots and the glyph from the layout, leaving only the behavior in code.</p>
 */
public final class GlyphMenuBuilder {

    private static final int DEFAULT_ROWS = 6;

    private Component title;
    private Layout layout = new GridLayout(DEFAULT_ROWS);
    private final List<Placement> placements = new ArrayList<>();

    GlyphMenuBuilder() {
    }

    public GlyphMenuBuilder title(Glyph glyph) {
        this.title = Glyphic.render(glyph);
        return this;
    }

    public GlyphMenuBuilder title(String text) {
        this.title = Component.text(text);
        return this;
    }

    /** Shortcut for a glyph background title: {@code title(Glyph.of(glyphId))}. */
    public GlyphMenuBuilder glyph(String glyphId) {
        return title(Glyph.of(glyphId));
    }

    public GlyphMenuBuilder rows(int rows) {
        this.layout = new GridLayout(rows);
        return this;
    }

    public GlyphMenuBuilder layout(Layout layout) {
        this.layout = Objects.requireNonNull(layout, "layout");
        return this;
    }

    /** Resolves a named layout through the configured {@link Glyphic#layouts()} provider. */
    public GlyphMenuBuilder layout(String id) {
        this.layout = Glyphic.layouts().layout(id)
                .orElseThrow(() -> new IllegalArgumentException("No layout registered with id '" + id + "'"));
        return this;
    }

    public GlyphMenuBuilder slot(int index, GlyphItem item) {
        placements.add(new SlotPlacement(index, Objects.requireNonNull(item, "item")));
        return this;
    }

    public GlyphMenuBuilder slot(int row, int col, GlyphItem item) {
        placements.add(new GridPlacement(row, col, Objects.requireNonNull(item, "item")));
        return this;
    }

    /**
     * Registers a click on a slot without placing any item, so the menu's background art
     * (the drawn button) stays visible while the slot stays clickable.
     */
    public GlyphMenuBuilder clickable(int slot, Consumer<Click> onClick) {
        placements.add(new ClickPlacement(slot, Objects.requireNonNull(onClick, "onClick")));
        return this;
    }

    /** Places an explicit item at a named region; a missing glyph is filled from the layout. */
    public GlyphMenuBuilder button(String name, GlyphItem item) {
        placements.add(new NamedPlacement(name, Objects.requireNonNull(item, "item"), null));
        return this;
    }

    /** Places a button whose slot and glyph come from the layout; you supply only the click. */
    public GlyphMenuBuilder button(String name, Consumer<Click> onClick) {
        placements.add(new NamedPlacement(name, null, Objects.requireNonNull(onClick, "onClick")));
        return this;
    }

    /** Places a static button entirely defined by the layout. */
    public GlyphMenuBuilder button(String name) {
        placements.add(new NamedPlacement(name, null, null));
        return this;
    }

    /** Alias of {@link #button(String, GlyphItem)}. */
    public GlyphMenuBuilder region(String name, GlyphItem item) {
        return button(name, item);
    }

    public GlyphMenu build() {
        // Use Paper's native Component-based inventory so custom fonts (glyphs) in the
        // title survive. Triumph's default path serializes the title to legacy, which
        // drops the font and turns the glyph into a raw tofu character.
        Gui gui = Gui.gui()
                .title(resolveTitle())
                .rows(layout.rows())
                .inventory((title, owner, size) -> Bukkit.createInventory(owner, size, title))
                .create();
        int size = layout.size();
        for (Placement placement : placements) {
            switch (placement) {
                case SlotPlacement s -> apply(gui, Set.of(s.index()), s.item(), size);
                case GridPlacement g -> apply(gui, Set.of(g.row() * layout.columns() + g.col()), g.item(), size);
                case NamedPlacement n -> {
                    Region region = layout.region(n.name()).orElseThrow(() ->
                            new IllegalArgumentException("Layout has no region or button named '" + n.name() + "'"));
                    apply(gui, region.slots(), resolveNamed(n, region), size);
                }
                case ClickPlacement c -> {
                    if (c.slot() < 0 || c.slot() >= size) {
                        throw new IllegalArgumentException("Slot " + c.slot() + " is out of bounds for a " + size + "-slot menu");
                    }
                    gui.addSlotAction(c.slot(), adapt(c.onClick()));
                }
            }
        }
        return new GlyphMenu(gui, layout);
    }

    private static GuiAction<InventoryClickEvent> adapt(Consumer<Click> handler) {
        return event -> {
            if (event.getWhoClicked() instanceof Player player) {
                handler.accept(new Click(player, event.getClick(), event));
            }
        };
    }

    public void open(Player player) {
        build().open(player);
    }

    private Component resolveTitle() {
        if (title != null) {
            return title;
        }
        return layout.glyph().map(Glyph::of).map(Glyphic::render).orElse(Component.empty());
    }

    private static GlyphItem resolveNamed(NamedPlacement placement, Region region) {
        GlyphItem item = placement.item();
        if (item == null) {
            item = region.glyph().map(GlyphItem::of).orElseGet(GlyphItem::empty);
        } else if (!item.hasGlyph() && region.glyph().isPresent()) {
            item = item.glyph(region.glyph().get());
        }
        if (placement.onClick() != null) {
            item = item.onClick(placement.onClick());
        }
        return item;
    }

    private static void apply(Gui gui, Set<Integer> slots, GlyphItem item, int size) {
        GuiItem guiItem = item.toGuiItem();
        for (int slot : slots) {
            if (slot < 0 || slot >= size) {
                throw new IllegalArgumentException("Slot " + slot + " is out of bounds for a " + size + "-slot menu");
            }
            gui.setItem(slot, guiItem);
        }
    }

    private sealed interface Placement permits SlotPlacement, GridPlacement, NamedPlacement, ClickPlacement {
    }

    private record SlotPlacement(int index, GlyphItem item) implements Placement {
    }

    private record GridPlacement(int row, int col, GlyphItem item) implements Placement {
    }

    private record NamedPlacement(String name, GlyphItem item, Consumer<Click> onClick) implements Placement {
    }

    private record ClickPlacement(int slot, Consumer<Click> onClick) implements Placement {
    }
}