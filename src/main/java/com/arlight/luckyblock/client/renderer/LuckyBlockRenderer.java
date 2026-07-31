package com.arlight.luckyblock.client.renderer;
import com.arlight.luckyblock.blockentity.LuckyBlockEntity;
import com.arlight.luckyblock.client.model.LuckyBlockModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
public final class LuckyBlockRenderer extends GeoBlockRenderer<LuckyBlockEntity>{public LuckyBlockRenderer(BlockEntityRendererProvider.Context c){super(new LuckyBlockModel());}}
