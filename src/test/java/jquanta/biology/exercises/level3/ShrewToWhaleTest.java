package jquanta.biology.exercises.level3;

import static jquanta.biology.exercises.level3.ShrewToWhale.*;

import java.util.List;
import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShrewToWhaleTest {

    private static final Line POWER = fit(ANIMALS, animal -> animal.atRest().getInUnit(Power.Unit.W));
    private static final Line HEART = fit(ANIMALS, Animal::beatsPerMinute);
    private static final Line LIFE = fit(ANIMALS, animal -> animal.longestLife().divide(YEAR).si);

    @Test
    public void testStep1PerKilogram() {
        double[] expected = {41.4, 15.1, 6.8, 3.4, 1.2, 0.9, 0.6};
        for (int i = 0; i < expected.length; i++) {
            Assertions.assertEquals(expected[i], ANIMALS.get(i).wattsPerKilogram(), 0.05, ANIMALS.get(i).name());
        }
        Assertions.assertEquals(65, SHREW.wattsPerKilogram() / ELEPHANT.wattsPerKilogram(), 0.5);
    }

    @Test
    public void testStep2FromMouseToElephant() {
        Assertions.assertEquals(55_300, watts(scaleUp(MOUSE, ELEPHANT.mass(), 1)), 50);
        Assertions.assertEquals(939, watts(scaleUp(MOUSE, ELEPHANT.mass(), 2.0 / 3)), 0.5);
        Assertions.assertEquals(2601, watts(scaleUp(MOUSE, ELEPHANT.mass(), 0.75)), 0.5);
        Assertions.assertEquals(204_000, ELEPHANT.mass().divide(MOUSE.mass()).si, 500);
    }

    /** Animals that are exactly on a line with slope 3/4 must give that slope back. */
    @Test
    public void testFitFindsAnExactLine() {
        List<Animal> exact = List.of(Animal.of("A", 1000, 3, 1, 1), Animal.of("B", 10_000, 3 * Math.pow(10, 0.75), 1, 1),
                Animal.of("C", 1e6, 3 * Math.pow(1000, 0.75), 1, 1));
        Line line = fit(exact, animal -> watts(animal.atRest()));
        Assertions.assertEquals(0.75, line.slope(), 1e-9);
        Assertions.assertEquals(Math.log10(3), line.start(), 1e-9);
        Assertions.assertEquals(3, watts(predict(line, new Mass(1, Mass.Unit.kg))), 1e-9);
    }

    @Test
    public void testStep3TheLine() {
        Assertions.assertEquals(0.70, POWER.slope(), 0.005);
        Assertions.assertEquals(0.73, fit(without(SHREW), animal -> watts(animal.atRest())).slope(), 0.005);
        Assertions.assertEquals(0.67, fit(without(ELEPHANT), animal -> watts(animal.atRest())).slope(), 0.006);
        Assertions.assertEquals(12.7, predict(POWER, BLUE_WHALE).getInUnit(Power.Unit.kW), 0.05);
        Assertions.assertEquals(16.7, scaleUp(ELEPHANT, BLUE_WHALE, 2.0 / 3).getInUnit(Power.Unit.kW), 0.05);
        Assertions.assertEquals(21.3, scaleUp(ELEPHANT, BLUE_WHALE, 0.75).getInUnit(Power.Unit.kW), 0.05);
    }

    @Test
    public void testStep4HeartAndLife() {
        Assertions.assertEquals(-0.24, HEART.slope(), 0.005);
        Assertions.assertEquals(0.26, LIFE.slope(), 0.005);
        Assertions.assertEquals(16, Math.pow(10, HEART.at(logMass(BLUE_WHALE))), 0.5);
    }

    @Test
    public void testStep5Heartbeats() {
        double[] expected = {1.15, 1.26, 0.65, 1.81, 4.51, 0.69, 1.26};
        for (int i = 0; i < expected.length; i++) {
            Assertions.assertEquals(expected[i], ANIMALS.get(i).heartbeats() / 1e9, 0.006, ANIMALS.get(i).name());
        }
        Assertions.assertEquals(2.9, 70 * YEAR.scaleBy(80).getInUnit(Duration.Unit.min) / 1e9, 0.05);
        Assertions.assertEquals(0.87, WHALE_BEATS_PER_MINUTE * WHALE_LIFE.getInUnit(Duration.Unit.min) / 1e9, 0.005);
    }

    private static double watts(Power power) {
        return power.getInUnit(Power.Unit.W);
    }

    @Test
    public void testExtraChallengeSugar() {
        double[] grams = {1.9, 1.5, 7.8, 41, 458, 1699, 12_941};
        double[] percent = {23, 8.3, 3.8, 1.9, 0.65, 0.49, 0.35};
        for (int i = 0; i < grams.length; i++) {
            Animal animal = ANIMALS.get(i);
            Assertions.assertEquals(grams[i], sugar(animal).getInUnit(Mass.Unit.g), 0.01 * grams[i] + 0.05, animal.name());
            Assertions.assertEquals(percent[i], sugarPercent(animal), 0.02 * percent[i], animal.name());
        }
    }

    @Test
    public void testExtraChallengeGiantMouse() {
        Assertions.assertEquals(11.5, skin(ELEPHANT.mass()).getInUnit(Area.Unit.m2), 0.05);
        double giant = perSquareMeter(scaleUp(MOUSE, ELEPHANT.mass(), 1), ELEPHANT.mass());
        double elephant = perSquareMeter(ELEPHANT.atRest(), ELEPHANT.mass());
        Assertions.assertEquals(4800, giant, 50);
        Assertions.assertEquals(203, elephant, 1);
        Assertions.assertEquals(82, perSquareMeter(MOUSE.atRest(), MOUSE.mass()), 0.5);
        Assertions.assertEquals(24, giant / elephant, 0.5);
    }

    @Test
    public void testExtraChallengeLeaveOneOut() {
        for (Animal left : List.of(MOUSE, RAT, RABBIT, HUMAN, COW)) {
            double slope = fit(without(left), animal -> watts(animal.atRest())).slope();
            Assertions.assertTrue(slope > 0.685 && slope < 0.705, left.name() + ": " + slope);
        }
    }
}
