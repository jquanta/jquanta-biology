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
}
