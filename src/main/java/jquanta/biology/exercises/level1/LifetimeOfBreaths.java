package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

/**
 * Exercise: how much air do you breathe in a lifetime, and how many trees do you need for it?
 *
 * The assignment is in docs/a_lifetime_of_breaths. Every method below that says TODO is yours to finish.
 */
public class LifetimeOfBreaths {

    static final Duration ONE_MINUTE = new Duration(1, Duration.Unit.min);
    static final Duration ONE_DAY = new Duration(1, Duration.Unit.day);
    static final Duration ONE_YEAR = new Duration(365, Duration.Unit.day);
    static final Duration LIFETIME = ONE_YEAR.scaleBy(80);

    // One breath, when you sit still and when you run as hard as you can
    static final Volume QUIET_BREATH = new Volume(0.5, Volume.Unit.L);
    static final int QUIET_BREATHS_PER_MINUTE = 14;
    static final Volume DEEP_BREATH = new Volume(1.7, Volume.Unit.L);
    static final int FAST_BREATHS_PER_MINUTE = 50;

    // How much of the air is oxygen, when it goes in and when it comes out
    static final double OXYGEN_IN = 0.21;
    static final double OXYGEN_OUT = 0.16;
    static final Density OXYGEN = new Density(1.33, Density.Unit.kg_m3);

    // The oxygen that a tree in a city makes in one year
    static final Mass THIN_TREE = new Mass(2.9, Mass.Unit.kg);
    static final Mass MEDIUM_TREE = new Mass(22.6, Mass.Unit.kg);
    static final Mass THICK_TREE = new Mass(110.3, Mass.Unit.kg);

    static final Volume SWIMMING_POOL = new Volume(2500, Volume.Unit.m3);

    public static void main(String[] args) {
        // Step 1
        FlowVolume quiet = airFlow(QUIET_BREATH, QUIET_BREATHS_PER_MINUTE);
        System.out.println("Air when you sit still: " + quiet);

        // Your next lines start here
    }

    /**
     * Step 1: calculates how much air flows in, if every breath is this big.
     */
    public static FlowVolume airFlow(Volume oneBreath, int breathsPerMinute) {
        return null; // TODO
    }

    /**
     * Step 2: calculates how much air you breathe in this time.
     */
    public static Volume airIn(FlowVolume flow, Duration time) {
        return null; // TODO
    }

    /**
     * Step 3: calculates how much oxygen your body takes out of this much air.
     */
    public static Mass oxygenFrom(Volume air) {
        return null; // TODO
    }

    /**
     * Step 5: calculates how many trees make this much oxygen in a year.
     */
    public static double treesFor(Mass oxygenPerYear, Mass perTree) {
        return 0; // TODO
    }
}
