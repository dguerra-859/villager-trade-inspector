package com.jakedaniel.villagertradeinspector.client;

import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.trading.MerchantOffer;

public final class TradeEvaluator {
	private static final int OPTIMAL_COLOR = 0xFF55FF55;
	private static final int GOOD_COLOR = 0xFFFFFF55;
	private static final int EXPENSIVE_COLOR = 0xFFFF5555;

	private TradeEvaluator() {
	}

	public static Optional<Evaluation> evaluate(final MerchantOffer offer) {
		ItemStack sellItem = offer.getResult();
		ItemStack baseCost = offer.getBaseCostA();
		if (!sellItem.is(Items.ENCHANTED_BOOK) || !baseCost.is(Items.EMERALD)) {
			return Optional.empty();
		}

		ItemEnchantments enchantments = EnchantmentHelper.getEnchantmentsForCrafting(sellItem);
		if (enchantments.isEmpty()) {
			return Optional.empty();
		}

		int emeraldCount = baseCost.getCount();
		int worstRating = 0;
		int color = OPTIMAL_COLOR;
		String label = "MIN";
		boolean isMaxLevel = false;

		for (Holder<Enchantment> enchantment : enchantments.keySet()) {
			int level = enchantments.getLevel(enchantment);
			isMaxLevel |= level >= enchantment.value().getMaxLevel();

			int minPrice = 2 + 3 * level;
			int maxPrice = 6 + 13 * level;
			if (enchantment.is(EnchantmentTags.TREASURE)) {
				minPrice = Math.min(64, minPrice * 2);
				maxPrice = Math.min(64, maxPrice * 2);
			}

			int rating;
			int ratingColor;
			String ratingLabel;
			if (emeraldCount <= minPrice) {
				rating = 0;
				ratingColor = OPTIMAL_COLOR;
				ratingLabel = "MIN";
			} else if (emeraldCount <= minPrice + (maxPrice - minPrice) / 3) {
				rating = 1;
				ratingColor = GOOD_COLOR;
				ratingLabel = "OK";
			} else {
				rating = 2;
				ratingColor = EXPENSIVE_COLOR;
				ratingLabel = "HIGH";
			}

			if (rating > worstRating) {
				worstRating = rating;
				color = ratingColor;
				label = ratingLabel;
			}
		}

		return Optional.of(new Evaluation(color, label, isMaxLevel, emeraldCount));
	}

	public record Evaluation(int color, String label, boolean isMaxLevel, int emeraldCount) {
	}
}