package gg.kaykyvinicius.glyphic.paper.hud;

import com.nexomc.nexo.glyphs.GlyphTag;
import com.nexomc.nexo.glyphs.ShiftTag;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * A transient on-screen message anchored to the top of the screen. Ideal for kill feeds
 * and notifications.
 *
 * <p>Use {@code icon} + {@code text} for a simple message, or {@code content} for a fully
 * composed {@link Component} (e.g. a background glyph with text on top). Positioning is
 * anchor + offset (Minecraft has no screen-coordinate API): {@code shift} moves it
 * horizontally and {@code down} pushes it lower with empty spacer lines. Exact placement
 * depends on the client's GUI scale. Auto-hides after its duration, hence the {@link Plugin}.</p>
 */
public final class Hud {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.builder()
            .tags(TagResolver.resolver(GlyphTag.INSTANCE.getRESOLVER(), ShiftTag.INSTANCE.getRESOLVER()))
            .build();

    private final Component content;
    private final String icon;
    private final Component text;
    private final int shift;
    private final int down;
    private final Duration duration;

    private Hud(Component content, String icon, Component text, int shift, int down, Duration duration) {
        this.content = content;
        this.icon = icon;
        this.text = Objects.requireNonNull(text, "text");
        this.shift = shift;
        this.down = Math.max(0, down);
        this.duration = Objects.requireNonNull(duration, "duration");
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Shows the message to the player and hides it after the configured duration. */
    public void show(Plugin plugin, Player player) {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(player, "player");

        List<BossBar> bars = new ArrayList<>(down + 1);
        for (int i = 0; i < down; i++) {
            BossBar spacer = bar(Component.empty());
            player.showBossBar(spacer);
            bars.add(spacer);
        }
        BossBar contentBar = bar(content());
        player.showBossBar(contentBar);
        bars.add(contentBar);

        long ticks = Math.max(1L, duration.toMillis() / 50L);
        Bukkit.getScheduler().runTaskLater(plugin, () -> bars.forEach(player::hideBossBar), ticks);
    }

    private static BossBar bar(Component title) {
        return BossBar.bossBar(title, 1.0f, BossBar.Color.WHITE, BossBar.Overlay.PROGRESS);
    }

    private Component content() {
        if (content != null) {
            return content;
        }
        if (icon == null) {
            return text;
        }
        return MINI_MESSAGE.deserialize("<shift:" + shift + "><glyph:" + icon + ">")
                .append(Component.space())
                .append(text);
    }

    public static final class Builder {

        private Component content;
        private String icon;
        private Component text = Component.empty();
        private int shift = 0;
        private int down = 0;
        private Duration duration = Duration.ofSeconds(3);

        private Builder() {
        }

        /** Fully composed content; overrides {@link #icon}/{@link #text}/{@link #shift}. */
        public Builder content(Component content) {
            this.content = content;
            return this;
        }

        public Builder icon(String glyphId) {
            this.icon = glyphId;
            return this;
        }

        public Builder text(Component text) {
            this.text = text;
            return this;
        }

        public Builder text(String text) {
            this.text = Component.text(text);
            return this;
        }

        /** Horizontal offset in pixels ({@code +} = right). Tune for your GUI scale. */
        public Builder shift(int pixels) {
            this.shift = pixels;
            return this;
        }

        /** Pushes the message down by this many empty (invisible) lines. */
        public Builder down(int lines) {
            this.down = lines;
            return this;
        }

        public Builder duration(Duration duration) {
            this.duration = duration;
            return this;
        }

        public Hud build() {
            return new Hud(content, icon, text, shift, down, duration);
        }

        public void show(Plugin plugin, Player player) {
            build().show(plugin, player);
        }
    }
}
