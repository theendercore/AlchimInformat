package com.theendercore.alchim_informat.client.screen


import com.theendercore.alchim_informat.client.screen.widget.GirdListWidget
import com.theendercore.alchim_informat.client.utils.create
import com.theendercore.alchim_informat.client.utils.mc
import com.theendercore.alchim_informat.utils.text
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout
import net.minecraft.client.gui.screens.Screen

class AIScreen() : Screen(text("Effect")) {
    val layout = HeaderAndFooterLayout(this)
    var buttonList: GirdListWidget? = null

    override fun init() {
        super.init()
        buttonList =
            create(layout.addToContents(GirdListWidget(width, layout.contentHeight, layout.headerHeight, this, 1, 4))) {
                addEntries(listOf(btn("Effects", EffectScreen(), rowWidth)))
            }
        layout.visitWidgets(::addRenderableWidget)

        repositionElements()
    }


    override fun repositionElements() {
        layout.arrangeElements()
        buttonList?.updateSize(width, layout)
    }

    fun btn(name: String, screen: Screen, width: Int): Button =
        Button.builder(text("$name Screen")) { _ -> mc().setScreen(screen) }.width(width).build()
}