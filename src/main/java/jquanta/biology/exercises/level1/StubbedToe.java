package jquanta.biology.exercises.level1;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/the_stubbed_toe.
 */
public class StubbedToe {

    /** The nerves in your skin, and how fast a message travels through them. */
    enum Nerve {
        TOUCH(50), SHARP_PAIN(15), DULL_PAIN(1);

        final Speed speed;

        Nerve(double metersPerSecond) {
            speed = new Speed(metersPerSecond, Speed.Unit.m_s);
        }
    }

    static final Length TOE_TO_BRAIN = meters(1.5);

    public static void main(String[] args) {
        // Step 1 and 2
        printTimes("You", TOE_TO_BRAIN);

        // Step 3
        printTimes("Mouse", meters(0.1));
        printTimes("Giraffe", meters(5));
        printTimes("Blue whale", meters(30));

        SimpleChart chart = new SimpleChart("How long is a message on its way?");
        chart.setXAxis("Distance to the brain", Length.Unit.m);
        chart.setYAxis("Time", Duration.Unit.s);
        for (int i = 0; i <= 30; i++) {
            chart.addPoint("Touch", meters(i), travelTime(meters(i), Nerve.TOUCH));
            chart.addPoint("Sharp pain", meters(i), travelTime(meters(i), Nerve.SHARP_PAIN));
        }
        chart.show();

        // Step 4
        Duration perPerson = seconds(5).scaleBy(1.0 / 20);
        Duration inNerves = travelTime(meters(1.6), Nerve.TOUCH);
        System.out.println("One person in the chain: " + perPerson.format(Duration.Unit.ms)
                + ", of which in nerves: " + inNerves.format(Duration.Unit.ms));
        System.out.printf("That is %.0f%%%n", 100 * inNerves.divide(perPerson).si);

        // Extra challenge: a hot pan
        Duration toSpine = travelTime(meters(0.8), Nerve.SHARP_PAIN);
        Duration toMuscle = travelTime(meters(0.6), Nerve.TOUCH);
        System.out.println("Reflex: " + toSpine.add(toMuscle).format(Duration.Unit.ms));
    }

    static Duration travelTime(Length distance, Nerve nerve) {
        return distance.divide(nerve.speed);
    }

    private static void printTimes(String who, Length distance) {
        System.out.println(who + ", " + distance.format(Length.Unit.m));
        for (Nerve nerve : Nerve.values()) {
            System.out.println("  " + nerve + ": " + travelTime(distance, nerve).format(Duration.Unit.s));
        }
    }

    static Length meters(double value) {
        return new Length(value, Length.Unit.m);
    }

    static Duration seconds(double value) {
        return new Duration(value, Duration.Unit.s);
    }
}
