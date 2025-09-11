package com.theendercore.alchim_informat.platform

import com.theendercore.alchim_informat.platform.services.IPlatformHelper
import net.neoforged.fml.ModList
import net.neoforged.fml.loading.FMLLoader
import java.nio.file.Path

class NeoForgePlatformHelper : IPlatformHelper {
    override fun getPlatformName()  = "NeoForge"
    override fun isModLoaded(modId: String) = ModList.get().isLoaded(modId)
    override fun isDevelopmentEnvironment() = !FMLLoader.isProduction()
    override fun getGamePath(): Path = FMLLoader.getGamePath()
}