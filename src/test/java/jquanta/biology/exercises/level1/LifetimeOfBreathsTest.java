package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in LifetimeOfBreaths. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class LifetimeOfBreathsTest {

    @Disabled("Step 1: remove this line")
    @Test
    public void testAirFlow() {
        // 30 breaths of 2 liters in a minute are 60 liters in a minute, so 1 liter in a second
        FlowVolume flow = LifetimeOfBreaths.airFlow(new Volume(2, Volume.Unit.L), 30);

        Assertions.assertNotNull(flow, "airFlow still returns null");
        Assertions.assertEquals(0.001, flow.si, 1e-9);
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testAirIn() {
        FlowVolume oneLiterPerSecond = new Volume(1, Volume.Unit.L).divide(new Duration(1, Duration.Unit.s));
        Volume air = LifetimeOfBreaths.airIn(oneLiterPerSecond, new Duration(1, Duration.Unit.h));

        Assertions.assertNotNull(air, "airIn still returns null");
        Assertions.assertEquals(3600, air.getInUnit(Volume.Unit.L), 0.001);
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testOxygenFrom() {
        // Your body takes 5% out of the air. Of 20 cubic meters of air, that is 1 cubic meter of oxygen: 1.33 kg
        Mass oxygen = LifetimeOfBreaths.oxygenFrom(new Volume(20, Volume.Unit.m3));

        Assertions.assertNotNull(oxygen, "oxygenFrom still returns null");
        Assertions.assertEquals(1.33, oxygen.getInUnit(Mass.Unit.kg), 0.001);
    }

    @Disabled("Step 5: remove this line")
    @Test
    public void testTreesFor() {
        double trees = LifetimeOfBreaths.treesFor(new Mass(100, Mass.Unit.kg), new Mass(20, Mass.Unit.kg));

        Assertions.assertEquals(5, trees, 0.001);
    }
}
