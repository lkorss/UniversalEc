# UniversalEc

Open your ender chest anywhere: with the `/ec` command or by right-clicking with an ender chest in your hand.

Supports Paper, Spigot and Bukkit 1.21+. A Folia build lives in the [`folia`](https://github.com/lkorss/UniversalEc/tree/folia) branch.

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
