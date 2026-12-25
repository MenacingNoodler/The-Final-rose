package com.example.witherose.client;

import com.example.witherose.WitherRoseMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;

public class WitherRoseClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(WitherRoseMod.CORRUPTED, CorruptedRenderer::new);
		UseItemCallback.EVENT.register((player, world, hand) -> {
			if (world.isClient() && player.getStackInHand(hand).isOf(WitherRoseMod.ROSE)) {
				MinecraftClient.getInstance().setScreen(new RoseScreen());
				return ActionResult.SUCCESS;
			}
			return ActionResult.PASS;
		});
	}
}
