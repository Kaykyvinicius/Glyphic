<h1 align="center">Glyphic</h1>

<p align="center">
  A modern framework for building <b>glyph-based interfaces</b> on Paper.<br>
  You draw the image in Nexo — Glyphic turns it into a fully functional menu.
</p>

<p align="center">
  <img alt="License" src="https://img.shields.io/badge/license-MIT-blue">
  <img alt="Java" src="https://img.shields.io/badge/Java-21-orange">
  <img alt="Paper" src="https://img.shields.io/badge/Paper-1.21%2B-brightgreen">
</p>

---

## What is Glyphic?

Nexo lets you register a PNG as a glyph. Glyphic turns that glyph into a working menu:
it handles the shift/alignment, the rendering, the clicks and the layout — so you only
think about **which image you drew, which buttons it has, and what each button does**.

No `MiniMessage`, no `<glyph:>`, no `<shift:>`, no `ItemStack`, no Triumph GUI. Just glyphs and logic.

## Installation

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.kaykyvinicius:glyphic-paper:1.0.0")
}
```

Glyphic is a **library** — shade it into your plugin (it is not a server plugin).

## Example

```java
GlyphMenu.builder()
    .glyph("main_menu")
    .clickable(20, click -> click.player().sendMessage("Clicked!"))
    .open(player);
```

## Layout example

Move a button? Change the layout file — not your code.

```java
GlyphMenu.builder()
    .layout("shop")
    .button("buy",  click -> buy(click.player()))
    .button("back", click -> MainMenu.open(click.player()))
    .open(player);
```

```yaml
# layouts/shop.yml
rows: 6
glyph: shop_menu
buttons:
  buy:  { slot: 20, glyph: buy_button }
  back: { slot: 49, glyph: back_button }
```

## Features

- ✔ Nexo integration
- ✔ Built on Triumph GUI
- ✔ File-based layouts (visual and logic separated)
- ✔ Automatic glyph positioning (shift)
- ✔ Dynamic menus (live item updates)
- ✔ Reusable components (`Buttons.close()`, `back()`, `next()`, `previous()`)
- ✔ Type-safe, fluent API
- ✔ Zero plugin installation — just a dependency

## Requirements

- Paper **1.21+**
- **Nexo** installed on the server (provides the glyphs at runtime)
- Java **21**

## Setup (in your plugin)

1. Shade Glyphic into your plugin and exclude Adventure (Paper already provides it):

```kotlin
tasks.shadowJar {
    dependencies { exclude(dependency("net.kyori:.*:.*")) }
}
```

2. (Optional) Configure shifts and layouts once on startup — no `Plugin` required:

```java
Glyphic.shifts(getConfig().getConfigurationSection("shifts"));
Glyphic.layouts(YamlLayoutProvider.fromFolder(new File(getDataFolder(), "layouts")));
```

That's it — `GlyphMenu.builder()` works from the classpath.

## License

[MIT](LICENSE) © 2026 Kayky Vinicius

> Not affiliated with or endorsed by NexoMC or TriumphTeam.
