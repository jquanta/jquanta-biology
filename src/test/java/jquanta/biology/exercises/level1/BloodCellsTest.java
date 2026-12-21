package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;
import org.djunits.unit.Unitless;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in BloodCells. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class BloodCellsTest {

    private static final Dimensionless THOUSAND_CELLS = cells(1000);

    @Disabled("Step 1: remove this line")
    @Test
    public void testNumberOfCells() {
        VolumetricObjectDensity tenPerCubicMeter = new VolumetricObjectDensity(10, VolumetricObjectDensity.Unit.per_m3);
        Dimensionless cells = BloodCells.numberOfCells(tenPerCubicMeter, new Volume(3, Volume.Unit.m3));

        Assertions.assertNotNull(cells, "numberOfCells still returns null");
        Assertions.assertEquals(30, cells.si, 0.001);
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testNewCells() {
        // 1000 cells that live 100 seconds: every second, 10 of them die
        Frequency speed = BloodCells.newCells(THOUSAND_CELLS, new Duration(100, Duration.Unit.s));

        Assertions.assertNotNull(speed, "newCells still returns null");
        Assertions.assertEquals(10, speed.si, 0.001);
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testLengthOfTheLine() {
        Length line = BloodCells.lengthOfTheLine(THOUSAND_CELLS, new Length(2, Length.Unit.mm));

        Assertions.assertNotNull(line, "lengthOfTheLine still returns null");
        Assertions.assertEquals(2, line.si, 0.001);
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testTimeToMake() {
        Duration time = BloodCells.timeToMake(THOUSAND_CELLS, new Frequency(10, Frequency.Unit.Hz));

        Assertions.assertNotNull(time, "timeToMake still returns null");
        Assertions.assertEquals(100, time.si, 0.001);
    }

    @Disabled("Step 5: remove this line")
    @Test
    public void testBloodOf() {
        // 7% of 106 kg is 7.42 kg of blood. One liter weighs 1.06 kg, so that is 7 liters.
        Volume blood = BloodCells.bloodOf(new Mass(106, Mass.Unit.kg));

        Assertions.assertNotNull(blood, "bloodOf still returns null");
        Assertions.assertEquals(7, blood.getInUnit(Volume.Unit.L), 0.001);
    }

    private static Dimensionless cells(double number) {
        return new Dimensionless(number, Unitless.BASE);
    }
}
