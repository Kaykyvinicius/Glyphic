package gg.kaykyvinicius.glyphic.glyph;

import java.util.regex.Pattern;

/**
 * Validated identifier of a Nexo glyph. Immutable and safe as a cache key.
 *
 * @param value the raw glyph id as registered in Nexo
 */
public record GlyphId(String value) {

    private static final Pattern VALID = Pattern.compile("[a-zA-Z0-9_./-]+");

    public GlyphId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Glyph id must not be null or blank");
        }
        if (!VALID.matcher(value).matches()) {
            throw new IllegalArgumentException(
                    "Invalid glyph id '" + value + "': allowed characters are [a-zA-Z0-9_./-]");
        }
    }

    public static GlyphId of(String value) {
        return new GlyphId(value);
    }

    @Override
    public String toString() {
        return value;
    }
}