package gg.kaykyvinicius.glyphic.glyph;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.kyori.adventure.text.Component;

/**
 * Decorator that memoizes the {@link Component} produced for each {@link Glyph}.
 * Both keys and values are immutable, so results are shared safely across threads
 * and the delegate runs at most once per glyph. Thread-safe.
 */
public final class CachingRenderer implements Renderer {

    private final Renderer delegate;
    private final Map<Glyph, Component> cache = new ConcurrentHashMap<>();

    public CachingRenderer(Renderer delegate) {
        this.delegate = Objects.requireNonNull(delegate, "delegate");
    }

    @Override
    public Component render(Glyph glyph) {
        return cache.computeIfAbsent(glyph, delegate::render);
    }
}