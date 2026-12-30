package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.CaffeineAtNight.*;

import java.util.List;
import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CaffeineAtNightTest {

    @Test
    public void testHalfIsLeftAfterEachHalfLife() {
        Assertions.assertEquals(60, inMg(left(COFFEE, hours(0), HALF_LIFE)), 1e-9);
        Assertions.assertEquals(30, inMg(left(COFFEE, hours(4), HALF_LIFE)), 1e-9);
        Assertions.assertEquals(15, inMg(left(COFFEE, hours(8), HALF_LIFE)), 1e-9);
        Assertions.assertEquals(1.875, inMg(left(COFFEE, hours(20), HALF_LIFE)), 1e-9);
    }

    @Test
    public void testStep2At23() {
        Assertions.assertEquals(17.8, inMg(left(COFFEE, FROM_16_TO_23, HALF_LIFE)), 0.05);
        Assertions.assertEquals(23.8, inMg(left(ENERGY_DRINK, FROM_16_TO_23, HALF_LIFE)), 0.05);
        Assertions.assertEquals(9.8, inMg(left(COLA, FROM_16_TO_23, HALF_LIFE)), 0.05);
        Assertions.assertEquals(30, 100 * left(COFFEE, FROM_16_TO_23, HALF_LIFE).divide(COFFEE).si, 0.5);
        Assertions.assertEquals(5.3, inMg(left(COFFEE, FROM_16_TO_23, hours(2))), 0.05);
        Assertions.assertEquals(32.7, inMg(left(COFFEE, FROM_16_TO_23, hours(8))), 0.05);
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
        Assertions.assertEquals(2.5, concentration(COFFEE, small).getInUnit(MG_PER_L), 0.05);
        Assertions.assertEquals(1.25, concentration(COFFEE, large).getInUnit(MG_PER_L), 0.05);
        Assertions.assertEquals(0.74, concentration(atNight, small).getInUnit(MG_PER_L), 0.005);
        Assertions.assertEquals(0.37, concentration(atNight, large).getInUnit(MG_PER_L), 0.005);
        Assertions.assertEquals(1.5, perKilogram(COFFEE, small), 1e-9);
        Assertions.assertEquals(0.75, perKilogram(COFFEE, large), 1e-9);
        // The study found 37 liters, which is what we use for somebody of 62 kg
        Assertions.assertEquals(37, water(new Mass(62, Mass.Unit.kg)).getInUnit(Volume.Unit.L), 0.5);
    }

    @Test
    public void testStep5TheLastDrink() {
        Duration coffee = timeUntil(COFFEE, mg(10), HALF_LIFE);
        Assertions.assertEquals(10.3, coffee.getInUnit(Duration.Unit.h), 0.05);
        Assertions.assertEquals(10, inMg(left(COFFEE, coffee, HALF_LIFE)), 1e-9);
        Assertions.assertEquals("12:40", clock(23 - coffee.getInUnit(Duration.Unit.h)));
        Assertions.assertEquals(12, timeUntil(ENERGY_DRINK, mg(10), HALF_LIFE).getInUnit(Duration.Unit.h), 1e-9);
        Assertions.assertEquals(6.9, timeUntil(COLA, mg(10), HALF_LIFE).getInUnit(Duration.Unit.h), 0.05);
        Assertions.assertEquals("16:07", clock(23 - timeUntil(COLA, mg(10), HALF_LIFE).getInUnit(Duration.Unit.h)));
    }

    private static double inMg(Mass mass) {
        return mass.getInUnit(Mass.Unit.mg);
    }

    @Test
    public void testExtraChallengeThreeCoffees() {
        Assertions.assertEquals(105, inMg(threeCoffees(16)), 0.5);
        Assertions.assertEquals(31, inMg(threeCoffees(23)), 0.5);
        Assertions.assertEquals(0, inMg(threeCoffees(7.9)), 1e-9);
    }

    @Test
    public void testExtraChallengeEveryDay() {
        List<Mass> fast = everyDay(HALF_LIFE, 14);
        Assertions.assertEquals(61, inMg(fast.get(1)), 0.5);
        Assertions.assertEquals(61, inMg(fast.get(13)), 0.5);
        List<Mass> slow = everyDay(hours(15), 14);
        Assertions.assertEquals(80, inMg(slow.get(1)), 0.5);
        Assertions.assertEquals(90, inMg(slow.get(6)), 0.6);
        Assertions.assertEquals(90, inMg(slow.get(13)), 0.6);
        Assertions.assertEquals(65, inMg(left(slow.get(13), FROM_16_TO_23, hours(15))), 0.5);
    }

    @Test
    public void testExtraChallengeTheFirst45Minutes() {
        List<Mass> minutes = slowly(COFFEE, 45, 7 * 60);
        double top = minutes.stream().mapToDouble(CaffeineAtNightTest::inMg).max().orElseThrow();
        Assertions.assertEquals(56.4, top, 0.1);
        Assertions.assertEquals(top, inMg(minutes.get(44)), 1e-9);
        Assertions.assertEquals(19, inMg(minutes.get(7 * 60 - 1)), 0.5);
    }
}
