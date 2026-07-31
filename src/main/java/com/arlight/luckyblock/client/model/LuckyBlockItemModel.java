package com.arlight.luckyblock.client.model;
import com.arlight.luckyblock.ArlightLuckyBlockMod;
import com.arlight.luckyblock.item.AnimatedLuckyBlockItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
public final class LuckyBlockItemModel extends GeoModel<AnimatedLuckyBlockItem>{
 @Override public ResourceLocation getModelResource(AnimatedLuckyBlockItem a){return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID,"geo/lucky_block.geo.json");}
 @Override public ResourceLocation getTextureResource(AnimatedLuckyBlockItem a){return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID,"textures/block/lucky_block_animated.png");}
 @Override public ResourceLocation getAnimationResource(AnimatedLuckyBlockItem a){return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID,"animations/lucky_block.animation.json");}
}
