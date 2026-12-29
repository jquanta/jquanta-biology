package jquanta.biology.exercises.level2;

import jquanta.biology.exercises.level2.Penguin.Species;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks your methods in WhichPenguin. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class WhichPenguinTest {

    // Four penguins that we made up, and one that nobody measured
    private static final Penguin SMALL = Penguin.parse("Adelie, Dream, 2007, 36, 18, 185, 3000, FEMALE, NA");
    private static final Penguin LARGE = Penguin.parse("Adelie, Biscoe, 2007, 40, 20, 195, 4000, MALE, NA");
    private static final Penguin LONG_BEAK = Penguin.parse("Chinstrap, Dream, 2008, 50, 19, 195, 3500, NA, NA");
    private static final Penguin LONG_FLIPPER = Penguin.parse("Gentoo, Biscoe, 2008, 46, 15, 215, 5500, MALE, NA");
    private static final Penguin NOT_MEASURED = Penguin.parse("Adelie, Dream, 2007, NA, NA, NA, NA, NA, NA");

    private static final List<Penguin> FOUR = List.of(SMALL, LARGE, LONG_BEAK, LONG_FLIPPER);
    private static final List<Penguin> FIVE = List.of(SMALL, NOT_MEASURED, LARGE, LONG_BEAK, LONG_FLIPPER);

    @Disabled("Step 1: remove this line")
    @Test
    public void testCount() {
        assertEquals(2, WhichPenguin.count(FIVE, Species.ADELIE, "Dream"));
        assertEquals(1, WhichPenguin.count(FIVE, Species.GENTOO, "Biscoe"));
        assertEquals(0, WhichPenguin.count(FIVE, Species.GENTOO, "Dream"));
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testMeasured() {
        List<Penguin> measured = WhichPenguin.measured(FIVE);

        assertNotNull(measured, "measured still returns null");
        // The chinstrap stays: only its sex is unknown
        assertEquals(FOUR, measured);
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testAverage() {
        assertEquals(4000, WhichPenguin.average(FOUR, WhichPenguin::grams), 1e-6);
        assertEquals(43, WhichPenguin.average(FOUR, WhichPenguin::beak), 1e-6);
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testLongBeaks() {
        // The average beak is 43 mm long
        List<Penguin> longBeaks = WhichPenguin.longBeaks(FOUR);

        assertNotNull(longBeaks, "longBeaks still returns null");
        assertEquals(List.of(LONG_BEAK, LONG_FLIPPER), longBeaks);
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testGuess() {
        WhichPenguin.Rule rule = new WhichPenguin.Rule(205, 45);

        assertNotNull(rule.guess(SMALL), "guess still returns null");
        assertEquals(Species.ADELIE, rule.guess(SMALL));
        assertEquals(Species.CHINSTRAP, rule.guess(LONG_BEAK));
        // This beak is long too, but the flipper comes first
        assertEquals(Species.GENTOO, rule.guess(LONG_FLIPPER));
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testRight() {
        assertEquals(4, WhichPenguin.right(FOUR, new WhichPenguin.Rule(205, 45)));
        // If the limit for the beak is 38 mm, the large Adelie looks like a chinstrap
        assertEquals(3, WhichPenguin.right(FOUR, new WhichPenguin.Rule(205, 38)));
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testBestRule() {
        WhichPenguin.Rule best = WhichPenguin.bestRule(FOUR);

        assertNotNull(best, "bestRule still returns null");
        assertEquals(4, WhichPenguin.right(FOUR, best));
    }

    @Disabled("Step 5: remove this line")
    @Test
    public void testRightSex() {
        // Nobody knows the sex of the chinstrap, so it doesn't count
        assertEquals(3, WhichPenguin.rightSex(FOUR, penguin -> 3500));
        assertEquals(2, WhichPenguin.rightSex(FOUR, penguin -> 4500));
        assertEquals(2, WhichPenguin.rightSex(FOUR, penguin -> penguin.species() == Species.GENTOO ? 6000 : 3500));
    }
}
