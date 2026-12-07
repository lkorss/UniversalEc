# UniversalEc

Open your ender chest anywhere: with the `/ec` command or by right-clicking with an ender chest in your hand.

Runs on Paper, Spigot, Bukkit and Folia 1.21+. The plugin is built against `folia-api` and declares `folia-supported: true`, so the same jar works on all of them. On Folia, commands and player events run on the region thread that owns the player, so no scheduler is needed.

## Commands and permissions

| Action        | Permission             | Short Description                                                             |
| :------------ | :--------------------- | :---------------------------------------------------------------------------- |
| /ec           | universalec.command.ec | When you type /ec, it opens an ender chest if you have one in your inventory. |
| 'right click' | universalec.use.click  | Right-clicking in mid-air opens an ender chest.                               |
| /unec reload  | universalec.admin      | Reloads the plugin configuration and localization.                            |

`/ec` also works as `/enderchest` and `/echest`; `/unec` as `/universalec`.

## Configuration

`config.yml` controls the language (`ru` or `en`), the opening sound, and silent mode for each action. Messages live in `lang/ru.yml` and `lang/en.yml`, so you can translate the plugin without touching the code.

## Build

Requires Java 21.

```bash
./gradlew build
```

The jar is produced in `build/libs/`. Drop it into your server's `plugins/` folder.
