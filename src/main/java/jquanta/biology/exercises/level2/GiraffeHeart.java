package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/the_giraffe.
 */
public class GiraffeHeart {

    static final Density BLOOD = new Density(1060, Density.Unit.kg_m3);
    static final Acceleration GRAVITY = new Acceleration(9.81, Acceleration.Unit.m_s2);
    static final Acceleration MOON = new Acceleration(1.62, Acceleration.Unit.m_s2);

    private static final Pressure YOUR_HEART = mmHg(93);
    private static final Pressure GIRAFFE_BRAIN = mmHg(100);

    public static void main(String[] args) {
        // Step 1
        System.out.println("At your brain: " + show(YOUR_HEART.subtract(pressureOfBlood(meters(0.3)))));

        // Step 2
        System.out.println("1.5 m of blood: " + show(pressureOfBlood(meters(1.5))));
        System.out.println("Heart of a giraffe: " + show(atHeart(meters(1.5))) + ", and of a very tall one: " + show(atHeart(meters(3))));

        // Step 3
        System.out.println("Your heart can lift blood " + highest(YOUR_HEART).format(Length.Unit.m));

        // Step 4
        System.out.println("Drinking: " + show(atHeart(meters(1.5)).add(pressureOfBlood(meters(1.5)))));

        // Step 5
        SimpleChart chart = new SimpleChart("How hard must a heart pump?");
        chart.setXAxis("Brain above the heart", Length.Unit.m);
        chart.setYAxis("Pressure at the heart", Pressure.Unit.mmHg);
        for (int i = 0; i <= 10; i++) {
            chart.addPoint("Needed", meters(i), atHeart(meters(i)));
        }
        chart.show();
        System.out.println("A dinosaur with 700 mmHg: " + highest(mmHg(700).subtract(GIRAFFE_BRAIN)).format(Length.Unit.m));

        // Extra challenge: your feet
        System.out.println("In your feet when you stand: " + show(YOUR_HEART.add(pressureOfBlood(meters(1.2)))));

        // Extra challenge: on the Moon
        System.out.println("On the Moon, your heart can lift blood " + highest(YOUR_HEART, MOON).format(Length.Unit.m));
        for (double height : new double[] {1.5, 3}) {
            Pressure left = YOUR_HEART.subtract(pressureOfBlood(meters(height), MOON));
            System.out.println("A giraffe of " + height + " m there, with your heart: " + show(left) + " in its brain");
        }

        // Extra challenge: how tall can an animal be?
        System.out.println("With 400 mmHg: " + highest(mmHg(400).subtract(GIRAFFE_BRAIN)).format(Length.Unit.m));
    }

    /** The pressure at the bottom of a column of blood this high. */
    static Pressure pressureOfBlood(Length height) {
        return pressureOfBlood(height, GRAVITY);
    }

    static Pressure pressureOfBlood(Length height, Acceleration gravity) {
        // DJUnits does not know the steps in between, so as(..) checks the unit when the program runs
        return BLOOD.multiply(gravity).multiply(height).as(Pressure.Unit.Pa);
    }

    /** What the heart must give, so that 100 mmHg is left at the brain. */
    static Pressure atHeart(Length brainAboveHeart) {
        return GIRAFFE_BRAIN.add(pressureOfBlood(brainAboveHeart));
    }

    /** How high this pressure can lift blood, until nothing is left. */
    static Length highest(Pressure pressure) {
        return highest(pressure, GRAVITY);
    }

    static Length highest(Pressure pressure, Acceleration gravity) {
        return meters(1).scaleBy(pressure.divide(pressureOfBlood(meters(1), gravity)).si);
    }

    static Length meters(double value) {
        return new Length(value, Length.Unit.m);
    }

    static Pressure mmHg(double value) {
        return new Pressure(value, Pressure.Unit.mmHg);
    }

    private static String show(Pressure pressure) {
        return pressure.format(Pressure.Unit.mmHg);
    }
}
