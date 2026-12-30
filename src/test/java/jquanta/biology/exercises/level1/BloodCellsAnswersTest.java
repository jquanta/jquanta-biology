package jquanta.biology.exercises.level1;

import static jquanta.biology.exercises.level1.BloodCells.*;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Checks the answers on the page of BloodCells.
 */
public class BloodCellsAnswersTest {

    private static final VolumetricObjectDensity IN_BLOOD =
            new VolumetricObjectDensity(5e15, VolumetricObjectDensity.Unit.per_m3);
    private static final Duration LIFE = new Duration(120, Duration.Unit.day);
    private static final Length WIDTH = new Length(7, Length.Unit.mum);
    private static final Dimensionless CELLS = numberOfCells(IN_BLOOD, new Volume(5, Volume.Unit.L));
    private static final Frequency SPEED = newCells(CELLS, LIFE);

    @Test
    public void testStep1And2() {
        Assertions.assertEquals(2.5e13, CELLS.si, 1e6);
        Assertions.assertEquals(3000, CELLS.si / 8.2e9, 60);
        Assertions.assertEquals(2_411_265, SPEED.si, 1);
    }

    @Test
    public void testStep3TheLine() {
        double kilometers = lengthOfTheLine(CELLS, WIDTH).getInUnit(Length.Unit.km);
        Assertions.assertEquals(175_000, kilometers, 1);
        Assertions.assertEquals(4.4, kilometers / 40_000, 0.05);
    }

    @Test
    public void testStep4And5() {
        Dimensionless donated = numberOfCells(IN_BLOOD, new Volume(0.5, Volume.Unit.L));
        Assertions.assertEquals(12, timeToMake(donated, SPEED).getInUnit(Duration.Unit.day), 1e-6);

        Volume yours = bloodOf(new Mass(50, Mass.Unit.kg));
        Assertions.assertEquals(3.3, yours.getInUnit(Volume.Unit.L), 0.05);
        Assertions.assertEquals(1.6e6, newCells(numberOfCells(IN_BLOOD, yours), LIFE).si, 0.05e6);
    }

    @Test
    public void testExtraChallenges() {
        Assertions.assertEquals(69e9, newCellsIn(SPEED, new Duration(8, Duration.Unit.h)), 0.5e9);
        Area surface = surfaceOf(CELLS, new Area(136, Area.Unit.mum2));
        Assertions.assertEquals(3400, surface.si, 1);
        Assertions.assertEquals(0.49, surface.si / 7000, 0.005);
        Assertions.assertEquals(0.2, widthOfTheGrain(WIDTH, 25_000).getInUnit(Length.Unit.mm), 0.006);
    }
}
