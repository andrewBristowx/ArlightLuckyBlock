package com.arlight.luckyblock.item;

import com.arlight.luckyblock.client.renderer.AbilityItemRenderer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;
import java.util.function.Consumer;

public final class AnimatedAbilityItem extends Item implements GeoItem {
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.item.idle");
    private static final RawAnimation USE = RawAnimation.begin().thenPlay("animation.item.use");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String visualId;

    public AnimatedAbilityItem(String visualId, Properties properties) {
        super(properties); this.visualId = visualId; SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }
    public String visualId() { return visualId; }
    @Override public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "idle", 4, state -> state.setAndContinue(IDLE)));
        controllers.add(new AnimationController<>(this, "action", 0, state -> software.bernie.geckolib.animation.PlayState.STOP).triggerableAnim("use", USE));
    }
    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        activateBridge(level, player, stack);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override public InteractionResult useOn(UseOnContext context) {
        activateBridge(context.getLevel(), context.getPlayer(), context.getItemInHand());
        return InteractionResult.sidedSuccess(context.getLevel().isClientSide());
    }

    private void activateBridge(Level level, Player player, ItemStack stack) {
        if (!(level instanceof ServerLevel server) || !(player instanceof ServerPlayer serverPlayer)) return;

        triggerAnim(serverPlayer, GeoItem.getOrAssignId(stack, server), "action", "use");

        server.getServer().getCommands().performPrefixedCommand(
            serverPlayer.createCommandSourceStack(),
            "lucky use " + visualId
        );
    }
    @Override public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
    @Override public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private AbilityItemRenderer renderer;
            @Override public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (renderer == null) renderer = new AbilityItemRenderer();
                return renderer;
            }
        });
    }
}
