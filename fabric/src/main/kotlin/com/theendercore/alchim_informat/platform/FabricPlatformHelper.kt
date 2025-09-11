package com.theendercore.alchim_informat.platform

import com.theendercore.alchim_informat.platform.services.IPlatformHelper
import net.fabricmc.loader.api.FabricLoader
import java.nio.file.Path

class FabricPlatformHelper : IPlatformHelper {
    override fun getPlatformName() = "Fabric"
    override fun isModLoaded(modId: String) = FabricLoader.getInstance().isModLoaded(modId)
    override fun isDevelopmentEnvironment() = FabricLoader.getInstance().isDevelopmentEnvironment
    override fun getGamePath(): Path = FabricLoader.getInstance().gameDir
}