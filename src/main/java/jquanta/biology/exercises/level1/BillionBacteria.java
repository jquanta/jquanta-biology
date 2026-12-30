package jquanta.biology.exercises.level1;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/a_billion_bacteria.
 */
public class BillionBacteria {

    static final Duration DOUBLING = new Duration(20, Duration.Unit.min);
    static final Mass ONE_BACTERIUM = new Mass(1e-12, Mass.Unit.g);

    /** A tube with 10 mL of food. It is full with a billion bacteria per mL. */
    static final Mass FULL_TUBE = ONE_BACTERIUM.scaleBy(10e9);

    public static void main(String[] args) {
        // Step 1
        System.out.println("A billion after " + timeToReach(1e9).format(Duration.Unit.h));

        // Step 2
        Mass billion = ONE_BACTERIUM.scaleBy(1e9);
        System.out.println("A billion bacteria weigh " + billion.format(Mass.Unit.mg));
        System.out.println("As heavy as you after " + timeToReach(new Mass(50, Mass.Unit.kg)).format(Duration.Unit.h));
        System.out.println("As heavy as the Earth after " + timeToReach(new Mass(5.97e24, Mass.Unit.kg)).format(Duration.Unit.h));

        // Step 3
        SimpleChart chart = new SimpleChart("Bacteria in a tube");
        chart.setXAxis("Time", Duration.Unit.h);
        chart.setYAxis("Mass", Mass.Unit.mg);
        Mass mass = ONE_BACTERIUM;
        for (Duration time = Duration.ZERO; time.lt(new Duration(16, Duration.Unit.h)); time = time.add(DOUBLING)) {
            chart.addPoint("With a tube of food", time, mass);
            System.out.println(time.format(Duration.Unit.h) + ": " + mass.format(Mass.Unit.mg));
            mass = afterOneDoubling(mass);
        }
        chart.show();

        // Step 4
        Duration fourHours = new Duration(4, Duration.Unit.h);
        System.out.println("On the table: " + bacteriaAfter(1000, fourHours, DOUBLING));
        System.out.println("In the fridge: " + bacteriaAfter(1000, fourHours, new Duration(10, Duration.Unit.h)));

        // Extra challenge: an antibiotic kills 999 of every 1000
        System.out.println("Back again after " + timeToReach(1000).format(Duration.Unit.min));

        // Extra challenge: twice as much food
        System.out.println("Half full, with 10 mL of food: " + timeUntilHalfFull(FULL_TUBE).format(Duration.Unit.h));
        System.out.println("Half full, with 20 mL of food: " + timeUntilHalfFull(FULL_TUBE.scaleBy(2)).format(Duration.Unit.h));

        // Extra challenge: a pond that is full on day 30
        System.out.println("The pond was half full on day " + dayWhenHalfFull(30));
    }

    static Duration timeToReach(double bacteria) {
        return timeToReach(ONE_BACTERIUM.scaleBy(bacteria));
    }

    static Duration timeToReach(Mass goal) {
        Mass mass = ONE_BACTERIUM;
        Duration time = Duration.ZERO;
        while (mass.lt(goal)) {
            mass = mass.scaleBy(2);
            time = time.add(DOUBLING);
        }
        return time;
    }

    /** With enough food, all bacteria divide. In a full tube, none of them do. */
    static Mass afterOneDoubling(Mass mass) {
        return afterOneDoubling(mass, FULL_TUBE);
    }

    static Mass afterOneDoubling(Mass mass, Mass fullTube) {
        double foodLeft = 1 - mass.divide(fullTube).si;
        return mass.add(mass.scaleBy(foodLeft));
    }

    /** Extra: how long it takes until one bacterium has filled half of this tube. */
    static Duration timeUntilHalfFull(Mass fullTube) {
        Mass mass = ONE_BACTERIUM;
        Duration time = Duration.ZERO;
        while (mass.lt(fullTube.scaleBy(0.5))) {
            mass = afterOneDoubling(mass, fullTube);
            time = time.add(DOUBLING);
        }
        return time;
    }

    /** Extra: go back in time, one day for every halving, until half of the pond is left. */
    static int dayWhenHalfFull(int dayWhenFull) {
        double part = 1;
        int day = dayWhenFull;
        while (part > 0.5) {
            part = part / 2;
            day--;
        }
        return day;
    }

    static double bacteriaAfter(double start, Duration time, Duration doubling) {
        return start * Math.pow(2, time.divide(doubling).si);
    }
}
