package com.equipmenthoverstats;

import java.awt.Color;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(EquipmentHoverStatsConfig.GROUP)
public interface EquipmentHoverStatsConfig extends Config
{
	String GROUP = "equipmenthoverstats";

	@ConfigItem(
		keyName = "showWeight",
		name = "Show weight",
		description = "Show the weight change from removing the item",
		position = 1
	)
	default boolean showWeight()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showCurrentValue",
		name = "Show current value",
		description = "Show the item's current bonus next to the change, e.g. Stab: 14 (-14)",
		position = 2
	)
	default boolean showCurrentValue()
	{
		return false;
	}

	@ConfigItem(
		keyName = "showInBank",
		name = "Show in bank",
		description = "Also show the tooltip when hovering worn items in the bank's equipment tab",
		position = 3
	)
	default boolean showInBank()
	{
		return true;
	}

	@ConfigItem(
		keyName = "colorGain",
		name = "Gain color",
		description = "Color for changes that are an improvement",
		position = 4
	)
	default Color colorGain()
	{
		return new Color(0x33EE33);
	}

	@ConfigItem(
		keyName = "colorLoss",
		name = "Loss color",
		description = "Color for changes that are a loss",
		position = 5
	)
	default Color colorLoss()
	{
		return new Color(0xEE3333);
	}
}
