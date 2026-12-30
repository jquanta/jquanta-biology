package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static jquanta.biology.exercises.level1.BillionBacteria.*;

public class BillionBacteriaTest {

    @Test
    public void testOneBecomesEightInThreeSteps() {
        Assertions.assertEquals(60, timeToReach(8).getInUnit(Duration.Unit.min), 0.001);
        Assertions.assertEquals(0, timeToReach(1).si, 0.001);
    }

    @Test
    public void testTheTubeNeverOverflows() {
        Mass mass = ONE_BACTERIUM;
        for (int i = 0; i < 100; i++) {
            Mass next = afterOneDoubling(mass);
            Assertions.assertTrue(next.ge(mass));
            mass = next;
        }
        Assertions.assertEquals(1, mass.divide(FULL_TUBE).si, 1e-9);
    }

    @Test
    public void testWithEnoughFoodItDoubles() {
        Assertions.assertEquals(2, afterOneDoubling(ONE_BACTERIUM).divide(ONE_BACTERIUM).si, 1e-6);
    }

    @Test
    public void testBacteriaAfter() {
        Duration hour = new Duration(1, Duration.Unit.h);
        Assertions.assertEquals(8000, bacteriaAfter(1000, hour, DOUBLING), 0.001);
        Assertions.assertEquals(2000, bacteriaAfter(1000, hour, hour), 0.001);
    }

    @Test
    public void testAnswersOfStep1And2() {
        Assertions.assertEquals(10, timeToReach(1e9).getInUnit(Duration.Unit.h), 1e-6);
        Assertions.assertEquals(1, ONE_BACTERIUM.scaleBy(1e9).getInUnit(Mass.Unit.mg), 1e-9);
        double you = timeToReach(new Mass(50, Mass.Unit.kg)).getInUnit(Duration.Unit.h);
        double earth = timeToReach(new Mass(5.97e24, Mass.Unit.kg)).getInUnit(Duration.Unit.h);
        Assertions.assertEquals(18.67, you, 0.01);
        Assertions.assertEquals(44.33, earth, 0.01);
        Assertions.assertEquals(26, earth - you, 0.5);
    }

    @Test
    public void testAnswersOfStep3And4() {
        Mass mass = ONE_BACTERIUM;
        for (int i = 0; i < 24; i++) {
            mass = afterOneDoubling(mass);
        }
        Assertions.assertEquals(16.8e6, mass.divide(ONE_BACTERIUM).si, 0.1e6);
        for (int i = 24; i < 36; i++) {
            mass = afterOneDoubling(mass);
        }
        Assertions.assertTrue(mass.divide(FULL_TUBE).si > 0.95);

        Duration fourHours = new Duration(4, Duration.Unit.h);
        Assertions.assertEquals(4.1e6, bacteriaAfter(1000, fourHours, DOUBLING), 0.05e6);
        Assertions.assertEquals(1320, bacteriaAfter(1000, fourHours, new Duration(10, Duration.Unit.h)), 1);
    }

    @Test
    public void testExtraChallenges() {
        Assertions.assertEquals(200, timeToReach(1000).getInUnit(Duration.Unit.min), 1e-6);
        Assertions.assertEquals(11, timeUntilHalfFull(FULL_TUBE).getInUnit(Duration.Unit.h), 1e-6);
        Assertions.assertEquals(20, timeUntilHalfFull(FULL_TUBE.scaleBy(2)).subtract(timeUntilHalfFull(FULL_TUBE))
                .getInUnit(Duration.Unit.min), 1e-6);
        Assertions.assertEquals(29, dayWhenHalfFull(30));
    }
}
