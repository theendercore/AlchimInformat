package com.theendercore.alchim_informat

import net.fabricmc.api.ModInitializer

object AlchimInformatFab: ModInitializer {
    override fun onInitialize() {
        AlchimInformat.init()
    }
}