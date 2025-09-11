package com.theendercore.alchim_informat

import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent
import net.neoforged.fml.event.lifecycle.FMLDedicatedServerSetupEvent
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

@Mod(AlchimInformat.MODID)
object AlchimInformatNeo {
    init {
        MOD_BUS.addListener(::onServerSetup)
        MOD_BUS.addListener(::onCommonSetup)
        AlchimInformat.init()
    }

    private fun onServerSetup(event: FMLDedicatedServerSetupEvent) {
    }

    private fun onCommonSetup(event: FMLCommonSetupEvent) {
    }
}