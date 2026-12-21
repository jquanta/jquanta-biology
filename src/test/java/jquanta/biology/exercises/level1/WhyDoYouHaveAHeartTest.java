package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static jquanta.biology.exercises.level1.WhyDoYouHaveAHeart.*;

public class WhyDoYouHaveAHeartTest {

    @Test
    public void testFourTimesTheStepsIsTwiceAsFar() {
        Random random = new Random(1);
        Length near = averageDistance(100, random);
        Length far = averageDistance(400, random);
        Assertions.assertEquals(8, near.getInUnit(Length.Unit.mum), 0.3);
        Assertions.assertEquals(2, far.divide(near).si(), 0.1);
    }

    @Test
    public void testWanderingTakesLongerAndLonger() {
        Assertions.assertEquals(0.02, wanderingTime(micrometers(8)).si(), 1e-9);
        Assertions.assertEquals(0.08, wanderingTime(micrometers(16)).si(), 1e-9);
    }

    /** The same answer, with the formula of diffusion: time = distance² / (2 × diffusion), and the average of a bell curve. */
    @Test
    public void testAgreesWithTheFormula() {
        double diffusion = 2.5e-9; // m²/s, oxygen in water
        double expected = 1 / (2 * diffusion) * Math.PI / 2;
        Assertions.assertEquals(expected, wanderingTime(millimeters(1000)).si(), 0.01 * expected);
    }

    @Test
    public void testHeart() {
        FlowVolume flow = pumped(new Duration(30, Duration.Unit.s), 30);
        Assertions.assertEquals(4.2, flow.getInUnit(FlowVolume.Unit.L_min), 1e-9);
    }
}
