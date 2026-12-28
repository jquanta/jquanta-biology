package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.CaffeineAtNight.*;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CaffeineAtNightTest {

    @Test
    public void testHalfIsLeftAfterEachHalfLife() {
        Assertions.assertEquals(85, inMg(left(COFFEE, hours(0), HALF_LIFE)), 1e-9);
        Assertions.assertEquals(42.5, inMg(left(COFFEE, hours(4), HALF_LIFE)), 1e-9);
        Assertions.assertEquals(21.25, inMg(left(COFFEE, hours(8), HALF_LIFE)), 1e-9);
        Assertions.assertEquals(2.66, inMg(left(COFFEE, hours(20), HALF_LIFE)), 0.005);
    }

    @Test
    public void testStep2At23() {
        Assertions.assertEquals(25.3, inMg(left(COFFEE, FROM_16_TO_23, HALF_LIFE)), 0.05);
        Assertions.assertEquals(23.8, inMg(left(ENERGY_DRINK, FROM_16_TO_23, HALF_LIFE)), 0.05);
        Assertions.assertEquals(9.8, inMg(left(COLA, FROM_16_TO_23, HALF_LIFE)), 0.05);
        Assertions.assertEquals(30, 100 * left(COFFEE, FROM_16_TO_23, HALF_LIFE).divide(COFFEE).si, 0.5);
        Assertions.assertEquals(7.5, inMg(left(COFFEE, FROM_16_TO_23, hours(2))), 0.05);
        Assertions.assertEquals(46.3, inMg(left(COFFEE, FROM_16_TO_23, hours(8))), 0.05);
    }

    @Test
    public void testOurOwnUnit() {
        Density one = mg(1).divide(new Volume(1, Volume.Unit.L));
        Assertions.assertEquals(1, one.getInUnit(MG_PER_L), 1e-12);
    }

    @Test
    public void testStep4BodyMass() {
        Mass small = new Mass(40, Mass.Unit.kg);
        Mass large = new Mass(80, Mass.Unit.kg);
        Mass atNight = left(COFFEE, FROM_16_TO_23, HALF_LIFE);
        Assertions.assertEquals(24, water(small).getInUnit(Volume.Unit.L), 1e-9);
        Assertions.assertEquals(48, water(large).getInUnit(Volume.Unit.L), 1e-9);
        Assertions.assertEquals(3.5, concentration(COFFEE, small).getInUnit(MG_PER_L), 0.05);
        Assertions.assertEquals(1.8, concentration(COFFEE, large).getInUnit(MG_PER_L), 0.05);
        Assertions.assertEquals(1.05, concentration(atNight, small).getInUnit(MG_PER_L), 0.005);
        Assertions.assertEquals(0.53, concentration(atNight, large).getInUnit(MG_PER_L), 0.005);
        Assertions.assertEquals(2.1, perKilogram(COFFEE, small), 0.05);
        Assertions.assertEquals(1.1, perKilogram(COFFEE, large), 0.05);
        // The study found 37 liters, which is what we use for somebody of 62 kg
        Assertions.assertEquals(37, water(new Mass(62, Mass.Unit.kg)).getInUnit(Volume.Unit.L), 0.5);
    }

    @Test
    public void testStep5TheLastDrink() {
        Duration coffee = timeUntil(COFFEE, mg(10), HALF_LIFE);
        Assertions.assertEquals(12.3, coffee.getInUnit(Duration.Unit.h), 0.05);
        Assertions.assertEquals(10, inMg(left(COFFEE, coffee, HALF_LIFE)), 1e-9);
        Assertions.assertEquals("10:39", clock(23 - coffee.getInUnit(Duration.Unit.h)));
        Assertions.assertEquals("16:07", clock(23 - timeUntil(COLA, mg(10), HALF_LIFE).getInUnit(Duration.Unit.h)));
    }

    @Test
    public void testExtraChallengeThreeCoffees() {
        Assertions.assertEquals(44, inMg(threeCoffees()), 0.5);
    }

    private static double inMg(Mass mass) {
        return mass.getInUnit(Mass.Unit.mg);
    }
}
