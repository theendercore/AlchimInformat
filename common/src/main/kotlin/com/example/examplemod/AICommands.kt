package com.example.examplemod

import com.mojang.brigadier.CommandDispatcher
import com.mojang.brigadier.arguments.BoolArgumentType
import com.mojang.brigadier.builder.LiteralArgumentBuilder.literal
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import net.minecraft.client.Minecraft
import net.minecraft.commands.CommandBuildContext
import net.minecraft.commands.SharedSuggestionProvider

object AICommands {
    fun <T : SharedSuggestionProvider> registerClientCommands(
        dispatcher: CommandDispatcher<T>,
        buildContext: CommandBuildContext,
    ) {
        val minecraft = Minecraft.getInstance()
        val player = minecraft.player

        val alif = literal<T>("subtle_effects").build()
        dispatcher.root.addChild(alif)

    }
}