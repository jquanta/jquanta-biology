package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/a_lifetime_of_breaths.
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
        System.out.println("Air in one minute: " + airIn(quiet, ONE_MINUTE).format(Volume.Unit.L));

        // Step 2
        Volume day = airIn(quiet, ONE_DAY);
        Volume life = airIn(quiet, LIFETIME);
        System.out.println("Air in a day: " + day.format(Volume.Unit.L));
        System.out.println("Air in a lifetime: " + life.format(Volume.Unit.m3));
        System.out.printf("That is %.0f swimming pools%n", life.divide(SWIMMING_POOL).si);
        System.out.printf("Breaths in a lifetime: %,.0f%n", life.divide(QUIET_BREATH).si);

        // Step 3
        System.out.println("Oxygen in a day: " + oxygenFrom(day).format(Mass.Unit.kg));
        System.out.println("Oxygen in a lifetime: " + oxygenFrom(life).format(Mass.Unit.t));

        // Step 4
        FlowVolume running = airFlow(DEEP_BREATH, FAST_BREATHS_PER_MINUTE);
        System.out.println("Running, in one minute: " + airIn(running, ONE_MINUTE).format(Volume.Unit.L));
        System.out.printf("That is %.0f times as much%n", running.divide(quiet).si);

        // Step 5
        Mass year = oxygenFrom(airIn(quiet, ONE_YEAR));
        System.out.println("Oxygen in a year: " + year.format(Mass.Unit.kg));
        System.out.printf("Thin trees: %.0f, medium trees: %.0f, thick trees: %.1f%n",
                treesFor(year, THIN_TREE), treesFor(year, MEDIUM_TREE), treesFor(year, THICK_TREE));

        // Extra challenge: 30 students in a closed classroom, for one hour
        Volume used = oxygenUsed(quiet, 30, new Duration(1, Duration.Unit.h));
        System.out.printf("A closed classroom: %s of oxygen, %.2f%% of the air%n", used.format(Volume.Unit.L),
                100 * used.divide(new Volume(150, Volume.Unit.m3)).si);

        // Extra challenge: 2 hours of sport every week
        System.out.printf("Extra swimming pools: %.1f%n", extraPools(new FlowVolume(40, FlowVolume.Unit.L_min), quiet));
    }

    /**
     * Step 1: calculates how much air flows in, if every breath is this big.
     */
    public static FlowVolume airFlow(Volume oneBreath, int breathsPerMinute) {
        return oneBreath.scaleBy(breathsPerMinute).divide(ONE_MINUTE);
    }

    /**
     * Step 2: calculates how much air you breathe in this time.
     */
    public static Volume airIn(FlowVolume flow, Duration time) {
        return flow.multiply(time);
    }

    /**
     * Step 3: calculates how much oxygen your body takes out of this much air.
     */
    public static Mass oxygenFrom(Volume air) {
        return air.scaleBy(OXYGEN_IN - OXYGEN_OUT).multiply(OXYGEN);
    }

    /**
     * Step 5: calculates how many trees make this much oxygen in a year.
     */
    public static double treesFor(Mass oxygenPerYear, Mass perTree) {
        return oxygenPerYear.divide(perTree).si;
    }

    /** Extra: how many liters of oxygen this many people take out of the air. */
    static Volume oxygenUsed(FlowVolume flow, int people, Duration time) {
        return airIn(flow, time).scaleBy(people * (OXYGEN_IN - OXYGEN_OUT));
    }

    /** Extra: how many more swimming pools you breathe in a lifetime, with 2 hours of sport every week. */
    static double extraPools(FlowVolume sport, FlowVolume quiet) {
        double weeks = LIFETIME.divide(new Duration(7, Duration.Unit.day)).si;
        Duration sportTime = new Duration(2, Duration.Unit.h).scaleBy(weeks);
        return airIn(sport, sportTime).subtract(airIn(quiet, sportTime)).divide(SWIMMING_POOL).si;
    }
}
