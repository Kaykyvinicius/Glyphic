package gg.kaykyvinicius.glyphic.glyph;

import java.util.Objects;

/**
 * Immutable, pure reference to a Nexo glyph. Carries no shift, no {@code Component} and
 * no global state: the shift is resolved and the text is rendered by a
 * {@link Renderer} at render time.
 *
 * @param id the glyph identifier
 */
public record Glyph(GlyphId id) {

    public Glyph {
        Objects.requireNonNull(id, "id");
    }

    public static Glyph of(String id) {
        return new Glyph(GlyphId.of(id));
    }

    public static Glyph of(GlyphId id) {
        return new Glyph(id);
    }
}