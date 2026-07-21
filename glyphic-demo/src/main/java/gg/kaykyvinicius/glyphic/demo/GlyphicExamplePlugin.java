package gg.kaykyvinicius.glyphic.demo;

import gg.kaykyvinicius.glyphic.paper.Glyphic;
import gg.kaykyvinicius.glyphic.paper.layout.YamlLayoutProvider;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Demonstration plugin. Not part of the library: it only shows how a Paper plugin
 * consumes the public API. The two calls below are the optional shift and layout
 * configuration; the library itself needs no initialization.
 */
public final class GlyphicExamplePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        saveResource("layouts/example.yml", false);

        Glyphic.shifts(getConfig().getConfigurationSection("shifts"));
        Glyphic.layouts(YamlLayoutProvider.fromFolder(new File(getDataFolder(), "layouts")));

        getCommand("menus").setExecutor(new MenusCommand());
    }
}