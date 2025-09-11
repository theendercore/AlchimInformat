package com.theendercore.alchim_informat.client.cmd

import com.mojang.brigadier.CommandDispatcher
import com.mojang.brigadier.arguments.ArgumentType
import com.mojang.brigadier.arguments.StringArgumentType
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.tree.CommandNode
import com.ssblur.alchimiae.alchemy.ClientAlchemyHelper
import com.theendercore.alchim_informat.AlchimInformat.getIngredients
import com.theendercore.alchim_informat.client.utils.getAllKnowEffects
import com.theendercore.alchim_informat.client.utils.isUnknown
import com.theendercore.alchim_informat.client.utils.sendSystemMessage
import com.theendercore.alchim_informat.platform.Services
import com.theendercore.alchim_informat.utils.text
import net.minecraft.commands.CommandBuildContext
import net.minecraft.commands.SharedSuggestionProvider
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation

object AIClientCommands {
    fun literal(string: String): LiteralArgumentBuilder<SharedSuggestionProvider> =
        LiteralArgumentBuilder.literal(string)

    fun <T : Any> argument(name: String, type: ArgumentType<T>): RequiredArgumentBuilder<SharedSuggestionProvider, T> =
        RequiredArgumentBuilder.argument(name, type)

    fun <T : SharedSuggestionProvider> registerClientCommands(
        dispatcher: CommandDispatcher<T>,
        ctx: CommandBuildContext,
    ) {
        val alif = literal("alif").build()
        dispatcher.root.addChild(alif as CommandNode<T>)

        val missing = literal("missing").executes(::missing).build()
        alif.addChild(missing)

        val contains = literal("contains").build()
        alif.addChild(contains)

        val potionId = argument("id", StringArgumentType.greedyString())
            .suggests { context, builder ->
                BuiltInRegistries.MOB_EFFECT.keySet()
                    .filter { it.toString().lowercase().contains(builder.remainingLowerCase) }
                    .forEach { builder.suggest(it.toString().lowercase()) }

                builder.buildFuture()
            }
            .executes { contains(it, ResourceLocation.parse(StringArgumentType.getString(it, "id"))) }
            .build()
        contains.addChild(potionId)


        val optimalItems = literal("optimal").executes(::optimalItems).build()
        alif.addChild(optimalItems)

        val knowEffects = literal("know_effects").executes(::knowEffects).build()
        alif.addChild(knowEffects)

        val spreadsheet = literal("spreadsheet").executes(::spreadsheet).build()
        alif.addChild(spreadsheet)


        val test = literal("test").executes { 1 }.build()
        alif.addChild(test)
    }

    private fun spreadsheet(it: CommandContext<SharedSuggestionProvider>): Int {
        val src = it.source

        val tag = getIngredients()?.map { it.value() }
        if (tag == null) {
            sendSystemMessage(text("No ingredients found!"))
            return 0
        }
        val effects = BuiltInRegistries.MOB_EFFECT.holders().toList()

        val file = Services.PLATFORM.getGamePath().resolve("ai_export.csv").toFile()
        if (file.exists()) file.delete()


        var text = "[Item],[1],[2],[3],[4]"
        var hasLooped = false

        val map = tag.sortedBy { it.defaultInstance.hoverName.string }.associateWith { ClientAlchemyHelper.get(it) }

        for ((item, known) in map) {
            text += "\n${item.defaultInstance.hoverName.string}"
            if (known != null) {
                for (effect in known.sortedBy { it.toString() }) {
                    val name = effects.find { it.key().location() == effect }?.value()?.displayName?.string ?: " "
                    text += ",$name"
                }
            } else text += ", , , , "
        }

        file.writeText(text)
        sendSystemMessage(text("Exported to file!"))
        return 1
    }

    private fun knowEffects(it: CommandContext<SharedSuggestionProvider>): Int {
        val src = it.source
        val effects = getAllKnowEffects()
        if (effects.isEmpty()) {
            sendSystemMessage(text("No effects known"))
            return 0
        }

        sendSystemMessage(text("All know effects:"))
        for (effect in effects) {
            sendSystemMessage(text(" - ").append(effect.displayName))
        }

        return 1
    }

    private fun contains(it: CommandContext<SharedSuggestionProvider>, id: ResourceLocation): Int {
        val src = it.source

        val tag = getIngredients()
        if (tag == null) {
            sendSystemMessage(text("No ingredients found!"))
            return 0
        }

        sendSystemMessage(text("Items that have the [$id] effect: "))
        for (item in tag.map { it.value() }) {
            val effects = ClientAlchemyHelper.get(item) ?: continue
            if (effects.contains(id)) sendSystemMessage(text(" - $item "))
        }

        return 1
    }

    fun missing(it: CommandContext<SharedSuggestionProvider>): Int {
        val src = it.source
        val tag = getIngredients()
        if (tag == null) {
            sendSystemMessage(text("No ingredients found!"))
            return 0
        }

        sendSystemMessage(text("Items missing effects: "))
        for (item in tag.map { it.value() }) {
            val effects = ClientAlchemyHelper.get(item)
            val count = effects?.count(::isUnknown)
            if (count != null && count > 0) sendSystemMessage(text(" - $item $count"))
        }

        return 1
    }

}