package com.arlight.luckyblock.block;
import com.arlight.luckyblock.blockentity.LuckyBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
public final class AnimatedLuckyBlock extends BaseEntityBlock {
 public static final MapCodec<AnimatedLuckyBlock> CODEC=simpleCodec(AnimatedLuckyBlock::new);
 public AnimatedLuckyBlock(Properties p){super(p);}
 @Override protected MapCodec<? extends BaseEntityBlock> codec(){return CODEC;}
 @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new LuckyBlockEntity(pos,state);}
 @Override public RenderShape getRenderShape(BlockState state){return RenderShape.ENTITYBLOCK_ANIMATED;}
}
