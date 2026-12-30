# Localized Fishing Tables (UNOFFICIAL)

Minecraft 1.21.1 Fabric adaptation of [LocalizedFishingTables](https://modrinth.com/datapack/localizedfishingtables) by Rhythmic and Peashooter101. Uses the [vanilla biome set](https://github.com/ADHDMC/LocalizedFishingTables/tree/25429cd31a781d5f0982b2d81d0e8b12e4e84f23/vanilla) under MIT. The Pale Garden and its items are excluded because they do not exist in 1.21.1.

Install alongside Fabric API on a server or in singleplayer. Run /fishbiome to inspect the biome and fishing groups at your feet. The actual catch uses the bobber location, which may be across a biome boundary. The shared fallback remains eligible in every biome. This mod replaces minecraft:gameplay/fishing and can conflict with packs changing that same table. This build targets vanilla biomes and does not include the separate Terralith pack.

Build with JDK 21 and Gradle 8.14.3 using gradle build. To customize loot, override the JSON resources under data/simplexity/loot_table/gameplay/fishing in a higher priority data pack and reload.

AI tools assisted with adaptation, testing and documentation.
