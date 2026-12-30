package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

import java.util.Random;

/**
 * Solution of the exercise in docs/why_do_you_have_a_heart.
 */
public class WhyDoYouHaveAHeart {

    // Oxygen in water, as a game of heads or tails
    static final Length STEP = new Length(1, Length.Unit.mum);
    static final Duration STEP_TIME = new Duration(0.2, Duration.Unit.ms);

    static final Volume PER_BEAT = new Volume(0.07, Volume.Unit.L);
    static final Volume BLOOD = new Volume(5, Volume.Unit.L);

    public static void main(String[] args) {
        // Step 1
        Random random = new Random();
        for (int steps : new int[] {100, 400, 1600}) {
            System.out.println(steps + " steps: " + averageDistance(steps, random).format(Length.Unit.mum));
        }

        // Step 2 and 4
        for (Length distance : new Length[] {micrometers(10), micrometers(50), micrometers(100), micrometers(250),
                micrometers(500), millimeters(1), millimeters(10), millimeters(50), millimeters(1000)}) {
            System.out.println(distance + ": " + wanderingTime(distance) + " = "
                    + wanderingTime(distance).format(Duration.Unit.min) + " = "
                    + wanderingTime(distance).format(Duration.Unit.h) + " = "
                    + wanderingTime(distance).getInUnit(Duration.Unit.day) / 365 + " years");
        }

        // Step 3
        FlowVolume flow = pumped(new Duration(26, Duration.Unit.s), 30);
        System.out.println("Your heart pumps " + flow.format(FlowVolume.Unit.L_min) + ", so one round takes "
                + BLOOD.divide(flow).format(Duration.Unit.s));
        Volume inADay = flow.multiply(new Duration(1, Duration.Unit.day));
        System.out.println("In a day: " + inADay.format(Volume.Unit.L) + ", so " + inADay.divide(BLOOD).si() + " rounds");

        // Extra challenge: the heartbeats of a whole life
        System.out.printf("Elephant: %,.0f, mouse: %,.0f, you: %,.0f%n", beatsInALife(30, 65), beatsInALife(600, 2.5),
                beatsInALife(70, 80));

        // Extra challenge: three directions
        for (int steps : new int[] {100, 400}) {
            System.out.println(steps + " steps in space: " + averageDistanceInSpace(steps, random).format(Length.Unit.mum));
        }

        // Extra challenge: a race against the blood
        System.out.println("Equally fast at " + equallyFast(new Speed(0.0003, Speed.Unit.m_s)).format(Length.Unit.mum));
    }

    static double beatsInALife(double perMinute, double years) {
        return perMinute * 60 * 24 * 365 * years;
    }

    /** How far a molecule is from its start, on average, if every step goes in one of six directions. */
    static Length averageDistanceInSpace(int steps, Random random) {
        int molecules = 10_000;
        double total = 0;
        for (int i = 0; i < molecules; i++) {
            int[] place = new int[3];
            for (int step = 0; step < steps; step++) {
                place[random.nextInt(3)] += random.nextBoolean() ? 1 : -1;
            }
            total += Math.sqrt(place[0] * place[0] + place[1] * place[1] + place[2] * place[2]);
        }
        return STEP.scaleBy(total / molecules);
    }

    /** The distance where wandering takes just as long as going with the blood. The program tries it in small steps. */
    static Length equallyFast(Speed blood) {
        Length distance = micrometers(0.1);
        while (wanderingTime(distance).lt(distance.divide(blood))) {
            distance = distance.add(micrometers(0.1));
        }
        return distance;
    }

    /** How far a molecule is from its start, on average. */
    static Length averageDistance(int steps, Random random) {
        int molecules = 10_000;
        Length total = Length.ZERO;
        for (int i = 0; i < molecules; i++) {
            Length place = Length.ZERO;
            for (int step = 0; step < steps; step++) {
                place = random.nextBoolean() ? place.add(STEP) : place.subtract(STEP);
            }
            total = total.add(place.abs());
        }
        return total.scaleBy(1.0 / molecules);
    }

    /** 100 steps bring you 8 micrometers away. Twice as far takes four times as long. */
    static Duration wanderingTime(Length distance) {
        double timesAsFar = distance.divide(micrometers(8)).si();
        return STEP_TIME.scaleBy(100 * timesAsFar * timesAsFar);
    }

    static FlowVolume pumped(Duration measured, int beats) {
        return PER_BEAT.divide(measured.scaleBy(1.0 / beats));
    }

    static Length micrometers(double value) {
        return new Length(value, Length.Unit.mum);
    }

    static Length millimeters(double value) {
        return new Length(value, Length.Unit.mm);
    }
}
