package com.theendercore.alchim_informat.client

import com.mojang.blaze3d.platform.InputConstants
import com.theendercore.alchim_informat.client.screen.EffectScreen
import com.theendercore.alchim_informat.client.utils.sendSystemMessage
import com.theendercore.alchim_informat.platform.Services
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft

object AIKeys {
    val testKey = KeyMapping("test", InputConstants.UNKNOWN.value, "test")

    fun init() {
        Services.PLATFORM.registerKeyBinding(testKey, ::handleKeyBinds);
    }

    fun handleKeyBinds(client: Minecraft) {
        if (!testKey.isDown) return
        client.setScreen(EffectScreen())
    }

}