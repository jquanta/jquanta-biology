package jquanta.biology.exercises.level3;

import static jquanta.biology.exercises.level3.PepperedMoth.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level3.PepperedMoth.*;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PepperedMothTest {

    private final Random random = new Random(1);

    @Test
    void oneDarkGeneIsEnough() {
        assertEquals(Color.DARK, new Moth(Gene.DARK, Gene.LIGHT).color());
        assertEquals(Color.DARK, new Moth(Gene.LIGHT, Gene.DARK).color());
        assertEquals(Color.LIGHT, new Moth(Gene.LIGHT, Gene.LIGHT).color());
    }

    @Test
    void twoDarkParentsCanHaveALightChild() {
        List<Moth> parents = List.of(new Moth(Gene.DARK, Gene.LIGHT), new Moth(Gene.LIGHT, Gene.DARK));
        assertTrue(share(Color.LIGHT, after(1, repeat(parents, 2000), new Survival(1, 1), random)) > 0.2);
    }

    @Test
    void almostNothingChangesIfBirdsEatNobody() {
        List<Moth> moths = population(0.3, MOTHS, random);
        assertEquals(0.3, share(Color.DARK, moths), 0.02);
        assertEquals(0.3, share(Color.DARK, after(20, moths, new Survival(1, 1), random)), 0.05);
    }

    /** The exact calculation, without chance, must give the same as 20,000 simulated moths. */
    @Test
    void agreesWithTheExactCalculation() {
        double light = Math.sqrt(0.99);
        for (int i = 0; i < 20; i++) {
            double lightMoths = 0.7 * light * light;
            double darkWithLight = light * (1 - light);
            light = (lightMoths + darkWithLight) / (1 - light * light + lightMoths);
        }
        List<Moth> moths = after(20, population(0.01, 100_000, random), new Survival(1, 0.7), random);
        assertEquals(1 - light * light, share(Color.DARK, moths), 0.04);
    }

    /** In 1924, Haldane calculated that dark moths had 50% more children. */
    @Test
    void agreesWithHaldane() {
        assertEquals(1.5, 1 / lightSurvivalInManchester(0.99, random), 0.15);
    }

    @Test
    void stopsIfNoMothSurvives() {
        List<Moth> moths = population(0.5, 100, random);
        assertThrows(IllegalStateException.class, () -> nextGeneration(moths, new Survival(0, 0), random));
    }

    private static List<Moth> repeat(List<Moth> moths, int times) {
        return java.util.Collections.nCopies(times, moths).stream().flatMap(List::stream).toList();
    }

    @Test
    void answersOfStep1() {
        double light = 1 - 963.0 / 4522;
        double dark = 1 - 100.0 / 342;
        assertEquals(0.79, light, 0.005);
        assertEquals(0.71, dark, 0.005);
        assertEquals(0.90, dark / light, 0.005);
        assertEquals(0.66, Math.pow(0.90, 4), 0.005);
    }

    @Test
    void answersOfStep3To5() {
        assertEquals(1.23, 1 / lightSurvivalInManchester(0.95, random), 0.06);
        assertEquals(0.65, darkSurvivalNearCambridge(random), 0.04);
        assertEquals(0.10, shareOfLightGenes(population(0.99, MOTHS, random)), 0.01);
    }

    /** With 20 moths, the dark ones are gone in about nine of the ten runs, without any birds. */
    @Test
    void onASmallIslandChanceDecides() {
        int gone = 0;
        int all = 0;
        for (int run = 0; run < 1000; run++) {
            double dark = share(Color.DARK, after(50, population(0.1, 20, random), new Survival(1, 1), random));
            gone += dark == 0 ? 1 : 0;
            all += dark == 1 ? 1 : 0;
        }
        assertEquals(0.91, gone / 1000.0, 0.03);
        assertEquals(0.02, all / 1000.0, 0.02);
    }

    @Test
    void twoDarkGenesAreSlowAtTheStart() {
        assertEquals(44, yearsWithTwoDarkGenes(0.7, random), 4);
    }

    @Test
    void inTwoCitiesBothColorsStay() {
        List<List<Moth>> cities = twoCities(0.05, 200, random);
        assertEquals(0.89, share(Color.DARK, cities.get(0)), 0.03);
        assertEquals(0.12, share(Color.DARK, cities.get(1)), 0.03);
        List<List<Moth>> alone = twoCities(0, 200, random);
        assertTrue(share(Color.DARK, alone.get(0)) > 0.98);
        assertTrue(share(Color.DARK, alone.get(1)) < 0.01);
    }
}
