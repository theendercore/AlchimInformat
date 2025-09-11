package com.theendercore.alchim_informat.utils

import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent

fun text(str: String): MutableComponent = Component.translatable(str)
