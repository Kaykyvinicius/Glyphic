package gg.kaykyvinicius.glyphic.paper;

import gg.kaykyvinicius.glyphic.glyph.CachingRenderer;
import gg.kaykyvinicius.glyphic.glyph.Glyph;
import gg.kaykyvinicius.glyphic.glyph.Renderer;
import gg.kaykyvinicius.glyphic.layout.LayoutProvider;
import gg.kaykyvinicius.glyphic.layout.MapLayoutProvider;
import gg.kaykyvinicius.glyphic.paper.glyph.NexoRenderer;
import gg.kaykyvinicius.glyphic.paper.shift.ShiftConfigLoader;
import gg.kaykyvinicius.glyphic.shift.MapShiftResolver;
import gg.kaykyvinicius.glyphic.shift.ShiftResolver;
import java.util.Objects;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.configuration.ConfigurationSection;

/**
 * Access point of the library. No initialization is required: everything works from the
 * classpath, using a lazily created default renderer. The only runtime requirement is
 * that Nexo is installed on the server.
 *
 * <p>Configuring shifts is optional. Without it every glyph uses shift {@code 0}; call
 * {@link #shifts} or {@link #shiftResolver} once (e.g. on startup) to enable offsets.</p>
 */
public final class Glyphic {

    private static volatile ShiftResolver shiftResolver = MapShiftResolver.builder().build();
    private static volatile Renderer renderer;
    private static volatile LayoutProvider layoutProvider = new MapLayoutProvider();

    private Glyphic() {
    }

    /** Optional: sets the provider used to resolve named layouts. */
    public static void layouts(LayoutProvider provider) {
        layoutProvider = Objects.requireNonNull(provider, "provider");
    }

    public static LayoutProvider layouts() {
        return layoutProvider;
    }

    /** Optional: sets the shift resolver used for offsets, rebuilding the renderer. */
    public static void shiftResolver(ShiftResolver resolver) {
        shiftResolver = Objects.requireNonNull(resolver, "resolver");
        renderer = null;
    }

    /** Optional: loads glyph shifts from a configuration section. */
    public static void shifts(ConfigurationSection section) {
        shiftResolver(ShiftConfigLoader.load(section));
    }

    public static Renderer renderer() {
        Renderer local = renderer;
        if (local == null) {
            synchronized (Glyphic.class) {
                local = renderer;
                if (local == null) {
                    local = new CachingRenderer(new NexoRenderer(shiftResolver));
                    renderer = local;
                }
            }
        }
        return local;
    }

    /** Escape hatch: renders a glyph directly into a raw Adventure {@link Component}. */
    public static Component render(Glyph glyph) {
        return renderer().render(glyph);
    }

    private static final MiniMessage GLYPHS = MiniMessage.builder()
            .tags(TagResolver.resolver(
                    com.nexomc.nexo.glyphs.GlyphTag.INSTANCE.getRESOLVER(),
                    com.nexomc.nexo.glyphs.ShiftTag.INSTANCE.getRESOLVER()))
            .build();

    /**
     * Advanced escape hatch: renders a raw glyph/shift string such as
     * {@code "<glyph:map><shift:-10><glyph:arrow_0>"} into a {@link Component}, composing
     * several glyphs and shifts. Enables things the higher-level API doesn't cover (HUDs).
     */
    public static Component render(String glyphs) {
        return GLYPHS.deserialize(glyphs);
    }
}