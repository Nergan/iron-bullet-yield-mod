# Iron Bullet Yield

**[English](README.md)** · **[Русский](README.ru.md)**

A **Minecraft 1.21.1** mod for **NeoForge**. It changes one recipe from [Iron's Arms 'n Artifice](https://modrinth.com/mod/irons-artifice): an iron ingot above blackpowder. A server setting chooses how many bullets that craft gives. The default is 64. The copper recipe stays at 4.

The mod's own code is [MPL-2.0](LICENSE). Iron's Artifice, Iron's Lib, and Kotlin for Forge are not inside the jar.

## Setting

NeoForge writes `world/serverconfig/ironbulletyield-server.toml` for each world.

- `bullets.iron_bullet_count` — result count of `irons_artifice:bullet_from_iron`. Allowed values are 1 through 64. The default is 64.

The value is applied when the server finishes loading data, and again after a datapack reload. Players receive the updated recipe from the server.

NeoForge **21.1.221** or newer is required. The Aeronautics pack uses **21.1.268**. Iron's Arms 'n Artifice **1.21.1-1.2.0** or newer and Kotlin for Forge **5.8** or newer are required. There is no Fabric build: the pack this mod was written for is NeoForge only.
