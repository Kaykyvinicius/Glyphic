package gg.kaykyvinicius.glyphic.layout;

import java.util.Optional;

/**
 * Default numeric layout: a chest grid of {@code rows} × 9 with no named regions.
 * Used when a menu is positioned purely by slot indices.
 */
public final class GridLayout implements Layout {

    private static final int COLUMNS = 9;
    private static final int MIN_ROWS = 1;
    private static final int MAX_ROWS = 6;

    private final int rows;

    public GridLayout(int rows) {
        if (rows < MIN_ROWS || rows > MAX_ROWS) {
            throw new IllegalArgumentException("rows must be between " + MIN_ROWS + " and " + MAX_ROWS);
        }
        this.rows = rows;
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
        return Optional.empty();
    }

    @Override
    public Optional<Region> region(String name) {
        return Optional.empty();
    }
}