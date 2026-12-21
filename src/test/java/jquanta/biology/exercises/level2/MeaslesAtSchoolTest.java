package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.MeaslesAtSchool.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level2.MeaslesAtSchool.State;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MeaslesAtSchoolTest {

    private final Random random = new Random(1);

    @Test
    void whoWasSickIsImmuneAndWhoIsImmuneStaysImmune() {
        State[] next = nextRound(new State[] {State.SICK, State.IMMUNE, State.IMMUNE}, random);
        assertArrayEquals(new State[] {State.IMMUNE, State.IMMUNE, State.IMMUNE}, next);
    }

    @Test
    void nobodyGetsSickWithoutASickStudent() {
        State[] school = {State.NOT_IMMUNE, State.NOT_IMMUNE, State.IMMUNE};
        assertArrayEquals(school, nextRound(school, random));
    }

    @Test
    void onlyTheFirstOneIsSickIfAllOthersAreImmune() {
        assertEquals(List.of(1), outbreak(STUDENTS - 1, random));
    }

    @Test
    void almostEverybodyGetsSickWithoutVaccinations() {
        assertTrue(total(outbreak(0, random)) > 0.99 * STUDENTS);
    }

    /** One of 15 contacts must be able to get sick, so the limit is at 1 - 1/15 = 93% immune. */
    @Test
    void outbreaksStaySmallAboveTheLimit() {
        assertTrue(averageShare(STUDENTS * 80 / 100, 300, random) > 0.8);
        assertTrue(averageShare(STUDENTS * 98 / 100, 300, random) < 0.1);
    }

    /** In 2003, 8 students of a school with 663 got measles. 629 of them had been vaccinated twice. */
    @Test
    void theRealOutbreakIsPossibleInTheProgram() {
        int asLarge = 0;
        for (int i = 0; i < 2000; i++) {
            asLarge += total(outbreak(629, random)) >= 8 ? 1 : 0;
        }
        assertEquals(0.09, asLarge / 2000.0, 0.04);
    }
}
