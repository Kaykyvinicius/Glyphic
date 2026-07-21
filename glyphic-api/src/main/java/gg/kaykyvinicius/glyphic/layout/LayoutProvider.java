package gg.kaykyvinicius.glyphic.layout;

import java.util.Optional;

/**
 * Source of {@link Layout}s by id. The abstraction that keeps the origin of a layout
 * (YAML, JSON, database, a visual editor) invisible to the rest of the library.
 */
@FunctionalInterface
public interface LayoutProvider {

    Optional<Layout> layout(String id);
}