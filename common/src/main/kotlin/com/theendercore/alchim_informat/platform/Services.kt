package com.theendercore.alchim_informat.platform

import com.theendercore.alchim_informat.AlchimInformat.LOG
import com.theendercore.alchim_informat.platform.services.IPlatformHelper
import java.util.*
import java.util.function.Supplier

object Services {
    @JvmField
    val PLATFORM: IPlatformHelper = load(IPlatformHelper::class.java)

    // This code is used to load a service for the current environment. Your implementation of the service must be defined
    // manually by including a text file in META-INF/services named with the fully qualified class name of the service.
    // Inside the file you should write the fully qualified class name of the implementation to load for the platform. For
    // example our file on Forge points to ForgePlatformHelper while Fabric points to FabricPlatformHelper.
    fun <T> load(clazz: Class<T>): T {
        val loadedService = ServiceLoader.load(clazz)
            .findFirst()
            .orElseThrow(Supplier { NullPointerException("Failed to load service for " + clazz.getName()) })
        LOG.debug("Loaded {} for service {}", loadedService, clazz)
        return loadedService!!
    }
}