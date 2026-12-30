package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/a_drop_of_canal_water.
 */
public class CanalWater {

    static final Volume DROP = new Volume(50, Volume.Unit.mm3);

    /** A million bacteria in every milliliter, and one milliliter is a millionth of a cubic meter. */
    static final VolumetricObjectDensity BACTERIA_IN_WATER =
            new VolumetricObjectDensity(1e12, VolumetricObjectDensity.Unit.per_m3);

    static final Length BACTERIUM_LONG = new Length(2, Length.Unit.mum);
    static final Length BACTERIUM_WIDE = new Length(1, Length.Unit.mum);
    static final Length SLIPPER_LONG = new Length(0.2, Length.Unit.mm);
    static final Length SLIPPER_WIDE = new Length(0.05, Length.Unit.mm);

    /** Extra: 100 meters of a canal, 10 meters wide and 1.5 meters deep. */
    static final Volume CANAL = new Volume(100 * 10 * 1.5, Volume.Unit.m3);

    static final double MICROSCOPE = 250;
    /** The smallest thing that you can see without a microscope. */
    static final Length SMALLEST_YOU_SEE = new Length(0.07, Length.Unit.mm);

    public static void main(String[] args) {
        // Step 1
        double bacteria = numberIn(BACTERIA_IN_WATER, DROP);
        System.out.printf("Bacteria in a drop: %,.0f%n", bacteria);

        // Step 2
        Volume bacterium = boxAround(BACTERIUM_LONG, BACTERIUM_WIDE);
        Volume slipper = boxAround(SLIPPER_LONG, SLIPPER_WIDE);
        double fit = howManyFit(bacterium, DROP);
        System.out.printf("Bacteria that fit: %,.0f%n", fit);
        System.out.printf("Slipper animals that fit: %,.0f%n", howManyFit(slipper, DROP));
        System.out.printf("One place in %,.0f is taken%n", fit / bacteria);
        System.out.printf("Bacteria in one slipper animal: %,.0f%n", howManyFit(bacterium, slipper));

        // Step 3
        System.out.println("The drop is wide: " + widthOfDrop(DROP).format(Length.Unit.mm));
        System.out.println("Under the microscope: " + magnified(widthOfDrop(DROP), MICROSCOPE).format(Length.Unit.m));
        System.out.println("A bacterium: " + magnified(BACTERIUM_LONG, MICROSCOPE).format(Length.Unit.mm));
        System.out.println("A slipper animal: " + magnified(SLIPPER_LONG, MICROSCOPE).format(Length.Unit.cm));
        System.out.println("The smallest that you can see: " + SMALLEST_YOU_SEE.scaleBy(1 / MICROSCOPE).format(Length.Unit.mum));

        // Step 4
        double large = fitInside(12);
        double middle = large * fitInside(4);
        double small = middle * fitInside(10);
        System.out.printf("In a grain of sand: %,.0f, %,.0f and %,.0f%n", large, middle, small);

        // Step 5
        System.out.printf("His drop has %.0f times as many as yours%n", 1e6 / bacteria);

        // Extra challenges
        System.out.println("The drop is full after " + timeUntilFull(bacteria, fit).format(Duration.Unit.min));
        double inTheCanal = numberIn(BACTERIA_IN_WATER, CANAL);
        System.out.printf("In 100 meters of canal: %,.0f, or %,.0f for every person on Earth%n", inTheCanal, inTheCanal / 8e9);
        System.out.println("His smallest animal: " + smallestAnimal(new Length(0.5, Length.Unit.mm)).format(Length.Unit.mum));
    }

    /**
     * Step 1: calculates how many there are in this much water.
     */
    public static double numberIn(VolumetricObjectDensity density, Volume water) {
        return density.multiply(water).si;
    }

    /**
     * Step 2: calculates the volume of a box around a cell. The box is as high as it is wide.
     */
    public static Volume boxAround(Length length, Length width) {
        return length.multiply(width.multiply(width));
    }

    /**
     * Step 2: calculates how many of these boxes fit in this volume.
     */
    public static double howManyFit(Volume box, Volume whole) {
        return whole.divide(box).si;
    }

    /**
     * Calculates how wide a round drop is. This method is already finished.
     */
    public static Length widthOfDrop(Volume drop) {
        // The volume of a ball is pi / 6 times its width to the power 3
        return new Length(Math.cbrt(6 * drop.si / Math.PI), Length.Unit.m);
    }

    /**
     * Step 3: calculates how long something looks under a microscope.
     */
    public static Length magnified(Length real, double times) {
        return real.scaleBy(times);
    }

    /**
     * Step 4: calculates how many small balls are as big as one ball that is this many times as wide.
     */
    public static double fitInside(double timesAsWide) {
        return timesAsWide * timesAsWide * timesAsWide;
    }

    /** Extra: how long it takes until the drop is full, if the bacteria double every 20 minutes. */
    static Duration timeUntilFull(double bacteria, double places) {
        Duration time = Duration.ZERO;
        while (bacteria < places) {
            bacteria = bacteria * 2;
            time = time.add(new Duration(20, Duration.Unit.min));
        }
        return time;
    }

    /** Extra: a grain of sand is 12 x 4 x 10 times as wide as the smallest animal. */
    static Length smallestAnimal(Length grainOfSand) {
        return grainOfSand.scaleBy(1.0 / (12 * 4 * 10));
    }
}
