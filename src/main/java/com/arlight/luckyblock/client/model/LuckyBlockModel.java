package com.arlight.luckyblock.client.model;
import com.arlight.luckyblock.ArlightLuckyBlockMod;
import com.arlight.luckyblock.blockentity.LuckyBlockEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
public final class LuckyBlockModel extends GeoModel<LuckyBlockEntity>{
 @Override public ResourceLocation getModelResource(LuckyBlockEntity a){return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID,"geo/lucky_block.geo.json");}
 @Override public ResourceLocation getTextureResource(LuckyBlockEntity a){return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID,"textures/block/lucky_block_animated.png");}
 @Override public ResourceLocation getAnimationResource(LuckyBlockEntity a){return ResourceLocation.fromNamespaceAndPath(ArlightLuckyBlockMod.MOD_ID,"animations/lucky_block.animation.json");}
}
