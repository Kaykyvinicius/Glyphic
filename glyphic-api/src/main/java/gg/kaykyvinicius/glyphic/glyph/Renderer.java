package gg.kaykyvinicius.glyphic.glyph;

import net.kyori.adventure.text.Component;

/**
 * Single rendering contract: turns a {@link Glyph} into the final {@link Component}.
 *
 * <p>Boundary that keeps the core free of any platform detail. The concrete
 * implementation (applying shift and glyph via Nexo/MiniMessage) lives in the
 * {@code glyphic-paper} module.</p>
 *
 * @see CachingRenderer
 */
@FunctionalInterface
public interface Renderer {

    Component render(Glyph glyph);
}