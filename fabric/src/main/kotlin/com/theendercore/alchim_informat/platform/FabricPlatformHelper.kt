package com.theendercore.alchim_informat.platform

import com.theendercore.alchim_informat.platform.services.IPlatformHelper
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import java.nio.file.Path
import java.util.function.Consumer

class FabricPlatformHelper : IPlatformHelper {
    override fun getPlatformName() = "Fabric"
    override fun isModLoaded(modId: String) = FabricLoader.getInstance().isModLoaded(modId)
    override fun isDevelopmentEnvironment() = FabricLoader.getInstance().isDevelopmentEnvironment
    override fun getGamePath(): Path = FabricLoader.getInstance().gameDir
    override fun registerKeyBinding(keyBinding: KeyMapping, action: Consumer<Minecraft>) {
        KeyBindingHelper.registerKeyBinding(keyBinding)
        ClientTickEvents.END_CLIENT_TICK.register(action::accept)
    }
}