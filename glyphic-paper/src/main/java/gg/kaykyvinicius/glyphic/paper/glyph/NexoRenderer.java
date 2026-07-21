package gg.kaykyvinicius.glyphic.paper.glyph;

import com.nexomc.nexo.glyphs.GlyphTag;
import com.nexomc.nexo.glyphs.ShiftTag;
import gg.kaykyvinicius.glyphic.glyph.Glyph;
import gg.kaykyvinicius.glyphic.glyph.Renderer;
import gg.kaykyvinicius.glyphic.shift.ShiftResolver;
import java.util.Objects;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

/**
 * {@link Renderer} backed by Nexo's MiniMessage tags. Parses the full
 * {@code <shift:n><glyph:id>} string through Nexo's own glyph and shift resolvers -- the
 * shift only produces the offset when it sits directly before the glyph, so the two are
 * always rendered together (exactly what Nexo does for item names).
 */
public final class NexoRenderer implements Renderer {

    private final ShiftResolver shiftResolver;
    private final MiniMessage miniMessage;

    public NexoRenderer(ShiftResolver shiftResolver) {
        this.shiftResolver = Objects.requireNonNull(shiftResolver, "shiftResolver");
        this.miniMessage = MiniMessage.builder()
                .tags(TagResolver.resolver(
                        GlyphTag.INSTANCE.getRESOLVER(),
                        ShiftTag.INSTANCE.getRESOLVER()))
                .build();
    }

    @Override
    public Component render(Glyph glyph) {
        String id = glyph.id().value();
        int shift = shiftResolver.resolve(id);
        String mini = shift == 0
                ? "<glyph:" + id + ">"
                : "<shift:" + shift + "><glyph:" + id + ">";
        return miniMessage.deserialize(mini);
    }
}
