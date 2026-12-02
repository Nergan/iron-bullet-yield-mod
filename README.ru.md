# Iron Bullet Yield

**[English](README.md)** · **[Русский](README.ru.md)**

Мод для **Minecraft 1.21.1** на **NeoForge**. Он меняет один рецепт [Iron's Arms 'n Artifice](https://modrinth.com/mod/irons-artifice): железный слиток над чёрным порохом. Серверная настройка задаёт, сколько пуль даёт этот крафт. По умолчанию 64. Медный рецепт остаётся на 4.

Свой код мода — [MPL-2.0](LICENSE). Iron's Artifice, Iron's Lib и Kotlin for Forge в jar не входят.

## Настройка

NeoForge пишет `world/serverconfig/ironbulletyield-server.toml` для каждого мира.

- `bullets.iron_bullet_count` — сколько предметов даёт рецепт `irons_artifice:bullet_from_iron`. Допустимы значения от 1 до 64. По умолчанию 64.

Число ставится, когда сервер закончил загрузку данных, и снова после перезагрузки датапаков. Игроки получают уже изменённый рецепт с сервера.

Нужен NeoForge **21.1.221** или новее. Сборка Aeronautics использует **21.1.268**. Нужны Iron's Arms 'n Artifice **1.21.1-1.2.0** или новее и Kotlin for Forge **5.8** или новее. Сборки Fabric нет: пак, для которого написан мод, только на NeoForge.
