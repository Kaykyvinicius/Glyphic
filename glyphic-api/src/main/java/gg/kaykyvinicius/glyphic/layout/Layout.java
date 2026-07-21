package gg.kaykyvinicius.glyphic.layout;

import java.util.Optional;

/**
 * The visual structure of a menu, decoupled from its logic. Developers refer to named
 * regions instead of coordinates, so moving a button is a layout change, not a code
 * change.
 *
 * <p>Extension point: today a numeric {@link GridLayout} and a data-driven
 * {@link SimpleLayout} exist; tomorrow a layout loaded from YAML/JSON/an editor
 * simply implements this interface.</p>
 */
public interface Layout {

    int rows();

    int columns();

    default int size() {
        return rows() * columns();
    }

    /** The background glyph id of the menu, if the layout defines one. */
    Optional<String> glyph();

    /** The region with the given name, if defined. */
    Optional<Region> region(String name);
}