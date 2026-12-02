package com.ironbulletyield.mod

import net.minecraft.resources.ResourceLocation
import net.minecraft.server.MinecraftServer
import net.minecraft.world.item.crafting.ShapedRecipe
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.fml.config.ModConfig
import net.neoforged.neoforge.common.NeoForge
import net.neoforged.neoforge.event.TagsUpdatedEvent
import net.neoforged.neoforge.event.server.ServerStartedEvent
import net.neoforged.neoforge.server.ServerLifecycleHooks
import org.slf4j.Logger
import org.slf4j.LoggerFactory

@Mod(IronBulletYieldMod.MOD_ID)
class IronBulletYieldMod(
    @Suppress("unused") modEventBus: IEventBus,
    modContainer: ModContainer,
) {
    init {
        modContainer.registerConfig(ModConfig.Type.SERVER, IronBulletYieldConfig.spec)
        NeoForge.EVENT_BUS.addListener(TagsUpdatedEvent::class.java) { event ->
            if (event.updateCause != TagsUpdatedEvent.UpdateCause.SERVER_DATA_LOAD) {
                return@addListener
            }
            val server = ServerLifecycleHooks.getCurrentServer() ?: return@addListener
            apply(server)
        }
        NeoForge.EVENT_BUS.addListener(ServerStartedEvent::class.java) { event ->
            apply(event.server)
        }
    }

    companion object {
        const val MOD_ID = "ironbulletyield"
        const val RECIPE = "irons_artifice:bullet_from_iron"
        val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

        fun apply(server: MinecraftServer) {
            val id = ResourceLocation.parse(RECIPE)
            val holder = server.recipeManager.byKey(id).orElse(null)
            if (holder == null) {
                LOGGER.warn("Recipe {} is missing.", RECIPE)
                return
            }
            val recipe = holder.value()
            if (recipe !is ShapedRecipe) {
                LOGGER.warn("Recipe {} is not a shaped recipe.", RECIPE)
                return
            }
            val count = IronBulletYieldConfig.ironBulletCount.get()
            val result = recipe.getResultItem(server.registryAccess())
            if (result.isEmpty || result.count == count) {
                return
            }
            result.count = count
            LOGGER.info("Iron over blackpowder crafts {} bullets.", count)
        }
    }
}
