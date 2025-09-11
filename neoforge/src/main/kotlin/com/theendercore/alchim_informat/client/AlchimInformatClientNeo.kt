package com.theendercore.alchim_informat.client

import com.theendercore.alchim_informat.AlchimInformat
import com.theendercore.alchim_informat.client.cmd.AIClientCommands
import net.neoforged.api.distmarker.Dist
import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent
import thedarkcolour.kotlinforforge.neoforge.forge.FORGE_BUS
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

@Mod(value = AlchimInformat.MODID, dist = [Dist.CLIENT])
class AlchimInformatClientNeo {
    init {
        FORGE_BUS.addListener(::regCommands)
        MOD_BUS.addListener(::onSetup)
        AlchimInformatClient.init()
    }
    private fun regCommands(event: RegisterClientCommandsEvent) {
        AIClientCommands.registerClientCommands(event.dispatcher, event.buildContext)
    }
    private fun onSetup(event: FMLClientSetupEvent) {
    }
}
