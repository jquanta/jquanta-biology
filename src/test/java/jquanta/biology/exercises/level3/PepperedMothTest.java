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
}
