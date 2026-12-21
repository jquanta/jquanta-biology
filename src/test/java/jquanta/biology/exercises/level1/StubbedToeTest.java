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
}
