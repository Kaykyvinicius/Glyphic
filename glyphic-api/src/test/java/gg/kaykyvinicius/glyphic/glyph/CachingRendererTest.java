package gg.kaykyvinicius.glyphic.glyph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.concurrent.atomic.AtomicInteger;
import net.kyori.adventure.text.Component;
import org.junit.jupiter.api.Test;

class CachingRendererTest {

    @Test
    void rendersDelegateOncePerGlyph() {
        AtomicInteger calls = new AtomicInteger();
        Renderer delegate = g -> {
            calls.incrementAndGet();
            return Component.text(g.id().value());
        };
        CachingRenderer renderer = new CachingRenderer(delegate);
        Glyph glyph = Glyph.of("menu_profile");

        Component first = renderer.render(glyph);
        Component second = renderer.render(glyph);

        assertSame(first, second);
        assertEquals(1, calls.get());
    }

    @Test
    void distinctGlyphsAreRenderedSeparately() {
        AtomicInteger calls = new AtomicInteger();
        Renderer delegate = g -> {
            calls.incrementAndGet();
            return Component.text(g.id().value());
        };
        CachingRenderer renderer = new CachingRenderer(delegate);

        renderer.render(Glyph.of("menu_profile"));
        renderer.render(Glyph.of("menu_shop"));

        assertEquals(2, calls.get());
    }
}