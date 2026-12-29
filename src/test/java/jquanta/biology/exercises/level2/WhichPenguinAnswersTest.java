package jquanta.biology.exercises.level2;

import jquanta.biology.exercises.level2.Penguin.Sex;
import jquanta.biology.exercises.level2.Penguin.Species;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.ToDoubleFunction;

import static jquanta.biology.exercises.level2.WhichPenguin.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks the solution, and the answers that the assignment mentions.
 */
public class WhichPenguinAnswersTest {

    private static final List<Penguin> MEASURED = measured(ALL);

    @Test
    public void testTheFile() {
        assertEquals(344, ALL.size());
        // 19 values are missing: four measurements and the sex of two penguins, and only the sex of nine others
        assertEquals(2, ALL.stream().filter(penguin -> !penguin.isMeasured()).count());
        assertEquals(9, MEASURED.stream().filter(penguin -> penguin.sex() == Sex.UNKNOWN).count());
        assertEquals("Adult not sampled.", ALL.get(3).remark());
        assertFalse(ALL.get(3).isMeasured());
    }

    @Test
    public void testStep1Islands() {
        assertCounts(Species.ADELIE, 44, 56, 52);
        assertCounts(Species.CHINSTRAP, 0, 68, 0);
        assertCounts(Species.GENTOO, 124, 0, 0);
    }

    private static void assertCounts(Species species, int biscoe, int dream, int torgersen) {
        assertEquals(List.of(biscoe, dream, torgersen), ISLANDS.stream().map(island -> count(ALL, species, island)).toList());
    }

    @Test
    public void testStep2Missing() {
        assertThrows(NullPointerException.class, () -> average(ALL, WhichPenguin::grams));
        assertEquals(342, MEASURED.size());
        assertEquals(4202, average(MEASURED, WhichPenguin::grams), 0.5);
        assertEquals(4177, averageWithZeros(ALL), 0.5);
        assertSizes(Species.ADELIE, 38.8, 18.3, 190, 3701);
        assertSizes(Species.CHINSTRAP, 48.8, 18.4, 196, 3733);
        assertSizes(Species.GENTOO, 47.5, 15.0, 217, 5076);
    }

    private static void assertSizes(Species species, double beak, double thickness, double flipper, double grams) {
        List<Penguin> penguins = only(MEASURED, species);
        assertEquals(beak, average(penguins, WhichPenguin::beak), 0.05);
        assertEquals(thickness, average(penguins, WhichPenguin::thickness), 0.05);
        assertEquals(flipper, average(penguins, WhichPenguin::flipper), 0.5);
        assertEquals(grams, average(penguins, WhichPenguin::grams), 0.5);
    }

    @Test
    public void testStep3LongBeaks() {
        assertThickness(MEASURED, 17.9, 16.5);
        assertThickness(only(MEASURED, Species.ADELIE), 18.0, 18.7);
        assertThickness(only(MEASURED, Species.CHINSTRAP), 17.5, 19.1);
        assertThickness(only(MEASURED, Species.GENTOO), 14.5, 15.6);
    }

    private static void assertThickness(List<Penguin> penguins, double shortBeaks, double longBeaks) {
        assertEquals(shortBeaks, average(shortBeaks(penguins), WhichPenguin::thickness), 0.05);
        assertEquals(longBeaks, average(longBeaks(penguins), WhichPenguin::thickness), 0.05);
    }

    @Test
    public void testStep4TheRule() {
        assertEquals(223, LEARN.size());
        assertEquals(119, TEST.size());
        Rule best = bestRule(LEARN);
        assertEquals(new Rule(206, 44.5), best);
        assertEquals(214, right(LEARN, best));
        assertEquals(110, right(TEST, best));
        assertEquals(96, 100.0 * 214 / 223, 0.5);
        assertEquals(92, 100.0 * 110 / 119, 0.5);
        // Always "Adelie"
        assertEquals(99, only(LEARN, Species.ADELIE).size());
        assertEquals(52, only(TEST, Species.ADELIE).size());
        assertEquals(44, 100.0 * 99 / 223, 0.5);
        assertEquals(44, 100.0 * 52 / 119, 0.5);
    }

    @Test
    public void testStep4TheMistakes() {
        Rule best = bestRule(LEARN);
        List<Penguin> wrong = TEST.stream().filter(penguin -> best.guess(penguin) != penguin.species()).toList();
        assertEquals(9, wrong.size());
        List<Penguin> chinstraps = only(wrong, Species.CHINSTRAP);
        assertEquals(6, chinstraps.size());
        List<Penguin> longFlippers = chinstraps.stream().filter(penguin -> best.guess(penguin) == Species.GENTOO).toList();
        assertEquals(4, longFlippers.size());
        assertTrue(longFlippers.stream().allMatch(penguin -> thickness(penguin) >= 19));
        assertTrue(only(MEASURED, Species.GENTOO).stream().allMatch(penguin -> thickness(penguin) < 19));
    }

    @Test
    public void testStep5MaleOrFemale() {
        double limit = average(LEARN, WhichPenguin::grams);
        assertEquals(4197, limit, 0.5);
        ToDoubleFunction<Penguin> own = penguin -> limitOf(LEARN, penguin.species());
        assertRight(only(TEST, Species.ADELIE), limit, own, 35, 42, 52);
        assertRight(only(TEST, Species.CHINSTRAP), limit, own, 14, 21, 24);
        assertRight(only(TEST, Species.GENTOO), limit, own, 21, 39, 41);
        assertRight(TEST, limit, own, 70, 102, 117);
        assertEquals(60, 100.0 * 70 / 117, 0.5);
        assertEquals(87, 100.0 * 102 / 117, 0.5);
    }

    private static void assertRight(List<Penguin> penguins, double limit, ToDoubleFunction<Penguin> own, int one, int each, int of) {
        assertEquals(one, rightSex(penguins, penguin -> limit));
        assertEquals(each, rightSex(penguins, own));
        assertEquals(of, knownSex(penguins).size());
    }

    /** The patients that got better, of all patients: small stones, large stones, and both. */
    @Test
    public void testKidneyStones() {
        assertEquals(93, 100.0 * 81 / 87, 0.5);
        assertEquals(87, 100.0 * 234 / 270, 0.5);
        assertEquals(73, 100.0 * 192 / 263, 0.5);
        assertEquals(69, 100.0 * 55 / 80, 0.5);
        assertEquals(78, 100.0 * (81 + 192) / (87 + 263), 0.5);
        assertEquals(83, 100.0 * (234 + 55) / (270 + 80), 0.5);
    }

    @Test
    public void testExtraChallenges() {
        Rule best = bestRule(LEARN);
        assertEquals(17.5, bestThickness(LEARN, best), 1e-9);
        assertEquals(115, rightWithThinBeaks(TEST, best, 17.5));
        assertEquals(106, rightNeighbors(LEARN, TEST, List.of(WhichPenguin::beak, WhichPenguin::thickness, WhichPenguin::flipper,
                WhichPenguin::grams)));
        assertEquals(119, rightNeighbors(LEARN, TEST, fair(LEARN)));
        assertEquals(59, rightSex(TEST, penguin -> 0));
    }

    @Test
    public void testTheWindows() {
        assertNotNull(thicknessChart(MEASURED));
        assertNotNull(beakDrawing(MEASURED));
    }
}
