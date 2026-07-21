package gg.kaykyvinicius.glyphic.paper.item;

import java.util.function.Consumer;
import org.bukkit.entity.Player;

/**
 * Ready-made {@link GlyphItem} buttons used across most menus.
 *
 * <p>Zero-argument variants assume conventional glyph ids ({@code close}, {@code back},
 * {@code next}, {@code previous}); pass a glyph id to override. Navigation buttons take
 * the action to run since their destination is menu-specific.</p>
 */
public final class Buttons {

    private Buttons() {
    }

    public static GlyphItem close() {
        return close("close");
    }

    public static GlyphItem close(String glyphId) {
        return GlyphItem.of(glyphId).onClick(click -> click.player().closeInventory());
    }

    public static GlyphItem back(Consumer<Player> onBack) {
        return back("back", onBack);
    }

    public static GlyphItem back(String glyphId, Consumer<Player> onBack) {
        return navigation(glyphId, onBack);
    }

    public static GlyphItem next(Consumer<Player> onNext) {
        return next("next", onNext);
    }

    public static GlyphItem next(String glyphId, Consumer<Player> onNext) {
        return navigation(glyphId, onNext);
    }

    public static GlyphItem previous(Consumer<Player> onPrevious) {
        return previous("previous", onPrevious);
    }

    public static GlyphItem previous(String glyphId, Consumer<Player> onPrevious) {
        return navigation(glyphId, onPrevious);
    }

    private static GlyphItem navigation(String glyphId, Consumer<Player> action) {
        return GlyphItem.of(glyphId).onClick(click -> action.accept(click.player()));
    }
}