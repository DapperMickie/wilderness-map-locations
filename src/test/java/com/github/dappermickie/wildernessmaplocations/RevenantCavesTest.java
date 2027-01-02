package com.github.dappermickie.wildernessmaplocations;

import net.runelite.api.coords.WorldPoint;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class RevenantCavesTest
{
	@Test
	public void identifiesChambersFromRevenantSpawns()
	{
		assertClosest("Knights", 3209, 10216);
		assertClosest("Quads", 3167, 10195);
		assertClosest("Quads", 3186, 10191);
		assertClosest("Orks (N)", 3216, 10128);
		assertClosest("Orks (S)", 3221, 10095);
		assertClosest("Goblins", 3226, 10074);
	}

	@Test
	public void distinguishesEntrancesFromExitStairs()
	{
		assertClosest("40 Revs", 3126, 3832);
		assertClosest("26 Revs", 3068, 3739);
		assertClosest("17 Revs", 3075, 3653);
		assertClosest("Rev Exit (N)", 3124, 3805);
		assertClosest("Rev Exit (S)", 3102, 3655);
		assertClosest("40 Entry", 3241, 10233);
		assertClosest("26 Entry", 3187, 10127);
		assertClosest("17 Entry", 3197, 10056);
		assertClosest("N Exit", 3246, 10215);
		assertClosest("S Exit", 3217, 10058);
	}

	private static void assertClosest(String name, int x, int y)
	{
		WorldPoint player = new WorldPoint(x, y, 0);
		assertEquals(name, ClosestLocationOverlay.getClosestLocation(player).getText());
	}
}
