package com.arlight.luckyblock.client;
import com.arlight.luckyblock.ArlightLuckyBlockMod;
import com.arlight.luckyblock.client.renderer.LuckyBlockRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
public final class ClientRegistration {
 private ClientRegistration(){}
 public static void register(IEventBus bus){bus.addListener(ClientRegistration::setup);}
 private static void setup(FMLClientSetupEvent e){e.enqueueWork(()->BlockEntityRenderers.register(ArlightLuckyBlockMod.LUCKY_BLOCK_ENTITY.get(),LuckyBlockRenderer::new));}
}
