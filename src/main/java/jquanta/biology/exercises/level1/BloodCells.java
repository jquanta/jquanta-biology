package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

/**
 * Exercise: how many red blood cells does your body make every second?
 *
 * The assignment is in docs/blood_cells. Every method below that says TODO is yours to finish.
 */
public class BloodCells {

    public static void main(String[] args) {
        // 5 million cells in every cubic millimeter of blood
        VolumetricObjectDensity cellsInBlood = new VolumetricObjectDensity(5e15, VolumetricObjectDensity.Unit.per_m3);
        Volume blood = new Volume(5, Volume.Unit.L);
        Duration lifeOfACell = new Duration(120, Duration.Unit.day);

        // Step 1
        Dimensionless cells = numberOfCells(cellsInBlood, blood);
        System.out.println("Red blood cells in an adult: " + cells);

        // Step 2
        Frequency speed = newCells(cells, lifeOfACell);
        System.out.println("New cells per second: " + speed);

        // Step 3
        Length widthOfACell = new Length(7, Length.Unit.mum);
        System.out.println("All cells next to each other: " + lengthOfTheLine(cells, widthOfACell));

        // Step 4
        Dimensionless donated = numberOfCells(cellsInBlood, new Volume(0.5, Volume.Unit.L));
        System.out.println("Time to make the cells in half a liter: " + timeToMake(donated, speed));

        // Step 5: change this to your own mass!
        Mass you = new Mass(50, Mass.Unit.kg);
        System.out.println("Your own blood: " + bloodOf(you));
    }

    /**
     * Step 1: calculates how many cells there are in this much blood.
     */
    public static Dimensionless numberOfCells(VolumetricObjectDensity cellsInBlood, Volume blood) {
        return null; // TODO
    }

    /**
     * Step 2: calculates how many new cells you need per second, if every cell lives this long.
     */
    public static Frequency newCells(Dimensionless cells, Duration lifeOfACell) {
        return null; // TODO
    }

    /**
     * Step 3: calculates how long the line is if you put all cells next to each other.
     */
    public static Length lengthOfTheLine(Dimensionless cells, Length widthOfACell) {
        return null; // TODO
    }

    /**
     * Step 4: calculates how long it takes to make this many cells at this speed.
     */
    public static Duration timeToMake(Dimensionless cells, Frequency speed) {
        return null; // TODO
    }

    /**
     * Step 5: calculates how much blood somebody with this mass has.
     */
    public static Volume bloodOf(Mass person) {
        return null; // TODO
    }
}
