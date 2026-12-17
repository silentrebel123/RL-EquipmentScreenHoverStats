package com.equipmenthoverstats;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.MenuEntry;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.widgets.Widget;
import net.runelite.api.widgets.WidgetUtil;
import net.runelite.client.game.ItemManager;
import net.runelite.client.game.ItemStats;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.tooltip.Tooltip;
import net.runelite.client.ui.overlay.tooltip.TooltipManager;

/**
 * Adds a tooltip with the stat changes from removing the hovered worn item.
 * Hover detection mirrors RuneLite's Item Stats overlay.
 */
class EquipmentHoverStatsOverlay extends Overlay
{
	private final Client client;
	private final ItemManager itemManager;
	private final TooltipManager tooltipManager;
	private final EquipmentHoverStatsConfig config;

	@Inject
	EquipmentHoverStatsOverlay(Client client, ItemManager itemManager, TooltipManager tooltipManager,
		EquipmentHoverStatsConfig config)
	{
		this.client = client;
		this.itemManager = itemManager;
		this.tooltipManager = tooltipManager;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_WIDGETS);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (client.isMenuOpen())
		{
			return null;
		}

		final MenuEntry[] menu = client.getMenu().getMenuEntries();
		if (menu.length == 0)
		{
			return null;
		}

		final Widget widget = menu[menu.length - 1].getWidget();
		if (widget == null || !isWornItemSlot(widget))
		{
			return null;
		}

		// Worn slot widgets hold the item in child 1
		final Widget itemWidget = widget.getChild(1);
		if (itemWidget == null || itemWidget.getItemId() < 0)
		{
			return null;
		}

		final ItemStats stats = itemManager.getItemStats(itemWidget.getItemId());
		if (stats == null || !stats.isEquipable() || stats.getEquipment() == null)
		{
			return null;
		}

		final String tooltip = new RemovalTooltipBuilder(
			config.colorGain(),
			config.colorLoss(),
			config.showWeight(),
			config.showCurrentValue()
		).build(stats);

		if (!tooltip.isEmpty())
		{
			tooltipManager.add(new Tooltip(tooltip));
		}

		return null;
	}

	private boolean isWornItemSlot(Widget widget)
	{
		final int group = WidgetUtil.componentToInterface(widget.getId());
		if (group == InterfaceID.WORNITEMS)
		{
			return true;
		}

		// The bank's worn equipment tab; check the parent to tell it apart from normal bank items
		return config.showInBank()
			&& group == InterfaceID.BANKMAIN
			&& widget.getParentId() == InterfaceID.Bankside.WORNOPS;
	}
}
