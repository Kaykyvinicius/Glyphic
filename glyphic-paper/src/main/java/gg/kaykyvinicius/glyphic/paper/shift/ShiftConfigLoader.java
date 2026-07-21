package gg.kaykyvinicius.glyphic.paper.shift;

import gg.kaykyvinicius.glyphic.shift.MapShiftResolver;
import gg.kaykyvinicius.glyphic.shift.ShiftResolver;
import org.bukkit.configuration.ConfigurationSection;

/**
 * Builds a {@link MapShiftResolver} from a Bukkit {@link ConfigurationSection}.
 *
 * <p>Expected layout (the {@code default} key sets the fallback shift):</p>
 * <pre>
 * shifts:
 *   default: 0
 *   menu_main: -8
 *   menu_example: -8
 * </pre>
 */
public final class ShiftConfigLoader {

    private static final String DEFAULT_KEY = "default";

    private ShiftConfigLoader() {
    }

    public static ShiftResolver load(ConfigurationSection section) {
        MapShiftResolver.Builder builder = MapShiftResolver.builder();
        if (section == null) {
            return builder.build();
        }
        for (String key : section.getKeys(false)) {
            if (DEFAULT_KEY.equals(key)) {
                builder.defaultShift(section.getInt(key));
            } else {
                builder.shift(key, section.getInt(key));
            }
        }
        return builder.build();
    }
}