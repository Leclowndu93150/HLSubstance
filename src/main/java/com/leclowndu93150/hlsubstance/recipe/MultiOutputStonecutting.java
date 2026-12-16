package com.leclowndu93150.hlsubstance.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.minecraft.resources.ResourceLocation;

import java.util.LinkedHashMap;
import java.util.Map;

public final class MultiOutputStonecutting {

    private static final ResourceLocation STONECUTTING = ResourceLocation.withDefaultNamespace("stonecutting");

    private MultiOutputStonecutting() {}

    public static Map<ResourceLocation, JsonElement> expand(Map<ResourceLocation, JsonElement> recipes) {
        Map<ResourceLocation, JsonElement> expanded = new LinkedHashMap<>(recipes.size());
        recipes.forEach((id, json) -> {
            JsonArray outputs = outputIds(json);
            if (outputs == null) {
                expanded.put(id, json);
                return;
            }
            for (int index = 0; index < outputs.size(); index++) {
                JsonElement output = outputs.get(index);
                JsonObject recipe = json.getAsJsonObject().deepCopy();
                JsonObject result = recipe.getAsJsonObject("result");
                result.remove("ids");
                result.add("id", output);
                expanded.put(id.withSuffix(suffix(output, index)), recipe);
            }
        });
        return expanded;
    }

    private static JsonArray outputIds(JsonElement json) {
        if (!(json instanceof JsonObject recipe)) return null;
        if (!(recipe.get("type") instanceof JsonPrimitive type)) return null;
        if (!STONECUTTING.equals(ResourceLocation.tryParse(type.getAsString()))) return null;
        if (!(recipe.get("result") instanceof JsonObject result)) return null;
        return result.get("ids") instanceof JsonArray ids ? ids : null;
    }

    private static String suffix(JsonElement output, int index) {
        ResourceLocation outputId = output instanceof JsonPrimitive primitive ? ResourceLocation.tryParse(primitive.getAsString()) : null;
        return outputId != null ? "/" + outputId.getNamespace() + "/" + outputId.getPath() : "/" + index;
    }
}
