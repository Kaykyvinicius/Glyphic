package gg.kaykyvinicius.glyphic.demo.menu;

import gg.kaykyvinicius.glyphic.paper.menu.GlyphMenu;
import org.bukkit.entity.Player;

/**
 * The layout-driven style: no slots and no glyph ids in code. Everything comes from
 * {@code layouts/example.yml}, so a designer can rearrange the interface without
 * recompiling. The library has no idea what this menu represents.
 */
public final class LayoutExampleMenu {

    private LayoutExampleMenu() {
    }

    public static void open(Player player) {
        GlyphMenu.builder()
                .layout("example")
                .button("one", click -> click.player().sendMessage("Button one"))
                .button("two", click -> click.player().sendMessage("Button two"))
                .button("three", click -> click.player().sendMessage("Button three"))
                .button("back", click -> MainMenu.open(click.player()))
                .open(player);
    }
}