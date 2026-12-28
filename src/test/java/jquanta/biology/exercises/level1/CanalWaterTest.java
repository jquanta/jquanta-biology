package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in CanalWater. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class CanalWaterTest {

    private static final Volume TWO_CUBIC_METERS = new Volume(2, Volume.Unit.m3);

    @Disabled("Step 1: remove this line")
    @Test
    public void testNumberIn() {
        VolumetricObjectDensity tenPerCubicMeter = new VolumetricObjectDensity(10, VolumetricObjectDensity.Unit.per_m3);

        Assertions.assertEquals(20, CanalWater.numberIn(tenPerCubicMeter, TWO_CUBIC_METERS), 0.001);
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testBoxAround() {
        // A box of 5 by 2 by 2 meters
        Volume box = CanalWater.boxAround(new Length(5, Length.Unit.m), new Length(2, Length.Unit.m));

        Assertions.assertNotNull(box, "boxAround still returns null");
        Assertions.assertEquals(20, box.getInUnit(Volume.Unit.m3), 0.001);
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testHowManyFit() {
        // A liter is a thousandth of a cubic meter
        Assertions.assertEquals(2000, CanalWater.howManyFit(new Volume(1, Volume.Unit.L), TWO_CUBIC_METERS), 0.001);
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testMagnified() {
        Length image = CanalWater.magnified(new Length(3, Length.Unit.mm), 10);

        Assertions.assertNotNull(image, "magnified still returns null");
        Assertions.assertEquals(3, image.getInUnit(Length.Unit.cm), 0.001);
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testFitInside() {
        // A ball that is twice as wide is as big as 8 small ones
        Assertions.assertEquals(8, CanalWater.fitInside(2), 0.001);
        Assertions.assertEquals(27, CanalWater.fitInside(3), 0.001);
    }
}
