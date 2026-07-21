package gg.kaykyvinicius.glyphic.shift;

/**
 * Strategy that resolves the horizontal shift (in pixels) of a glyph.
 *
 * <p>Extension point that hides offset computation from callers. Operates on the raw
 * id ({@link String}) to keep this package independent from the rest of the domain
 * and to match configuration keys directly.</p>
 */
@FunctionalInterface
public interface ShiftResolver {

    int resolve(String glyphId);
}