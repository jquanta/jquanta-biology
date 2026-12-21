package jquanta.biology.exercises.level2;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static jquanta.biology.exercises.level2.GiraffeHeart.*;

public class GiraffeHeartTest {

    @Test
    public void testPressureOfBlood() {
        // 1 square meter of blood, 1 meter high, has a mass of 1060 kg, and so a weight of 1060 x 9.81 N
        Assertions.assertEquals(1060 * 9.81, pressureOfBlood(meters(1)).si, 0.001);
        Assertions.assertEquals(0, pressureOfBlood(meters(0)).si, 0.001);
    }

    @Test
    public void testHighestIsTheOppositeOfPressure() {
        Assertions.assertEquals(2.5, highest(pressureOfBlood(meters(2.5))).si, 1e-9);
    }

    /** Scientists measured about 200 mmHg at the heart of a giraffe. */
    @Test
    public void testAgreesWithRealGiraffes() {
        Assertions.assertEquals(200, atHeart(meters(1.5)).getInUnit(Pressure.Unit.mmHg), 25);
    }
}
