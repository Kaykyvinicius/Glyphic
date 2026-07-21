package gg.kaykyvinicius.glyphic.layout;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory {@link LayoutProvider}. Serves as a registry that other providers (such as a
 * YAML loader) can populate.
 */
public final class MapLayoutProvider implements LayoutProvider {

    private final Map<String, Layout> layouts = new ConcurrentHashMap<>();

    public MapLayoutProvider register(String id, Layout layout) {
        layouts.put(Objects.requireNonNull(id, "id"), Objects.requireNonNull(layout, "layout"));
        return this;
    }

    @Override
    public Optional<Layout> layout(String id) {
        return Optional.ofNullable(layouts.get(id));
    }
}