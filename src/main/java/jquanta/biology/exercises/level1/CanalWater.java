package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

/**
 * Exercise: how many bacteria live in one drop of water from a canal in Delft?
 *
 * The assignment is in docs/a_drop_of_canal_water. Every method below that says TODO is yours to finish.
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

    static final double MICROSCOPE = 250;
    /** The smallest thing that you can see without a microscope. */
    static final Length SMALLEST_YOU_SEE = new Length(0.07, Length.Unit.mm);

    public static void main(String[] args) {
        // Step 1
        double bacteria = numberIn(BACTERIA_IN_WATER, DROP);
        System.out.println("Bacteria in a drop: " + bacteria);

        // Your next lines start here
    }

    /**
     * Step 1: calculates how many there are in this much water.
     */
    public static double numberIn(VolumetricObjectDensity density, Volume water) {
        return 0; // TODO
    }

    /**
     * Step 2: calculates the volume of a box around a cell. The box is as high as it is wide.
     */
    public static Volume boxAround(Length length, Length width) {
        return null; // TODO
    }

    /**
     * Step 2: calculates how many of these boxes fit in this volume.
     */
    public static double howManyFit(Volume box, Volume whole) {
        return 0; // TODO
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
        return null; // TODO
    }

    /**
     * Step 4: calculates how many small balls are as big as one ball that is this many times as wide.
     */
    public static double fitInside(double timesAsWide) {
        return 0; // TODO
    }
}
