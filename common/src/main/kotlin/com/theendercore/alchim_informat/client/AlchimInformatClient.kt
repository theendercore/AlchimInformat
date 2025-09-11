package com.theendercore.alchim_informat.client

import com.theendercore.alchim_informat.AlchimInformat.LOG
import com.theendercore.alchim_informat.client.config.AIClientConfig
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava.registerAndLoadConfig
import me.fzzyhmstrs.fzzy_config.api.RegisterType

object AlchimInformatClient {
    var clientConfig = registerAndLoadConfig(::AIClientConfig, RegisterType.CLIENT)
    fun init() {
        AIKeys.init()
        LOG.info("Client")
    }
}