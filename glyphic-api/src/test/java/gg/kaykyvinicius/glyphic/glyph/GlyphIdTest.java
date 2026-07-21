package gg.kaykyvinicius.glyphic.glyph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GlyphIdTest {

    @Test
    void acceptsValidId() {
        assertEquals("menu_profile", GlyphId.of("menu_profile").value());
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> GlyphId.of(null));
    }

    @Test
    void rejectsBlank() {
        assertThrows(IllegalArgumentException.class, () -> GlyphId.of("   "));
    }

    @Test
    void rejectsWhitespaceInside() {
        assertThrows(IllegalArgumentException.class, () -> GlyphId.of("menu profile"));
    }
}