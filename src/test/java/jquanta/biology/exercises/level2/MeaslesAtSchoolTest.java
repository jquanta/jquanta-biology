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

    /** The answers of step 4 and 5. */
    @Test
    void everyVirusHasItsOwnLimit() {
        assertEquals(0.933, limit(CONTACTS), 0.0005);
        assertEquals(0.667, limit(3), 0.0005);
        assertEquals(0.22, limit(Virus.FLU_IN_WINTER.infects), 0.005);
        assertEquals(0.44, limit(Virus.FLU_OF_1918.infects), 0.005);
        assertEquals(0.58, limit(Virus.COVID_19_IN_2020.infects), 0.005);
    }

    @Test
    void measlesNeedsTwoDoses() {
        assertEquals(0.945, mustBeVaccinated(12, TWO_DOSES), 0.0005);
        assertEquals(0.962, mustBeVaccinated(15, TWO_DOSES), 0.0005);
        assertEquals(0.974, mustBeVaccinated(18, TWO_DOSES), 0.0005);
        assertTrue(mustBeVaccinated(15, ONE_DOSE) > 1);
    }

    /** In 2025, 84% of all children had one dose, and 77% had two. */
    @Test
    void inTheWorldOneSickChildInfectsAlmostThreeOthers() {
        double immune = 0.77 * TWO_DOSES + 0.07 * ONE_DOSE;
        assertEquals(0.81, immune, 0.005);
        assertEquals(2.8, CONTACTS * (1 - immune), 0.05);
    }
}
