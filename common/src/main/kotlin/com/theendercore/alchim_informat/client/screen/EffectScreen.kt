package com.theendercore.alchim_informat.client.screen


import com.theendercore.alchim_informat.client.screen.widget.EffectWidget
import com.theendercore.alchim_informat.client.screen.widget.GirdListWidget
import com.theendercore.alchim_informat.client.utils.create
import com.theendercore.alchim_informat.utils.text
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout
import net.minecraft.client.gui.screens.Screen
import net.minecraft.core.registries.BuiltInRegistries

class EffectScreen() : Screen(text("Effect")) {
    val layout = HeaderAndFooterLayout(this)
    var modelList: GirdListWidget? = null

    override fun init() {
        super.init()
        modelList =
            create(
                layout.addToContents(GirdListWidget(width, layout.contentHeight, layout.headerHeight, this, 4, 12))
            ) {
                addEntries(BuiltInRegistries.MOB_EFFECT.holders().map {
                    create(EffectWidget(64, it)) { clickAction = ::clickOnEffect }
                }.toList())
            }
        layout.visitWidgets(::addRenderableWidget)

        repositionElements()
    }

    fun clickOnEffect(widget: EffectWidget, mouseX: Double, mouseY: Double, button: Int) {
        widget.isCreated = !widget.isCreated
    }

    override fun repositionElements() {
        layout.arrangeElements()
        modelList?.updateSize(width, layout)
    }

}