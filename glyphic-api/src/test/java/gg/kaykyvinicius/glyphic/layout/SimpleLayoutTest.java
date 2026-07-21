package gg.kaykyvinicius.glyphic.layout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import org.junit.jupiter.api.Test;

class SimpleLayoutTest {

    @Test
    void exposesBackgroundGlyphAndButtons() {
        Layout layout = SimpleLayout.builder(6)
                .glyph("menu_example")
                .button("one", 20, "button_one")
                .build();

        assertEquals(54, layout.size());
        assertEquals("menu_example", layout.glyph().orElseThrow());

        Region one = layout.region("one").orElseThrow();
        assertEquals(Set.of(20), one.slots());
        assertEquals("button_one", one.glyph().orElseThrow());
    }

    @Test
    void buttonMayHaveNoGlyph() {
        Layout layout = SimpleLayout.builder(6)
                .button("back", 49, null)
                .build();

        Region back = layout.region("back").orElseThrow();
        assertTrue(back.glyph().isEmpty());
    }

    @Test
    void unknownRegionIsEmpty() {
        Layout layout = SimpleLayout.builder(3).build();

        assertFalse(layout.region("missing").isPresent());
    }

    @Test
    void mapProviderResolvesById() {
        Layout layout = SimpleLayout.builder(6).build();
        LayoutProvider provider = new MapLayoutProvider().register("example", layout);

        assertTrue(provider.layout("example").isPresent());
        assertFalse(provider.layout("missing").isPresent());
    }
}