package gg.kaykyvinicius.glyphic.shift;

import java.util.HashMap;
import java.util.Map;

/**
 * {@link ShiftResolver} backed by a fixed {@code glyphId -> shift} map, built via
 * {@link #builder()}. The internal map is copied as immutable, so instances are
 * thread-safe and reusable. Unmapped ids fall back to a configurable default.
 */
public final class MapShiftResolver implements ShiftResolver {

    private final Map<String, Integer> shifts;
    private final int defaultShift;

    private MapShiftResolver(Map<String, Integer> shifts, int defaultShift) {
        this.shifts = Map.copyOf(shifts);
        this.defaultShift = defaultShift;
    }

    @Override
    public int resolve(String glyphId) {
        return shifts.getOrDefault(glyphId, defaultShift);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private final Map<String, Integer> shifts = new HashMap<>();
        private int defaultShift = 0;

        private Builder() {
        }

        public Builder shift(String glyphId, int shift) {
            shifts.put(glyphId, shift);
            return this;
        }

        public Builder defaultShift(int defaultShift) {
            this.defaultShift = defaultShift;
            return this;
        }

        public MapShiftResolver build() {
            return new MapShiftResolver(shifts, defaultShift);
        }
    }
}