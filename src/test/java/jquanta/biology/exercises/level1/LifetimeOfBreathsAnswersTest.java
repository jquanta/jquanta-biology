package jquanta.biology.exercises.level1;

import static jquanta.biology.exercises.level1.LifetimeOfBreaths.*;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Checks the answers on the page of LifetimeOfBreaths.
 */
public class LifetimeOfBreathsAnswersTest {

    private static final FlowVolume QUIET = airFlow(QUIET_BREATH, QUIET_BREATHS_PER_MINUTE);

    @Test
    public void testStep1And2Air() {
        Assertions.assertEquals(7, airIn(QUIET, ONE_MINUTE).getInUnit(Volume.Unit.L), 1e-9);
        Assertions.assertEquals(10_080, airIn(QUIET, ONE_DAY).getInUnit(Volume.Unit.L), 1e-6);
        Volume life = airIn(QUIET, LIFETIME);
        Assertions.assertEquals(294_000, life.getInUnit(Volume.Unit.m3), 500);
        Assertions.assertEquals(118, life.divide(SWIMMING_POOL).si, 0.5);
        Assertions.assertEquals(589e6, life.divide(QUIET_BREATH).si, 0.5e6);
    }

    @Test
    public void testStep3Oxygen() {
        Assertions.assertEquals(0.67, oxygenFrom(airIn(QUIET, ONE_DAY)).getInUnit(Mass.Unit.kg), 0.005);
        Assertions.assertEquals(19.6, oxygenFrom(airIn(QUIET, LIFETIME)).getInUnit(Mass.Unit.t), 0.05);
    }

    @Test
    public void testStep4Running() {
        FlowVolume running = airFlow(DEEP_BREATH, FAST_BREATHS_PER_MINUTE);
        Assertions.assertEquals(85, airIn(running, ONE_MINUTE).getInUnit(Volume.Unit.L), 1e-9);
        Assertions.assertEquals(12, running.divide(QUIET).si, 0.5);
    }

    @Test
    public void testStep5Trees() {
        Mass year = oxygenFrom(airIn(QUIET, ONE_YEAR));
        Assertions.assertEquals(245, year.getInUnit(Mass.Unit.kg), 0.5);
        Assertions.assertEquals(84, treesFor(year, THIN_TREE), 0.5);
        Assertions.assertEquals(11, treesFor(year, MEDIUM_TREE), 0.5);
        Assertions.assertEquals(2.2, treesFor(year, THICK_TREE), 0.05);
    }

    /** The extra challenge: a closed classroom of 150 cubic meters with 30 students, for one hour. */
    @Test
    public void testExtraChallengeClassroom() {
        Volume used = oxygenUsed(QUIET, 30, new Duration(1, Duration.Unit.h));
        Assertions.assertEquals(630, used.getInUnit(Volume.Unit.L), 0.5);
        Assertions.assertEquals(0.42, 100 * used.divide(new Volume(150, Volume.Unit.m3)).si, 0.005);
    }

    /** The extra challenge: 2 hours of sport every week, for 80 years. */
    @Test
    public void testExtraChallengeSport() {
        Assertions.assertEquals(6.6, extraPools(new FlowVolume(40, FlowVolume.Unit.L_min), QUIET), 0.05);
    }
}
