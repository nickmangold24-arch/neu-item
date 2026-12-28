# ItemControl — Fabric 1.21.11

Server-side Fabric mod. It lets operators disable an item globally: recipes producing that item are blocked and any dropped entity of that item is immediately removed. This also removes mob drops of the disabled item and prevents players from picking it up. Nether and End can be disabled independently.

## Commands
All commands require permission level 2 (OP):

```text
/itemcontrol item minecraft:diamond off
/itemcontrol item minecraft:diamond on
/itemcontrol dimension nether off
/itemcontrol dimension nether on
/itemcontrol dimension end off
/itemcontrol dimension end on
/itemcontrol list
```

Use the full registry ID, e.g. `minecraft:nether_star` or `minecraft:elytra`.

## Build
- Java 21
- Gradle 8.14 or newer
- Minecraft 1.21.11
- Fabric Loader 0.18.1+
- Fabric API 0.141.1+1.21.11

Run on Windows:

```bat
gradle build
```

The resulting mod JAR is in `build/libs/`.

## Notes
- Item disabling is global and applies to all item entities, not only mob drops. This is intentional so disabled items cannot be obtained by dropping them, throwing them, or picking them up.
- The recipe hook blocks crafting results. Recipe viewers may still display the recipe depending on the client-side recipe viewer.
- Disabling a dimension blocks dimension transfers and moves players already in that dimension to the Overworld. Re-enable it with the matching `on` command.
- This project uses official Mojang mappings, which Fabric recommends for 1.21.11. See the Fabric 1.21.11 setup reference: https://github.com/FabricMC/fabric-docs/blob/main/reference/1.21.11/build.gradle
