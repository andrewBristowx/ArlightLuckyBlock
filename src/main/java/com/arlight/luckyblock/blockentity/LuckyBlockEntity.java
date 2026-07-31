package com.arlight.luckyblock.blockentity;
import com.arlight.luckyblock.ArlightLuckyBlockMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;
public final class LuckyBlockEntity extends BlockEntity implements GeoBlockEntity {
 private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this);
 public LuckyBlockEntity(BlockPos pos,BlockState state){super(ArlightLuckyBlockMod.LUCKY_BLOCK_ENTITY.get(),pos,state);}
 @Override public void registerControllers(AnimatableManager.ControllerRegistrar c){c.add(new AnimationController<>(this,"main",5,s->s.setAndContinue(RawAnimation.begin().thenLoop("animation.lucky_block.idle"))));}
 @Override public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;}
}
