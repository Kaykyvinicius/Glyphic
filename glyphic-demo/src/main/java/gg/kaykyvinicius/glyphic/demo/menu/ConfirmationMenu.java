package gg.kaykyvinicius.glyphic.demo.menu;

import gg.kaykyvinicius.glyphic.paper.item.GlyphItem;
import gg.kaykyvinicius.glyphic.paper.menu.GlyphMenu;
import org.bukkit.entity.Player;

/**
 * A generic, reusable confirm/cancel dialog. Nothing here is tied to a theme: any action
 * can be confirmed by passing the callbacks.
 */
public final class ConfirmationMenu {

    private ConfirmationMenu() {
    }

    public static void open(Player player) {
        open(player, () -> player.sendMessage("Confirmed!"), () -> MainMenu.open(player));
    }

    public static void open(Player player, Runnable onConfirm, Runnable onCancel) {
        GlyphMenu.builder()
                .glyph("menu_confirm")
                .rows(3)
                .slot(11, GlyphItem.of("confirm").name("Confirm").onClick(click -> {
                    click.player().closeInventory();
                    onConfirm.run();
                }))
                .slot(15, GlyphItem.of("cancel").name("Cancel").onClick(click -> onCancel.run()))
                .open(player);
    }
}