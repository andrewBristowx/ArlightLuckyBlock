package com.arlight.luckyblock.client.model;

import com.arlight.luckyblock.ArlightLuckyBlockMod;
import com.arlight.luckyblock.item.AnimatedAbilityItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

/** Resolves a dedicated model, texture and animation file for every custom item. */
public final class AbilityItemModel extends GeoModel<AnimatedAbilityItem> {
    @Override
    public ResourceLocation getModelResource(AnimatedAbilityItem item) {
        return resource("geo/" + item.visualId() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AnimatedAbilityItem item) {
        return resource("textures/item/" + item.visualId() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(AnimatedAbilityItem item) {
        return resource("animations/" + item.visualId() + ".animation.json");
    }

    private static ResourceLocation resource(String path) {
        return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID, path);
    }
}
