package jquanta.biology.exercises.level1;

import static jquanta.biology.exercises.level1.StubbedToe.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level1.StubbedToe.Nerve;
import org.junit.jupiter.api.Test;

class StubbedToeTest {

    @Test
    void travelTimeIsDistanceDividedBySpeed() {
        assertEquals(2, travelTime(meters(100), Nerve.TOUCH).si, 1e-9);
        assertEquals(0, travelTime(meters(0), Nerve.DULL_PAIN).si, 1e-9);
    }

    @Test
    void youFeelTheTouchFirstAndTheDullPainLast() {
        assertTrue(travelTime(TOE_TO_BRAIN, Nerve.TOUCH).lt(travelTime(TOE_TO_BRAIN, Nerve.SHARP_PAIN)));
        assertTrue(travelTime(TOE_TO_BRAIN, Nerve.SHARP_PAIN).lt(travelTime(TOE_TO_BRAIN, Nerve.DULL_PAIN)));
    }

    @Test
    void theAnswersOnThePage() {
        double[][] times = {
                {1.5, 0.03, 0.1, 1.5},
                {0.1, 0.002, 0.007, 0.1},
                {5, 0.1, 0.33, 5},
                {30, 0.6, 2, 30}};
        for (double[] row : times) {
            for (Nerve nerve : Nerve.values()) {
                double expected = row[1 + nerve.ordinal()];
                assertEquals(expected, travelTime(meters(row[0]), nerve).si, 0.05 * expected);
            }
        }
    }

    @Test
    void theCircle() {
        double perPerson = 5.0 / 20;
        assertEquals(0.032, travelTime(meters(1.6), Nerve.TOUCH).si, 1e-9);
        assertEquals(13, 100 * travelTime(meters(1.6), Nerve.TOUCH).si / perPerson, 0.5);
    }

    @Test
    void theExtraChallenges() {
        assertEquals(0.065, reflex().si, 0.0005);
        assertEquals(8, ballFlies(meters(0.8), Nerve.DULL_PAIN).si, 1e-9);
        assertEquals(0.16, ballFlies(meters(0.8), Nerve.TOUCH).si, 1e-9);
    }
}
