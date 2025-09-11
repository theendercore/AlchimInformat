package com.theendercore.alchim_informat.client.screen.widget


import com.theendercore.alchim_informat.client.screen.EffectScreen
import com.theendercore.alchim_informat.client.utils.mc
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.components.ContainerObjectSelectionList
import net.minecraft.client.gui.components.events.GuiEventListener
import net.minecraft.client.gui.narration.NarratableEntry
import net.minecraft.client.gui.screens.Screen
import java.util.*


class GirdListWidget(
    width: Int, height: Int,
    var parent: EffectScreen,
    val itemInRow: Int,
    val padding: Int,
    val initRowWidth: Int = 310, rowHeight: Int = 84,
) : ContainerObjectSelectionList<GirdListWidget.GridRowEntry>(
    mc(), width,height , parent.layout.headerHeight, rowHeight
) {
    init {
        centerListVertically = true
    }

    override fun getRowWidth(): Int = initRowWidth
    fun getRowHeight() = itemHeight
    fun setRowHeight(int: Int) {
        itemHeight = int
    }

    fun addEntries(widgets: List<AbstractWidget>) {
        for (rowList in widgets.chunked(itemInRow)) {
            addEntry(rowList)
        }
    }

    fun addEntry(widgets: List<AbstractWidget>) {
        addEntry(GridRowEntry(widgets, padding, parent))
    }

    fun addEntry(first: AbstractWidget) {
        addEntry(GridRowEntry(listOf(first), padding, parent))
    }

    fun getMouseOver(mouseX: Double, mouseY: Double): Optional<GuiEventListener> {
        for (row in children()) {
            for (element in row.children()) {
                if (element.isMouseOver(mouseX, mouseY)) {
                    return Optional.of(element)
                }
            }
        }
        return Optional.empty()
    }

    open class GridRowEntry(elements: List<AbstractWidget>, val padding: Int, val parent: Screen) :
        Entry<GridRowEntry>() {

        val elements: List<AbstractWidget> = elements.toList()
        override fun children(): List<GuiEventListener> = elements
        override fun narratables(): List<NarratableEntry> = elements
        override fun render(
            gui: GuiGraphics, index: Int,
            y: Int, x: Int,
            width: Int, height: Int,
            mouseX: Int, mouseY: Int,
            hovering: Boolean,
            partialTick: Float,
        ) {
            var indexOffset = 0
            val modifiedX = parent.width / 2 - 155

            for (btn in elements) {
                btn.setPosition(modifiedX + indexOffset, y)
                btn.render(gui, mouseX, mouseY, partialTick)
                indexOffset += btn.width + padding
            }
        }
    }
}
