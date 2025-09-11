package com.theendercore.alchim_informat.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.tags.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.Map;

import static com.theendercore.alchim_informat.AlchimInformat.INGREDIENTS;

@Mixin(MappedRegistry.class)
public class MappedRegistryMixin<T> {

    @ModifyExpressionValue(method = "bindTags", at = @At(value = "INVOKE", target = "Ljava/util/Set;isEmpty()Z"))
    private boolean init(boolean original, Map<TagKey<T>, List<Holder<T>>> tagMap) {
        var first = tagMap.keySet().stream().findFirst();
        return (first.isPresent() && first.get() == INGREDIENTS) || original;
    }
}