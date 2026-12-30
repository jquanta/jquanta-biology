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

    @Test
    public void testAnswersOfStep2To5() {
        Assertions.assertEquals(0.03, wanderingTime(micrometers(10)).si(), 0.002);
        Assertions.assertEquals(5, wanderingTime(millimeters(1)).getInUnit(Duration.Unit.min), 0.3);
        Assertions.assertEquals(9, wanderingTime(millimeters(10)).getInUnit(Duration.Unit.h), 0.4);
        Assertions.assertEquals(10, wanderingTime(millimeters(1000)).getInUnit(Duration.Unit.day) / 365, 0.1);
        Assertions.assertEquals(20, wanderingTime(micrometers(250)).si(), 0.6);
        Assertions.assertEquals(9, wanderingTime(millimeters(50)).getInUnit(Duration.Unit.day), 0.1);
        Assertions.assertEquals(0.8, wanderingTime(micrometers(50)).si(), 0.05);
        Assertions.assertEquals(3.1, wanderingTime(micrometers(100)).si(), 0.05);
    }

    @Test
    public void testAnswersOfStep3() {
        FlowVolume flow = pumped(new Duration(26, Duration.Unit.s), 30);
        Assertions.assertEquals(4.8, flow.getInUnit(FlowVolume.Unit.L_min), 0.05);
        Assertions.assertEquals(62, BLOOD.divide(flow).si(), 0.5);
        Volume inADay = flow.multiply(new Duration(1, Duration.Unit.day));
        Assertions.assertEquals(7000, inADay.getInUnit(Volume.Unit.L), 50);
        Assertions.assertEquals(1400, inADay.divide(BLOOD).si(), 10);
    }

    @Test
    public void testExtraChallenges() {
        Assertions.assertEquals(1.0e9, beatsInALife(30, 65), 0.05e9);
        Assertions.assertEquals(0.8e9, beatsInALife(600, 2.5), 0.05e9);
        Assertions.assertEquals(2.9e9, beatsInALife(70, 80), 0.05e9);

        Random random = new Random(1);
        Length near = averageDistanceInSpace(100, random);
        Length far = averageDistanceInSpace(400, random);
        Assertions.assertEquals(9.2, near.getInUnit(Length.Unit.mum), 0.1);
        Assertions.assertEquals(2, far.divide(near).si(), 0.05);

        Assertions.assertEquals(10.7, equallyFast(new Speed(0.0003, Speed.Unit.m_s)).getInUnit(Length.Unit.mum), 0.15);
    }
}
