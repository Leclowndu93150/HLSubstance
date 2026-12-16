package com.leclowndu93150.hlsubstance.mixin;

import com.google.gson.JsonElement;
import com.leclowndu93150.hlsubstance.recipe.MultiOutputStonecutting;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Map;

@Mixin(RecipeManager.class)
public abstract class RecipeManagerMixin {

    @ModifyVariable(
            method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At("HEAD"),
            argsOnly = true)
    private Map<ResourceLocation, JsonElement> hlsubstance$expandMultiOutputStonecutting(Map<ResourceLocation, JsonElement> recipes) {
        return MultiOutputStonecutting.expand(recipes);
    }
}
