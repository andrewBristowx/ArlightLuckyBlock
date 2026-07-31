package com.arlight.luckyblock;

import com.arlight.luckyblock.block.AnimatedLuckyBlock;
import com.arlight.luckyblock.blockentity.LuckyBlockEntity;
import com.arlight.luckyblock.client.ClientRegistration;
import com.arlight.luckyblock.item.AnimatedAbilityItem;
import com.arlight.luckyblock.item.AnimatedLuckyBlockItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(ArlightLuckyBlockMod.MOD_ID)
public final class ArlightLuckyBlockMod {
    public static final String MOD_ID = "arlightluckyblock";
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);

    public static final DeferredBlock<AnimatedLuckyBlock> LUCKY_BLOCK = BLOCKS.register("lucky_block", () -> new AnimatedLuckyBlock(
            BlockBehaviour.Properties.of().destroyTime(0.30F).explosionResistance(1200.0F)
                    .pushReaction(PushReaction.BLOCK).sound(SoundType.AMETHYST).lightLevel(s -> 8).noOcclusion()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LuckyBlockEntity>> LUCKY_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("lucky_block", () -> BlockEntityType.Builder.of(LuckyBlockEntity::new, LUCKY_BLOCK.get()).build(null));
    public static final DeferredItem<AnimatedLuckyBlockItem> LUCKY_BLOCK_ITEM = ITEMS.register("lucky_block", () -> new AnimatedLuckyBlockItem(LUCKY_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<AnimatedAbilityItem> PUSH_WAND = ability("push_wand");
    public static final DeferredItem<AnimatedAbilityItem> BRIDGE_EGG = ability("bridge_egg");
    public static final DeferredItem<AnimatedAbilityItem> FIREBALL_WAND = ability("fireball_wand");
    public static final DeferredItem<AnimatedAbilityItem> FREEZE_WAND = ability("freeze_wand");
    public static final DeferredItem<AnimatedAbilityItem> GRAPPLING_HOOK = ability("grappling_hook");
    public static final DeferredItem<AnimatedAbilityItem> PONYON_TOTEM = ability("ponyon_totem");
    public static final DeferredItem<AnimatedAbilityItem> TNT_WAND = ability("tnt_wand");
    public static final DeferredItem<AnimatedAbilityItem> SLIME_WAND = ability("slime_wand");
    public static final DeferredItem<AnimatedAbilityItem> HEALING_WAND = ability("healing_wand");

    private static DeferredItem<AnimatedAbilityItem> ability(String id) {
        return ITEMS.register(id, () -> new AnimatedAbilityItem(id, new Item.Properties().stacksTo(1)));
    }

    public ArlightLuckyBlockMod(IEventBus modBus) {
        BLOCKS.register(modBus); ITEMS.register(modBus); BLOCK_ENTITIES.register(modBus);
        modBus.addListener(this::addToCreativeTab);
        ClientRegistration.register(modBus);
    }

    private void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) event.accept(LUCKY_BLOCK_ITEM);
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(PUSH_WAND); event.accept(BRIDGE_EGG); event.accept(FIREBALL_WAND);
            event.accept(FREEZE_WAND); event.accept(GRAPPLING_HOOK); event.accept(PONYON_TOTEM);
            event.accept(TNT_WAND); event.accept(SLIME_WAND); event.accept(HEALING_WAND);
        }
    }
}
