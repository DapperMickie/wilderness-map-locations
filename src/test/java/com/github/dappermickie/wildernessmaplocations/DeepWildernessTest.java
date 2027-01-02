package com.github.dappermickie.wildernessmaplocations;

import net.runelite.api.coords.WorldPoint;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class DeepWildernessTest
{
	@Test
	public void identifiesSurfaceLandmarks()
	{
		assertClosest("Rogues' Castle", 3285, 3942);
		assertClosest("Lava Maze TP", 3028, 3840);
		assertClosest("Maze Jump", 3092, 3880);
		assertClosest("Lavas Jump", 3200, 3807);
	}

	@Test
	public void keepsNearbyCallouts()
	{
		assertClosest("50 Port", 3307, 3916);
		assertClosest("Scorpia", 3235, 3945);
		assertClosest("Kbd Cage (N)", 3014, 3870);
		assertClosest("Rune Rock", 3055, 3889);
		assertClosest("Lavas", 3202, 3832);
	}

	private static void assertClosest(String name, int x, int y)
	{
		WorldPoint player = new WorldPoint(x, y, 0);
		assertEquals(name, ClosestLocationOverlay.getClosestLocation(player).getText());
	}
}
