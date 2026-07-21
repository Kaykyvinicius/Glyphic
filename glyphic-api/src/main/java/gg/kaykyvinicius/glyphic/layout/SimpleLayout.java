package gg.kaykyvinicius.glyphic.layout;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Immutable, data-driven {@link Layout}. Built once (e.g. by a
 * {@link LayoutProvider} reading a file) and reused across openings.
 */
public final class SimpleLayout implements Layout {

    private static final int COLUMNS = 9;

    private final int rows;
    private final String glyph;
    private final Map<String, Region> regions;

    private SimpleLayout(int rows, String glyph, Map<String, Region> regions) {
        this.rows = rows;
        this.glyph = glyph;
        this.regions = Map.copyOf(regions);
    }

    @Override
    public int rows() {
        return rows;
    }

    @Override
    public int columns() {
        return COLUMNS;
    }

    @Override
    public Optional<String> glyph() {
        return Optional.ofNullable(glyph);
    }

    @Override
    public Optional<Region> region(String name) {
        return Optional.ofNullable(regions.get(name));
    }

    public static Builder builder(int rows) {
        return new Builder(rows);
    }

    public static final class Builder {

        private final int rows;
        private String glyph;
        private final Map<String, Region> regions = new HashMap<>();

        private Builder(int rows) {
            this.rows = rows;
        }

        public Builder glyph(String glyph) {
            this.glyph = glyph;
            return this;
        }

        public Builder button(String name, int slot, String glyph) {
            regions.put(name, Region.of(name, Set.of(slot), glyph));
            return this;
        }

        public Builder region(String name, Set<Integer> slots, String glyph) {
            regions.put(name, Region.of(name, slots, glyph));
            return this;
        }

        public SimpleLayout build() {
            return new SimpleLayout(rows, glyph, regions);
        }
    }
}