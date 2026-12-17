package com.equipmenthoverstats;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import java.awt.Color;
import net.runelite.api.EquipmentInventorySlot;
import net.runelite.client.game.ItemEquipmentStats;
import net.runelite.client.game.ItemStats;
import net.runelite.client.util.Text;
import org.junit.Test;

public class RemovalTooltipBuilderTest
{
	private static final ItemEquipmentStats SCIMITAR = ItemEquipmentStats.builder()
		.slot(EquipmentInventorySlot.WEAPON.getSlotIdx())
		.astab(7).aslash(45).acrush(-2)
		.str(44)
		.aspeed(4)
		.build();

	private static final ItemEquipmentStats PLATEBODY = ItemEquipmentStats.builder()
		.slot(EquipmentInventorySlot.BODY.getSlotIdx())
		.amagic(-30).arange(-10)
		.dstab(65).dslash(63).dcrush(55).dmagic(-6).drange(63)
		.build();

	@Test
	public void removingWeaponLeavesYouUnarmed()
	{
		final ItemEquipmentStats change = RemovalTooltipBuilder.changeOnRemove(SCIMITAR);
		assertEquals(-45, change.getAslash());
		assertEquals(-44, change.getStr());
		assertEquals(2, change.getAcrush());
		// Scimitar and unarmed are both speed 4
		assertEquals(0, change.getAspeed());
	}

	@Test
	public void removingArmourNegatesItsBonuses()
	{
		final ItemEquipmentStats change = RemovalTooltipBuilder.changeOnRemove(PLATEBODY);
		assertEquals(30, change.getAmagic());
		assertEquals(-65, change.getDstab());
		assertEquals(0, change.getAspeed());
	}

	@Test
	public void tooltipShowsLossesAndGains()
	{
		final String tooltip = Text.removeTags(
			new RemovalTooltipBuilder(Color.GREEN, Color.RED, true, false)
				.build(new ItemStats(true, 9.071, 0, PLATEBODY)));

		assertTrue(tooltip, tooltip.contains("Weight: -9.071"));
		assertTrue(tooltip, tooltip.contains("Magic: +30"));
		assertTrue(tooltip, tooltip.contains("Stab: -65"));
		assertFalse(tooltip, tooltip.contains("Speed"));
	}

	@Test
	public void weightCanBeHidden()
	{
		final String tooltip = new RemovalTooltipBuilder(Color.GREEN, Color.RED, false, false)
			.build(new ItemStats(true, 2.041, 0, SCIMITAR));
		assertFalse(tooltip, tooltip.contains("Weight"));
	}
}
