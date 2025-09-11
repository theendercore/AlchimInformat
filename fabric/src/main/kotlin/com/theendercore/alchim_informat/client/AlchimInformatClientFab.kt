package com.theendercore.alchim_informat.client

import com.theendercore.alchim_informat.client.cmd.AIClientCommands
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback

object AlchimInformatClientFab : ClientModInitializer {
    override fun onInitializeClient() {
        AlchimInformatClient.init()
        ClientCommandRegistrationCallback.EVENT.register(AIClientCommands::registerClientCommands)
    }
}