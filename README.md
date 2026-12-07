# UniversalEc

Open your ender chest anywhere: with the `/ec` command or by right-clicking with an ender chest in your hand.

Runs on Paper, Spigot, Bukkit and Folia 1.21+. The plugin is built against `folia-api` and declares `folia-supported: true`, so the same jar works on all of them. On Folia, commands and player events run on the region thread that owns the player, so no scheduler is needed.

## Commands and permissions

| Action        | Permission             | Short Description                                                              |
| :------------ | :--------------------- | :----------------------------------------------------------------------------- |
| /ec           | universalec.command.ec | When you type /ec, it opens an ender chest if you have one in your inventory.  |
| 'right click' | universalec.use.click  | Right-clicking in mid-air opens an ender chest.                                |
| /unec         | universalec.settings   | Opens the personal settings GUI.                                                |
| /unec reload  | universalec.admin      | Reloads the plugin configuration and localization.                             |

`/ec` also works as `/enderchest` and `/echest`; `/unec` as `/universalec`.

## Personal settings

`/unec` opens a GUI where every player can:

- turn the chat silent mode on or off (hides all plugin messages),
- choose the ender chest sound from a short list,
- change its volume (0.0-1.0) and pitch (0.5-2.0),
- disable the sound completely.

Settings are stored per player in `playerdata/<uuid>.yml`. Defaults for new players come from `config.yml`.

## Configuration

`config.yml` controls the language (`ru` or `en`), the default sound, and per-action silent mode. Messages live in `lang/ru.yml` and `lang/en.yml`, so you can translate the plugin without touching the code.

## Build

Requires Java 21.

```bash
./gradlew build
```

The jar is produced in `build/libs/`. Drop it into your server's `plugins/` folder.

## Changelog

- **1.3** - added the personal settings GUI (`/unec`) with chat silent mode, sound choice, volume, pitch and per-player storage in `playerdata/<uuid>.yml`, plus the new `universalec.settings` permission, while `/unec reload` stays admin-only.
