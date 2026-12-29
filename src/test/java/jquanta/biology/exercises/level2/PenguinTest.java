package jquanta.biology.exercises.level2;

import jquanta.biology.exercises.level2.Penguin.Sex;
import jquanta.biology.exercises.level2.Penguin.Species;
import org.djunits.quantity.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks that the file with the penguins is complete, and that every line is read in the right way.
 */
public class PenguinTest {

    private static final List<Penguin> ALL = Penguin.fromResource("/data/antarctica/palmer-station/penguins.csv");

    @Test
    public void testOneLine() {
        Penguin penguin = Penguin.parse(
                "Gentoo, Biscoe, 2009, 46.8, 14.3, 215, 4850, FEMALE, Nest never observed with full clutch.");
        assertEquals(Species.GENTOO, penguin.species());
        assertEquals("Biscoe", penguin.island());
        assertEquals(2009, penguin.year());
        assertEquals(46.8, penguin.beakLength().getInUnit(Length.Unit.mm), 1e-9);
        assertEquals(14.3, penguin.beakThickness().getInUnit(Length.Unit.mm), 1e-9);
        assertEquals(215, penguin.flipper().getInUnit(Length.Unit.mm), 1e-9);
        assertEquals(4.85, penguin.mass().getInUnit(Mass.Unit.kg), 1e-9);
        assertEquals(Sex.FEMALE, penguin.sex());
        assertEquals("Nest never observed with full clutch.", penguin.remark());
        assertTrue(penguin.isMeasured());
    }

    @Test
    public void testNotMeasured() {
        Penguin penguin = Penguin.parse("Adelie, Torgersen, 2007, NA, NA, NA, NA, NA, Adult not sampled.");
        assertNull(penguin.mass());
        assertNull(penguin.flipper());
        assertEquals(Sex.UNKNOWN, penguin.sex());
        assertFalse(penguin.isMeasured());
    }

    @Test
    public void testWrongFiles() {
        assertThrows(IllegalArgumentException.class, () -> Penguin.fromResource("/data/unicorns.csv"));
        assertThrows(IllegalArgumentException.class, () -> Penguin.parse("Adelie, Torgersen, 2007"));
    }

    @Test
    public void testTheWholeFile() {
        assertEquals(344, ALL.size());
        // We know what is missing: two penguins without any measurement, and nine more without a sex
        for (Function<Penguin, Object> number : List.<Function<Penguin, Object>>of(Penguin::beakLength, Penguin::beakThickness,
                Penguin::flipper, Penguin::mass)) {
            assertEquals(2, ALL.stream().filter(penguin -> number.apply(penguin) == null).count());
        }
        assertEquals(11, ALL.stream().filter(penguin -> penguin.sex() == Sex.UNKNOWN).count());
        // And no beak or penguin is impossible
        for (Penguin penguin : ALL.stream().filter(Penguin::isMeasured).toList()) {
            assertBetween(30, 60, penguin.beakLength().getInUnit(Length.Unit.mm));
            assertBetween(13, 22, penguin.beakThickness().getInUnit(Length.Unit.mm));
            assertBetween(170, 232, penguin.flipper().getInUnit(Length.Unit.mm));
            assertBetween(2700, 6300, penguin.mass().getInUnit(Mass.Unit.g));
        }
    }

    private static void assertBetween(double least, double most, double value) {
        assertTrue(value >= least && value <= most, value + " is not between " + least + " and " + most);
    }
}
