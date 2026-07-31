package com.arlight.luckyblock.item;
import com.arlight.luckyblock.client.renderer.LuckyBlockItemRenderer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;
import java.util.function.Consumer;
public final class AnimatedLuckyBlockItem extends BlockItem implements GeoItem {
 private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this);
 public AnimatedLuckyBlockItem(Block block,Properties p){super(block,p);}
 @Override public void registerControllers(AnimatableManager.ControllerRegistrar c){c.add(new AnimationController<>(this,"idle",5,s->s.setAndContinue(RawAnimation.begin().thenLoop("animation.lucky_block.idle"))));}
 @Override public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;}
 @Override public void createGeoRenderer(Consumer<GeoRenderProvider> c){c.accept(new GeoRenderProvider(){private LuckyBlockItemRenderer r;@Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getGeoItemRenderer(){if(r==null)r=new LuckyBlockItemRenderer();return r;}});}
}
