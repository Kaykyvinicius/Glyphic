package gg.kaykyvinicius.glyphic.paper.item;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;

/**
 * Context handed to a {@link GlyphItem} click handler. Owned type that keeps callers
 * decoupled from Triumph GUI and leaves room to grow (state, extra context).
 *
 * @param player    the player who clicked
 * @param clickType the type of click (left, right, shift, etc.)
 * @param event     the underlying Bukkit event (escape hatch for advanced use)
 */
public record Click(Player player, ClickType clickType, InventoryClickEvent event) {
}