package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.FlattenTheCurve.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level2.FlattenTheCurve.Day;
import java.util.List;
import org.junit.jupiter.api.Test;

class FlattenTheCurveTest {

    @Test
    void nobodyAppearsOrDisappears() {
        for (Day day : withFewerContacts(25)) {
            assertEquals(PEOPLE, day.notInfected() + day.contagious() + day.immune(), 1);
        }
    }

    @Test
    void withoutContactsNobodyIsInfected() {
        assertEquals(PEOPLE - FIRST_CONTAGIOUS, epidemic(100, day -> 0).getLast().notInfected(), 1e-6);
    }

    /** The number at the end follows from a formula of Kermack and McKendrick. Steps of one day make it a bit larger. */
    @Test
    void agreesWithTheFormulaForTheTotal() {
        double infected = infected(withFewerContacts(0));
        assertEquals(infected, 1 - Math.exp(-INFECTS * infected), 0.02);
    }

    @Test
    void step1And2() {
        List<Day> nothing = withFewerContacts(0);
        assertEquals(1795, nothing.get(3).contagious(), 0.5);
        assertEquals(0.23, nothing.stream().mapToDouble(Day::contagious).max().orElseThrow() / PEOPLE, 0.005);
        assertEquals(62_000, mostBeds(nothing), 50);
        assertEquals(58, busiestDay(nothing));
        assertEquals(54, mostBeds(nothing) / BEDS, 0.5);
    }

    @Test
    void step3() {
        check(0, 62_000, 58, 89);
        check(25, 37_200, 88, 74);
        check(40, 17_700, 136, 55);
        check(50, 5_200, 240, 31);
        assertEquals(55, fewerContactsThatFit());
    }

    private static void check(int fewer, double beds, int day, int infected) {
        List<Day> days = withFewerContacts(fewer);
        assertEquals(beds, mostBeds(days), 50);
        assertEquals(day, busiestDay(days));
        assertEquals(infected, 100 * infected(days), 0.6);
    }

    @Test
    void step4() {
        assertEquals(23, latestStart(0.3));
        assertEquals(1100, mostBeds(startingOn(23, 0.3)), 50);
        assertEquals(4200, mostBeds(startingOn(30, 0.3)), 50);
        assertEquals(13_900, mostBeds(startingOn(37, 0.3)), 50);
    }

    @Test
    void step5() {
        List<Day> days = epidemic(400, day -> day < 23 || day >= 83 ? 1 : 0.3);
        assertEquals(59_200, mostBeds(days), 50);
        assertEquals(133, busiestDay(days));
        assertEquals(88, 100 * infected(days), 0.5);
    }
}
