package gg.kaykyvinicius.glyphic.paper.tag;

import gg.kaykyvinicius.glyphic.glyph.Glyph;
import gg.kaykyvinicius.glyphic.paper.Glyphic;
import java.util.Locale;
import java.util.Objects;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

/**
 * A Nexo glyph used as a text tag (chat prefix, nametag, tab list...). Turns a tag id
 * into a ready Adventure {@link Component}, optionally tinting the accompanying name with
 * the tag's color.
 */
public final class GlyphTag {

    private final Glyph glyph;
    private final TextColor color;

    private GlyphTag(Glyph glyph, TextColor color) {
        this.glyph = Objects.requireNonNull(glyph, "glyph");
        this.color = color;
    }

    public static GlyphTag of(String id) {
        return new GlyphTag(Glyph.of(id), null);
    }

    /** Sets the color applied to the name shown next to the tag. */
    public GlyphTag color(TextColor color) {
        return new GlyphTag(glyph, color);
    }

    /**
     * Sets the color by name ({@code "red"}, {@code "blue"}, {@code "aqua"}...) or by hex
     * ({@code "#FF5555"}). Names are the standard Minecraft color names.
     */
    public GlyphTag color(String color) {
        Objects.requireNonNull(color, "color");
        TextColor resolved = color.startsWith("#")
                ? TextColor.fromHexString(color)
                : NamedTextColor.NAMES.value(color.toLowerCase(Locale.ROOT));
        if (resolved == null) {
            throw new IllegalArgumentException(
                    "Unknown color '" + color + "'. Use a name (red, blue, aqua, gold...) or hex (#RRGGBB).");
        }
        return color(resolved);
    }

    /** The rendered tag glyph, ready to display. */
    public Component component() {
        return Glyphic.render(glyph);
    }

    /** The tag, a space, and the given text tinted with the tag color. */
    public Component name(Component text) {
        Component tinted = color != null ? text.colorIfAbsent(color) : text;
        return Component.empty().append(component()).append(Component.space()).append(tinted);
    }

    public Component name(String text) {
        return name(Component.text(text));
    }

    /**
     * Convenience: applies the tag to a player in chat, tab list and above the head.
     *
     * <p>Above-the-head display uses a scoreboard team, so this <b>may conflict</b> with
     * plugins that manage teams/tab (TAB, nametag plugins). On such servers use
     * {@link #name(Component)} and plug the result into your own system instead. The
     * above-head name color is limited to the 16 named colors (a Minecraft team limit).</p>
     */
    public void apply(Player player) {
        player.displayName(name(player.getName()));

        Scoreboard board = player.getScoreboard();
        String teamName = "gt_" + Integer.toHexString(glyph.id().value().hashCode() & 0xFFFF);
        Team team = board.getTeam(teamName);
        if (team == null) {
            team = board.registerNewTeam(teamName);
        }
        team.prefix(Component.empty().append(component()).append(Component.space()));
        if (color != null) {
            team.color(NamedTextColor.nearestTo(color));
        }
        team.addEntry(player.getName());
    }
}
