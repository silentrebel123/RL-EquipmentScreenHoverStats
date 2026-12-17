package com.equipmenthoverstats;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(
	name = "Equipment Hover Stats",
	description = "Shows the stats you lose by removing a worn item when you hover it in the equipment tab",
	tags = {"item", "stats", "equipment", "worn", "bonus", "hover", "tooltip", "unequip"}
)
public class EquipmentHoverStatsPlugin extends Plugin
{
	@Inject
	private OverlayManager overlayManager;

	@Inject
	private EquipmentHoverStatsOverlay overlay;

	@Provides
	EquipmentHoverStatsConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(EquipmentHoverStatsConfig.class);
	}

	@Override
	protected void startUp()
	{
		overlayManager.add(overlay);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
	}
}
