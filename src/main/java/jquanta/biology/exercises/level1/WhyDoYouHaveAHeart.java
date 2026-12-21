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
        System.out.println("In a day: " + flow.multiply(new Duration(1, Duration.Unit.day)).format(Volume.Unit.L));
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
