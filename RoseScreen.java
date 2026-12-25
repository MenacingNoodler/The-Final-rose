package com.example.witherose.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** The menu. Each button just runs a /witherose command, so no custom networking is needed. */
public class RoseScreen extends Screen {
	private static final String[][] BUTTONS = {
			{"Summon Sword", "summon_sword"}, {"Summon Elytra Mace", "summon_mace"},
			{"Summon Cart", "summon_cart"}, {"Summon Echo", "summon_echo"},
			{"Follow", "follow"}, {"Attack", "attack"},
			{"Defend", "defend"}, {"Stay", "stay"},
			{"Undead Horde", "horde"}, {"Vine Burst", "vines"},
			{"Dismiss All", "dismiss"}
	};

	public RoseScreen() {
		super(Text.literal("Corrupted Wither Rose"));
	}

	@Override
	protected void init() {
		for (int i = 0; i < BUTTONS.length; i++) {
			String command = "witherose " + BUTTONS[i][1];
			addDrawableChild(ButtonWidget.builder(Text.literal(BUTTONS[i][0]), button -> {
				if (client != null && client.player != null) {
					client.player.networkHandler.sendChatCommand(command);
					close();
				}
			}).dimensions(width / 2 - 154 + (i % 2) * 158, height / 2 - 70 + (i / 2) * 24, 150, 20).build());
		}
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		super.render(context, mouseX, mouseY, delta);
		context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 90, 0xFFC77DFF);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
