package gg.kaykyvinicius.glyphic.demo.menu;

import gg.kaykyvinicius.glyphic.paper.item.Buttons;
import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;
import gg.kaykyvinicius.glyphic.paper.menu.GlyphMenu;
import org.bukkit.entity.Player;

/**
 * Entry point of the examples. Each button opens a different capability of the library.
 * The library knows nothing about these screens -- they are just glyphs turned into GUIs.
 */
public final class MainMenu {

    private MainMenu() {
    }

    public static void open(Player player) {
        GlyphMenu.builder()
                .glyph("menu_main")
                .rows(6)
                .slot(20, GlyphItem.of("icon_one").name("Glyph + slots")
                        .onClick(click -> ExampleMenu.open(click.player())))
                .slot(22, GlyphItem.of("icon_two").name("Layout driven")
                        .onClick(click -> LayoutExampleMenu.open(click.player())))
                .slot(24, GlyphItem.of("icon_three").name("Dynamic update")
                        .onClick(click -> DynamicMenu.open(click.player())))
                .slot(40, GlyphItem.of("icon_four").name("Confirmation")
                        .onClick(click -> ConfirmationMenu.open(click.player())))
                .slot(49, Buttons.close())
                .open(player);
    }
}