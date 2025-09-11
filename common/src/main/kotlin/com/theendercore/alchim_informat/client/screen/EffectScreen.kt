package com.theendercore.alchim_informat.client.screen


import com.theendercore.alchim_informat.client.screen.widget.EffectWidget
import com.theendercore.alchim_informat.client.screen.widget.GirdListWidget
import com.theendercore.alchim_informat.client.utils.sendSystemMessage
import com.theendercore.alchim_informat.utils.text
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout
import net.minecraft.client.gui.screens.Screen
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.effect.MobEffects

class EffectScreen() : Screen(text("Effect")) {
    val layout = HeaderAndFooterLayout(this)
    var modelList: GirdListWidget? = null
    var entityWidget: EffectWidget? = null

    override fun init() {
        super.init()
        modelList = create(layout.addToContents(GirdListWidget(width, layout.contentHeight, this, 4, 16))) {
            addEntries(BuiltInRegistries.MOB_EFFECT.holders().map {
                create(EffectWidget(64, it)) { clickAction = ::clickOnEffect }
            }.toList())
        }
        layout.visitWidgets(::addRenderableWidget)
        entityWidget = create(EffectWidget(64, 64, MobEffects.GLOWING)) {
            x = 16
            y = 128
            background = 0x0f_f0_f0_f0.toInt()
            isBlacklisted = true
            addRenderableWidget(this@create)
        }
        repositionElements()
    }

    fun clickOnEffect(widget: EffectWidget, mouseX: Double, mouseY: Double): Unit {
        entityWidget?.changeEffect(widget.effect)
        widget.isCreated = !widget.isCreated
    }

    override fun repositionElements() {
        layout.arrangeElements()
        modelList?.updateSize(width, layout)
    }

    fun <W : AbstractWidget> create(widget: W, fn: W.() -> Unit): W {
        fn.invoke(widget)
        return widget
    }
}