package com.theendercore.alchim_informat.client.screen.widget


import com.ssblur.alchimiae.mixin.TextureAtlasHolderAccessor
import com.ssblur.alchimiae.resource.Effects
import com.theendercore.alchim_informat.AlchimInformat.tryParse
import com.theendercore.alchim_informat.client.utils.MISSING
import com.theendercore.alchim_informat.client.utils.font
import com.theendercore.alchim_informat.client.utils.mc
import com.theendercore.alchim_informat.utils.text
import net.minecraft.ChatFormatting
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.ComponentPath
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.narration.NarratedElementType
import net.minecraft.client.gui.narration.NarrationElementOutput
import net.minecraft.client.gui.navigation.FocusNavigationEvent
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.resources.sounds.SimpleSoundInstance
import net.minecraft.client.sounds.SoundManager
import net.minecraft.core.Holder
import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.world.effect.MobEffect
import net.minecraft.world.inventory.InventoryMenu

class EffectWidget(width: Int, height: Int, effect: Holder<MobEffect>) :
    AbstractWidget(0, 0, width, height, effect.value().displayName) {
    constructor(scale: Int, effect: Holder<MobEffect>) : this(scale, scale, effect)

    var effect: Holder<MobEffect> = effect
        private set
    var achimEffect = Effects.effects.entries.firstOrNull { it.value.effect == id() }
        private set
    var isCreated = false
    var isBlacklisted = false

    fun id(): ResourceLocation = effect.unwrapKey().get().location()

    var name = true
    var sound: Holder.Reference<SoundEvent>? = SoundEvents.UI_BUTTON_CLICK
    var clickAction: (EffectWidget, mouseX: Double, mouseY: Double, button: Int) -> Unit = { _, _, _, _ -> }
    var background: Int? = null

    fun changeEffect(effect: Holder<MobEffect>) {
        this.effect = effect
        message = effect.value().displayName
        achimEffect = Effects.effects.entries.firstOrNull { it.value.effect == id() }
    }

    companion object {
        const val Z_OFFSET = 100.0f

        /*  const val ROTATION_SENSITIVITY = 2.5f
          const val DEFAULT_PITCH = -15.0f
          const val DEFAULT_YAW = 210.0f
          const val PITCH_LIMIT = 50.0f
          const val DEFAULT_SALER: Float = -1f
          const val ZOOM_RATE = 0.1f*/
        var missingno = tryParse("missingno")
        var barrier = tryParse("item/barrier")
    }


    override fun renderWidget(
        gui: GuiGraphics,
        mouseX: Int,
        mouseY: Int,
        partialTick: Float,
    ) {
        if (!effect.isBound) return

        if (background != null) {
            gui.fill(x, y, x + width, y + height, background!!)
        }
        if (isCreated) {
            gui.renderOutline(x, y, width, height, 0xaf_0f_ff_af.toInt())
        }

        val textures = Minecraft.getInstance().mobEffectTextures as TextureAtlasHolderAccessor

        var sprite = textures.invokeGetSprite(id())
        if (sprite.contents().name() == missingno) {
            sprite = textures.invokeGetSprite(MISSING)
        }

        gui.blit(x, y, 0, width, height, sprite)


        if (isBlacklisted) {
            gui.blit(x, y, 0, width, height, mc().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(barrier))
        } else {
            renderEffectInfo(gui)
        }


        if (name) {
            gui.pose().pushPose()
            gui.drawCenteredString(font(), message, x + (width / 2), (y + height - (font().lineHeight)), 0xf0_ff_ff)
            gui.pose().popPose()
        }
    }

    fun renderEffectInfo(gui: GuiGraphics) {
        achimEffect?.let { (key, aEff) ->
            val list = buildList {
                add(text(key.toString()).withStyle { it.applyFormat(ChatFormatting.YELLOW) })
                add(text("Rarity: ").append(text(aEff.rarity.toString()).withStyle { it.applyFormat(ChatFormatting.RED) }))
                aEff.durationMultiplier?.let { mult ->
                    add(text("Multiplier: ").append(text(mult.toString()).withStyle { it.applyFormat(ChatFormatting.AQUA) }))
                }
                aEff.instant?.let { mult ->
                    add(text("Instant: ").append(text(mult.toString()).withStyle { it.applyFormat(ChatFormatting.GOLD) }))
                }
            }

            gui.fill(
                x - 1, y, x + width + 1, y + (font().lineHeight * list.size) + 4,
                0x3f_0f_0f_0f
            )
            for ((idx, tex) in list.withIndex()) {
                gui.pose().pushPose()
                val texWidth = font().width(tex)
                gui.pose().translate(
                    x + (width / 2).toFloat(),
                    y + (font().lineHeight * idx).toFloat() + 2,
                    0f
                )
                if (texWidth > width) {
                    val s = (width.toFloat() / texWidth.toFloat())

                    gui.pose().scale(s, s, s)
                }
                gui.drawCenteredString(
                    font(),
                    tex,
                    0,
                    0,
                    0xff_ff_ff
                )
                gui.pose().popPose()
            }
        }
    }

    override fun playDownSound(handler: SoundManager) {
        if (sound != null) handler.play(SimpleSoundInstance.forUI(sound!!, 1.0f))
    }

    fun onClick(mouseX: Double, mouseY: Double, button: Int) {
        if (isBlacklisted) return
        super.onClick(mouseX, mouseY)
        clickAction(this, mouseY, mouseY, button)
    }

    override fun mouseClicked(mouseX: Double, mouseY: Double, button: Int): Boolean {
        if (active && visible) {
            if (isValidClickButton(button)) {
                if (clicked(mouseX, mouseY)) {
                    if (Screen.hasShiftDown()) {
                        isBlacklisted = !isBlacklisted
                        playDownSound(Minecraft.getInstance().soundManager)
                        return true
                    }
                    if(isBlacklisted) return false

                    playDownSound(Minecraft.getInstance().soundManager)
                    onClick(mouseX, mouseY, button)
                    return true
                }
            }
            return false
        }
        return false
    }

    override fun isValidClickButton(button: Int): Boolean {
        return button == 0 || button == 1
    }

    override fun updateWidgetNarration(output: NarrationElementOutput) {
        output.add(NarratedElementType.TITLE, effect.value().displayName)
    }

    override fun nextFocusPath(event: FocusNavigationEvent): ComponentPath? = super.nextFocusPath(event)

}
