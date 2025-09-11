package com.theendercore.alchim_informat

import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import kotlin.jvm.optionals.getOrNull
import com.ssblur.alchimiae.AlchimiaeMod.MOD_ID as ALCHIMIAE


object AlchimInformat {
    const val MODID: String = "alchim_informat"

    @JvmField
    val LOG: Logger = LoggerFactory.getLogger(MODID)

    @JvmStatic
    fun init() {
        LOG.info("Give me all of the information!")
    }

    fun id(namespace: String, path: String): ResourceLocation = ResourceLocation.fromNamespaceAndPath(namespace, path)
    fun id(id: String) = id(MODID, id)
    fun tryParse(id: String) = ResourceLocation.tryParse(id)

    fun getIngredients() = BuiltInRegistries.ITEM.getTag(INGREDIENTS).getOrNull()

    @JvmField
    val INGREDIENTS: TagKey<Item> = TagKey.create(Registries.ITEM, id(ALCHIMIAE, "ingredients"))
}