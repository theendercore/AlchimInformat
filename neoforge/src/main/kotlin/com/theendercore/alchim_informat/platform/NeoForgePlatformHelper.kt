package com.theendercore.alchim_informat.platform

import com.theendercore.alchim_informat.client.utils.mc
import com.theendercore.alchim_informat.platform.services.IPlatformHelper
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.neoforged.fml.ModList
import net.neoforged.fml.loading.FMLLoader
import net.neoforged.neoforge.client.event.ClientTickEvent
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent
import thedarkcolour.kotlinforforge.neoforge.forge.FORGE_BUS
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS
import java.nio.file.Path
import java.util.function.Consumer

class NeoForgePlatformHelper : IPlatformHelper {
    override fun getPlatformName() = "NeoForge"
    override fun isModLoaded(modId: String) = ModList.get().isLoaded(modId)
    override fun isDevelopmentEnvironment() = !FMLLoader.isProduction()
    override fun getGamePath(): Path = FMLLoader.getGamePath()
    override fun registerKeyBinding(keyBinding: KeyMapping, action: Consumer<Minecraft>) {
        MOD_BUS.addListener<RegisterKeyMappingsEvent> { it.register(keyBinding) }
        FORGE_BUS.addListener<ClientTickEvent.Post> { action.accept(mc()) }
    }
}