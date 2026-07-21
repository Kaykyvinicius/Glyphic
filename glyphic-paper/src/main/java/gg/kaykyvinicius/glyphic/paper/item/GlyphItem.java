package gg.kaykyvinicius.glyphic.paper.item;

import dev.triumphteam.gui.builder.item.PaperItemBuilder;
import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.GuiItem;
import gg.kaykyvinicius.glyphic.glyph.Glyph;
import gg.kaykyvinicius.glyphic.paper.Glyphic;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

/**
 * Immutable, fluent description of a menu item built around a Nexo glyph.
 *
 * <p>Main entry point of the library: callers never touch {@code ItemStack},
 * {@code ItemMeta} or any Triumph type. Every fluent method returns a new instance;
 * the heavy work (glyph {@link Component} plus {@code ItemStack}) happens once, lazily,
 * in {@link #toGuiItem()} and is memoized.</p>
 *
 * <pre>
 * GlyphItem.of("my_button").onClick(click -&gt; doSomething(click.player()));
 *
 * GlyphItem.builder(Material.CHEST)
 *     .glyph("my_button")
 *     .name("Label")
 *     .lore("Click to open")
 *     .onClick(click -&gt; doSomething(click.player()))
 *     .build();
 * </pre>
 */
public final class GlyphItem {

    private static final Material DEFAULT_MATERIAL = Material.PAPER;

    private final Material material;
    private final Glyph glyph;
    private final String name;
    private final List<String> lore;
    private final int amount;
    private final Consumer<Click> action;

    private volatile GuiItem cachedGuiItem;

    private GlyphItem(Material material, Glyph glyph, String name,
                      List<String> lore, int amount, Consumer<Click> action) {
        this.material = material;
        this.glyph = glyph;
        this.name = name;
        this.lore = lore;
        this.amount = amount;
        this.action = action;
    }

    /** Creates a glyph-only item on the default material. */
    public static GlyphItem of(String glyphId) {
        return new GlyphItem(DEFAULT_MATERIAL, resolve(glyphId), null, List.of(), 1, null);
    }

    /** Creates an item on the given material, without a glyph yet. */
    public static GlyphItem of(Material material) {
        Objects.requireNonNull(material, "material");
        return new GlyphItem(material, null, null, List.of(), 1, null);
    }

    /** Alias of {@link #of(Material)} for a builder-style reading. */
    public static GlyphItem builder(Material material) {
        return of(material);
    }

    /** An item with no glyph on the default material, ready to receive one from a layout. */
    public static GlyphItem empty() {
        return of(DEFAULT_MATERIAL);
    }

    public boolean hasGlyph() {
        return glyph != null;
    }

    public GlyphItem glyph(String glyphId) {
        return copy(material, resolve(glyphId), name, lore, amount, action);
    }

    public GlyphItem material(Material material) {
        Objects.requireNonNull(material, "material");
        return copy(material, glyph, name, lore, amount, action);
    }

    public GlyphItem name(String name) {
        return copy(material, glyph, name, lore, amount, action);
    }

    public GlyphItem lore(String... lines) {
        return copy(material, glyph, name, List.of(lines), amount, action);
    }

    public GlyphItem lore(List<String> lines) {
        return copy(material, glyph, name, List.copyOf(lines), amount, action);
    }

    public GlyphItem amount(int amount) {
        return copy(material, glyph, name, lore, amount, action);
    }

    public GlyphItem onClick(Consumer<Click> action) {
        return copy(material, glyph, name, lore, amount, action);
    }

    /** Optional terminal for readability; returns this immutable item. */
    public GlyphItem build() {
        return this;
    }

    /**
     * Escape hatch: materializes (once) the underlying Triumph {@code GuiItem}. Meant
     * for the library's own menu integration and advanced use.
     */
    public GuiItem toGuiItem() {
        GuiItem local = cachedGuiItem;
        if (local == null) {
            synchronized (this) {
                local = cachedGuiItem;
                if (local == null) {
                    local = buildGuiItem();
                    cachedGuiItem = local;
                }
            }
        }
        return local;
    }

    private GuiItem buildGuiItem() {
        PaperItemBuilder builder = PaperItemBuilder.from(material).amount(amount);

        Component displayName = composeName();
        if (displayName != null) {
            builder.name(displayName);
        }
        if (!lore.isEmpty()) {
            builder.lore(composeLore());
        }

        if (action == null) {
            return builder.asGuiItem();
        }
        return builder.asGuiItem(adapt(action));
    }

    private Component composeName() {
        Component glyphComponent = glyph == null ? null : Glyphic.render(glyph);
        Component textComponent = name == null ? null : Component.text(name);
        if (glyphComponent == null && textComponent == null) {
            return null;
        }

        TextComponent.Builder builder = Component.text().decoration(TextDecoration.ITALIC, false);
        if (glyphComponent != null) {
            builder.append(glyphComponent);
        }
        if (glyphComponent != null && textComponent != null) {
            builder.append(Component.space());
        }
        if (textComponent != null) {
            builder.append(textComponent);
        }
        return builder.build();
    }

    private List<Component> composeLore() {
        List<Component> components = new ArrayList<>(lore.size());
        for (String line : lore) {
            components.add(Component.text(line).decoration(TextDecoration.ITALIC, false));
        }
        return components;
    }

    private static GuiAction<InventoryClickEvent> adapt(Consumer<Click> handler) {
        return event -> {
            if (event.getWhoClicked() instanceof Player player) {
                handler.accept(new Click(player, event.getClick(), event));
            }
        };
    }

    private static Glyph resolve(String glyphId) {
        return Glyph.of(glyphId);
    }

    private static GlyphItem copy(Material material, Glyph glyph, String name,
                                  List<String> lore, int amount, Consumer<Click> action) {
        return new GlyphItem(material, glyph, name, lore, amount, action);
    }
}