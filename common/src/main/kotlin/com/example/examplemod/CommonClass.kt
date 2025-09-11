package com.example.examplemod

import org.slf4j.Logger
import org.slf4j.LoggerFactory


object CommonClass {
    const val MOD_ID: String = "examplemod"

    @JvmField
    val LOG: Logger = LoggerFactory.getLogger(MOD_ID)

    @JvmStatic
    fun init() {
        LOG.info("Give me all of the information!")
    }
}