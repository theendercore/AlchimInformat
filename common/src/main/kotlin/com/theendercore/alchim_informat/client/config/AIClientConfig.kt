package com.theendercore.alchim_informat.client.config

import com.theendercore.alchim_informat.AlchimInformat.MODID
import com.theendercore.alchim_informat.AlchimInformat.id
import me.fzzyhmstrs.fzzy_config.config.Config
import net.minecraft.world.item.Item

class AIClientConfig : Config(id(MODID)) {
    var optimalBlackList = listOf<Item>()
}