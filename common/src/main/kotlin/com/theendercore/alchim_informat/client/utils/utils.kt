package com.theendercore.alchim_informat.client.utils

import com.ssblur.alchimiae.alchemy.ClientAlchemyHelper
import net.minecraft.client.Minecraft
import net.minecraft.core.registries.BuiltInRegistries.MOB_EFFECT
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.effect.MobEffect

fun isUnknown(id: ResourceLocation) = id == ClientAlchemyHelper.UNKNOWN
fun getAllKnowEffects(): Set<MobEffect> = ClientAlchemyHelper.EFFECTS
    .flatMap { it.value?.mapNotNull(MOB_EFFECT::get) ?: listOf() }
    .toSet()


fun sendSystemMessage(message: Component) {
    Minecraft.getInstance().player?.sendSystemMessage(message)
}