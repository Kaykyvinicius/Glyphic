package gg.kaykyvinicius.glyphic.paper.layout;

import gg.kaykyvinicius.glyphic.layout.LayoutProvider;
import gg.kaykyvinicius.glyphic.layout.MapLayoutProvider;
import gg.kaykyvinicius.glyphic.layout.Layout;
import gg.kaykyvinicius.glyphic.layout.SimpleLayout;
import java.io.File;
import java.util.HashSet;
import java.util.Optional;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * {@link LayoutProvider} that reads layouts from YAML. One concrete source among many the
 * abstraction allows; the rest of the library is unaware of the format.
 *
 * <p>Expected file (e.g. {@code layouts/example.yml}, id = {@code example}):</p>
 * <pre>
 * rows: 6
 * glyph: menu_example
 * buttons:
 *   one:  { slot: 20, glyph: button_one }
 *   back: { slot: 49, glyph: back }
 * regions:
 *   content: { slots: [10, 11, 12, 13, 14, 15, 16] }
 * </pre>
 */
public final class YamlLayoutProvider implements LayoutProvider {

    private static final int DEFAULT_ROWS = 6;

    private final MapLayoutProvider delegate = new MapLayoutProvider();

    private YamlLayoutProvider() {
    }

    /** Loads every {@code *.yml} file in the folder, using each file name as the layout id. */
    public static YamlLayoutProvider fromFolder(File folder) {
        YamlLayoutProvider provider = new YamlLayoutProvider();
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".yml"));
        if (files != null) {
            for (File file : files) {
                String id = file.getName().substring(0, file.getName().length() - ".yml".length());
                provider.load(id, YamlConfiguration.loadConfiguration(file));
            }
        }
        return provider;
    }

    private void load(String id, ConfigurationSection config) {
        SimpleLayout.Builder builder = SimpleLayout.builder(config.getInt("rows", DEFAULT_ROWS));

        String background = config.getString("glyph");
        if (background != null) {
            builder.glyph(background);
        }

        ConfigurationSection buttons = config.getConfigurationSection("buttons");
        if (buttons != null) {
            for (String name : buttons.getKeys(false)) {
                ConfigurationSection button = buttons.getConfigurationSection(name);
                if (button != null) {
                    builder.button(name, button.getInt("slot"), button.getString("glyph"));
                }
            }
        }

        ConfigurationSection regions = config.getConfigurationSection("regions");
        if (regions != null) {
            for (String name : regions.getKeys(false)) {
                ConfigurationSection region = regions.getConfigurationSection(name);
                if (region != null) {
                    builder.region(name, new HashSet<>(region.getIntegerList("slots")), region.getString("glyph"));
                }
            }
        }

        delegate.register(id, builder.build());
    }

    @Override
    public Optional<Layout> layout(String id) {
        return delegate.layout(id);
    }
}