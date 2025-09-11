package com.theendercore.alchim_informat.client.utils

import com.ssblur.alchimiae.alchemy.ClientAlchemyHelper
import com.theendercore.alchim_informat.utils.text
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.core.registries.BuiltInRegistries.MOB_EFFECT
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.effect.MobEffect

val MISSING = ResourceLocation.parse("alchimiae:missing")

fun isUnknown(id: ResourceLocation) = id == ClientAlchemyHelper.UNKNOWN
fun getAllKnowEffects(): Set<MobEffect> = ClientAlchemyHelper.EFFECTS
    .flatMap { it.value?.mapNotNull(MOB_EFFECT::get) ?: listOf() }
    .toSet()


fun mc(): Minecraft =  Minecraft.getInstance()
fun font(): Font = mc().font
fun player() = Minecraft.getInstance().player
fun sendSystemMessage(message: Component) = player()?.sendSystemMessage(message)
fun sendSystemMessage(message: String) = player()?.sendSystemMessage(text(message))


fun <W : AbstractWidget> create(widget: W, fn: W.() -> Unit): W {
    fn.invoke(widget)
    return widget
}
