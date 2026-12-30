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

    @Test
    public void testAnswersOfTheSteps() {
        Assertions.assertEquals(23, inMmHg(pressureOfBlood(meters(0.3))), 0.5);
        Assertions.assertEquals(70, 93 - inMmHg(pressureOfBlood(meters(0.3))), 0.5);
        Assertions.assertEquals(217, inMmHg(atHeart(meters(1.5))), 0.5);
        Assertions.assertEquals(334, inMmHg(atHeart(meters(3))), 0.5);
        Assertions.assertEquals(1.2, highest(mmHg(93)).si, 0.05);
        Assertions.assertEquals(334, inMmHg(atHeart(meters(1.5)).add(pressureOfBlood(meters(1.5)))), 0.5);
        Assertions.assertEquals(880, inMmHg(atHeart(meters(10))), 0.5);
        Assertions.assertEquals(7.7, highest(mmHg(600)).si, 0.05);
    }

    @Test
    public void testAnswersOfTheExtraChallenges() {
        Assertions.assertEquals(187, 93 + inMmHg(pressureOfBlood(meters(1.2))), 0.5);
        Assertions.assertEquals(7.2, highest(mmHg(93), GiraffeHeart.MOON).si, 0.05);
        Assertions.assertEquals(74, 93 - inMmHg(pressureOfBlood(meters(1.5), GiraffeHeart.MOON)), 0.5);
        Assertions.assertEquals(54, 93 - inMmHg(pressureOfBlood(meters(3), GiraffeHeart.MOON)), 0.5);
        Assertions.assertEquals(3.85, highest(mmHg(300)).si, 0.01);
    }

    private static double inMmHg(Pressure pressure) {
        return pressure.getInUnit(Pressure.Unit.mmHg);
    }
}
