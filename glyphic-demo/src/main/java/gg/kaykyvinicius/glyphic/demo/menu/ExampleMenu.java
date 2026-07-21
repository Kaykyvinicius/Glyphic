package gg.kaykyvinicius.glyphic.demo.menu;

import gg.kaykyvinicius.glyphic.paper.item.Buttons;
import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;
import gg.kaykyvinicius.glyphic.paper.menu.GlyphMenu;
import org.bukkit.entity.Player;

/**
 * The glyph + numeric slot style: a background glyph and buttons placed by slot index.
 */
public final class ExampleMenu {

    private ExampleMenu() {
    }

    public static void open(Player player) {
        GlyphMenu.builder()
                .glyph("menu_example")
                .rows(6)
                .slot(20, GlyphItem.of("button_one").name("Option one")
                        .onClick(click -> click.player().sendMessage("You clicked option one")))
                .slot(22, GlyphItem.of("button_two").name("Option two")
                        .onClick(click -> click.player().sendMessage("You clicked option two")))
                .slot(24, GlyphItem.of("button_three").name("Option three")
                        .onClick(click -> click.player().sendMessage("You clicked option three")))
                .slot(48, Buttons.back(MainMenu::open))
                .slot(50, Buttons.close())
                .open(player);
    }
}