package gg.kaykyvinicius.glyphic.demo.menu;

import gg.kaykyvinicius.glyphic.paper.item.Buttons;
import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;
import gg.kaykyvinicius.glyphic.paper.menu.GlyphMenu;
import org.bukkit.entity.Player;

/**
 * Demonstrates dynamic live updates: clicking the toggle swaps its glyph in place
 * without reopening the menu.
 */
public final class DynamicMenu {

    private static final int TOGGLE_SLOT = 22;

    private DynamicMenu() {
    }

    public static void open(Player player) {
        GlyphMenu menu = GlyphMenu.builder()
                .glyph("menu_dynamic")
                .rows(6)
                .slot(48, Buttons.back(MainMenu::open))
                .slot(50, Buttons.close())
                .build();

        boolean[] enabled = {false};
        menu.set(TOGGLE_SLOT, toggle(menu, enabled));
        menu.open(player);
    }

    private static GlyphItem toggle(GlyphMenu menu, boolean[] enabled) {
        String glyph = enabled[0] ? "toggle_on" : "toggle_off";
        String label = enabled[0] ? "Enabled" : "Disabled";
        return GlyphItem.of(glyph)
                .name(label)
                .onClick(click -> {
                    enabled[0] = !enabled[0];
                    menu.slot(TOGGLE_SLOT).item(toggle(menu, enabled));
                });
    }
}