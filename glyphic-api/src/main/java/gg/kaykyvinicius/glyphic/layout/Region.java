package gg.kaykyvinicius.glyphic.layout;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * A named area of a menu: one or more slots, plus an optional default glyph. A button
 * is simply a region with a single slot.
 *
 * @param name  the region name developers refer to
 * @param slots the inventory slots the region occupies
 * @param glyph the glyph id assigned to the region by the layout, if any
 */
public record Region(String name, Set<Integer> slots, Optional<String> glyph) {

    public Region {
        Objects.requireNonNull(name, "name");
        slots = Set.copyOf(slots);
        Objects.requireNonNull(glyph, "glyph");
    }

    public static Region of(String name, Set<Integer> slots, String glyph) {
        return new Region(name, slots, Optional.ofNullable(glyph));
    }
}