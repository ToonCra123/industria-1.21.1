# Industria

Industria is Mykull's industrial Minecraft mod for NeoForge on Minecraft 1.21.1. It adds a multiblock Blast Furnace, Blast Bricks, a Working Wrench, and crafting materials such as steel ingots and steel rods.

## Install

1. Set up a Minecraft 1.21.1 instance with Java 21 and NeoForge 21.1.266 or newer in the 21.1 series.
2. Place the Industria JAR in the instance's `mods` folder and launch Minecraft.

## Build from source

With JDK 21 installed, run these commands from the repository root:

```sh
bash gradlew build
bash gradlew runClient
```

The build puts the mod JAR in `build/libs/`. Use `runClient` to launch a development client. On Windows, use `gradlew.bat` in place of `bash gradlew`.

## License

Industria is licensed under the [GNU General Public License, version 3 only](LICENSE). The original NeoForge template files are covered by the [template's MIT notice](TEMPLATE_LICENSE.txt).
