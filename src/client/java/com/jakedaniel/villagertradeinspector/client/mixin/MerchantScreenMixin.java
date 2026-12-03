package com.jakedaniel.villagertradeinspector.client.mixin;

import java.util.ArrayList;
import java.util.List;
import com.jakedaniel.villagertradeinspector.client.TradeEvaluator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin {
	private static final int VISIBLE_OFFERS = 7;
	private static final int MAX_LEVEL_COLOR = 0xFFFFAA00;
	private static final int RATING_BACKGROUND_COLOR = 0xFF505050;
	private static final int RATING_BORDER_LIGHT_COLOR = 0xFFC6C6C6;
	private static final int RATING_BORDER_DARK_COLOR = 0xFF303030;

	@Shadow
	private int scrollOff;

	@Shadow
	private int shopItem;

	@Inject(method = "extractContents(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("TAIL"))
	private void villagerTradeInspector$renderRatings(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, final float delta, final CallbackInfo ci) {
		MerchantScreen screen = (MerchantScreen)(Object)this;
		Font font = Minecraft.getInstance().font;
		int leftPos = (screen.width - 276) / 2;
		int topPos = (screen.height - 166) / 2;
		MerchantOffers offers = screen.getMenu().getOffers();
		int firstOffer = Math.max(0, Math.min(this.scrollOff, offers.size()));
		int visibleOffers = Math.min(VISIBLE_OFFERS, offers.size() - firstOffer);

		for (int row = 0; row < visibleOffers; row++) {
			MerchantOffer offer = offers.get(firstOffer + row);
			var evaluationResult = TradeEvaluator.evaluate(offer);
			if (evaluationResult.isEmpty()) {
				continue;
			}

			int rowY = topPos + 18 + row * 20;
			if (mouseX > leftPos + 70 && mouseX < leftPos + 93 && mouseY >= rowY && mouseY < rowY + 20) {
				TradeEvaluator.Evaluation evaluation = evaluationResult.orElseThrow();
				ItemStack sellItem = offer.getResult();
				List<Component> tooltip = new ArrayList<>(Screen.getTooltipFromItem(Minecraft.getInstance(), sellItem));
				String ratingLine = "Price Rating: " + evaluation.label() + " (" + evaluation.emeraldCount() + " emeralds)";
				if (evaluation.isMaxLevel()) {
					ratingLine += " ★ MAX LEVEL";
				}
				tooltip.add(Component.literal(ratingLine));
				graphics.setTooltipForNextFrame(font, tooltip, sellItem.getTooltipImage(), mouseX, mouseY);
			}
		}

		if (this.shopItem >= 0 && this.shopItem < offers.size()) {
			var selectedEvaluation = TradeEvaluator.evaluate(offers.get(this.shopItem));
			if (selectedEvaluation.isPresent()) {
				TradeEvaluator.Evaluation evaluation = selectedEvaluation.orElseThrow();
				int panelX = leftPos + 249;
				int panelY = topPos + 1;
				int panelRight = panelX + 62;
				int panelBottom = panelY + 20;
				graphics.fill(panelX, panelY, panelRight, panelBottom, RATING_BACKGROUND_COLOR);
				graphics.fill(panelX, panelY, panelRight, panelY + 1, RATING_BORDER_LIGHT_COLOR);
				graphics.fill(panelX, panelY, panelX + 1, panelBottom, RATING_BORDER_LIGHT_COLOR);
				graphics.fill(panelX, panelBottom - 1, panelRight, panelBottom, RATING_BORDER_DARK_COLOR);
				graphics.fill(panelRight - 1, panelY, panelRight, panelBottom, RATING_BORDER_DARK_COLOR);
				int badgeX = panelX + 3;
				int badgeY = panelY + 2;
				graphics.fakeItem(Items.EMERALD.getDefaultInstance(), badgeX, badgeY);
				int textX = badgeX + 18;
				graphics.text(font, "→", textX, badgeY + 3, 0xFFFFFFFF, true);
				textX += font.width("→") + 2;
				graphics.text(font, evaluation.label(), textX, badgeY + 3, evaluation.color(), true);
				if (evaluation.isMaxLevel()) {
					graphics.text(font, "★", textX + font.width(evaluation.label()) + 1, badgeY + 3, MAX_LEVEL_COLOR, true);
				}
			}
		}
	}
}