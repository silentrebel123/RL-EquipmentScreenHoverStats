package com.equipmenthoverstats;

import java.awt.Color;
import net.runelite.api.EquipmentInventorySlot;
import net.runelite.client.game.ItemEquipmentStats;
import net.runelite.client.game.ItemStats;
import net.runelite.client.ui.JagexColors;
import net.runelite.client.util.ColorUtil;
import net.runelite.client.util.QuantityFormatter;

/**
 * Builds the tooltip text for removing a worn item, styled like RuneLite's Item Stats tooltip.
 */
class RemovalTooltipBuilder
{
	// Unarmed attack speed is 4
	static final ItemEquipmentStats UNARMED = ItemEquipmentStats.builder().aspeed(4).build();
	private static final ItemEquipmentStats EMPTY = ItemEquipmentStats.builder().build();

	private final Color gain;
	private final Color loss;
	private final boolean showWeight;
	private final boolean showCurrentValue;

	RemovalTooltipBuilder(Color gain, Color loss, boolean showWeight, boolean showCurrentValue)
	{
		this.gain = gain;
		this.loss = loss;
		this.showWeight = showWeight;
		this.showCurrentValue = showCurrentValue;
	}

	/**
	 * The change in bonuses from removing a worn item: what is left in the slot minus the item.
	 * Removing a weapon leaves you unarmed, which has its own attack speed.
	 */
	static ItemEquipmentStats changeOnRemove(ItemEquipmentStats worn)
	{
		final ItemEquipmentStats after = worn.getSlot() == EquipmentInventorySlot.WEAPON.getSlotIdx() ? UNARMED : EMPTY;
		return ItemEquipmentStats.builder()
			.slot(worn.getSlot())
			.astab(after.getAstab() - worn.getAstab())
			.aslash(after.getAslash() - worn.getAslash())
			.acrush(after.getAcrush() - worn.getAcrush())
			.amagic(after.getAmagic() - worn.getAmagic())
			.arange(after.getArange() - worn.getArange())
			.dstab(after.getDstab() - worn.getDstab())
			.dslash(after.getDslash() - worn.getDslash())
			.dcrush(after.getDcrush() - worn.getDcrush())
			.dmagic(after.getDmagic() - worn.getDmagic())
			.drange(after.getDrange() - worn.getDrange())
			.str(after.getStr() - worn.getStr())
			.rstr(after.getRstr() - worn.getRstr())
			.mdmg(after.getMdmg() - worn.getMdmg())
			.prayer(after.getPrayer() - worn.getPrayer())
			.aspeed(after.getAspeed() - worn.getAspeed())
			.build();
	}

	String build(ItemStats stats)
	{
		final ItemEquipmentStats worn = stats.getEquipment();
		final ItemEquipmentStats change = changeOnRemove(worn);
		final StringBuilder b = new StringBuilder();

		if (showWeight)
		{
			b.append(row("Weight", stats.getWeight(), -stats.getWeight(), true, false));
		}

		b.append(row("Prayer", worn.getPrayer(), change.getPrayer(), false, false));
		b.append(row("Speed", worn.getAspeed(), change.getAspeed(), true, false));
		b.append(row("Melee Str", worn.getStr(), change.getStr(), false, false));
		b.append(row("Range Str", worn.getRstr(), change.getRstr(), false, false));
		b.append(row("Magic Dmg", worn.getMdmg(), change.getMdmg(), false, true));

		final StringBuilder attack = new StringBuilder();
		attack.append(row("Stab", worn.getAstab(), change.getAstab(), false, false));
		attack.append(row("Slash", worn.getAslash(), change.getAslash(), false, false));
		attack.append(row("Crush", worn.getAcrush(), change.getAcrush(), false, false));
		attack.append(row("Magic", worn.getAmagic(), change.getAmagic(), false, false));
		attack.append(row("Range", worn.getArange(), change.getArange(), false, false));
		if (attack.length() > 0)
		{
			b.append(ColorUtil.wrapWithColorTag("Attack Bonus</br>", JagexColors.MENU_TARGET)).append(attack);
		}

		final StringBuilder defence = new StringBuilder();
		defence.append(row("Stab", worn.getDstab(), change.getDstab(), false, false));
		defence.append(row("Slash", worn.getDslash(), change.getDslash(), false, false));
		defence.append(row("Crush", worn.getDcrush(), change.getDcrush(), false, false));
		defence.append(row("Magic", worn.getDmagic(), change.getDmagic(), false, false));
		defence.append(row("Range", worn.getDrange(), change.getDrange(), false, false));
		if (defence.length() > 0)
		{
			b.append(ColorUtil.wrapWithColorTag("Defence Bonus</br>", JagexColors.MENU_TARGET)).append(defence);
		}

		return b.toString();
	}

	/**
	 * @param inverse true when a higher value is worse (weight, attack speed ticks)
	 */
	private String row(String label, double current, double change, boolean inverse, boolean percent)
	{
		final String changeStr = formatChange(change, inverse, percent);
		final String suffix = percent ? "%" : "";

		if (showCurrentValue && (current != 0 || change != 0))
		{
			return label + ": " + QuantityFormatter.formatNumber(current) + suffix
				+ (changeStr.isEmpty() ? "" : " (" + changeStr + ")") + "</br>";
		}

		return changeStr.isEmpty() ? "" : label + ": " + changeStr + "</br>";
	}

	private String formatChange(double value, boolean inverse, boolean percent)
	{
		if (value == 0)
		{
			return "";
		}

		final boolean better = inverse ? value < 0 : value > 0;
		final String text = (value > 0 ? "+" : "") + QuantityFormatter.formatNumber(value) + (percent ? "%" : "");
		return ColorUtil.wrapWithColorTag(text, better ? gain : loss);
	}
}
