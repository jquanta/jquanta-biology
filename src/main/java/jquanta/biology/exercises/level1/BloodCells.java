package jquanta.biology.exercises.level1;

import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/blood_cells.
 */
public class BloodCells {

    private static final Density BLOOD = new Density(1060, Density.Unit.kg_m3);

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
        System.out.println("Your own new cells per second: "
                + newCells(numberOfCells(cellsInBlood, bloodOf(you)), lifeOfACell));

        // Extra challenges
        System.out.printf("New cells in a night: %,.0f%n", newCellsIn(speed, new Duration(8, Duration.Unit.h)));
        System.out.println("The surface of all cells: " + surfaceOf(cells, new Area(136, Area.Unit.mum2)));
        System.out.println("His grain of sand: " + widthOfTheGrain(widthOfACell, 25_000).format(Length.Unit.mm));
    }

    /**
     * Step 1: calculates how many cells there are in this much blood.
     */
    public static Dimensionless numberOfCells(VolumetricObjectDensity cellsInBlood, Volume blood) {
        return cellsInBlood.multiply(blood);
    }

    /**
     * Step 2: calculates how many new cells you need per second, if every cell lives this long.
     */
    public static Frequency newCells(Dimensionless cells, Duration lifeOfACell) {
        return cells.divide(lifeOfACell);
    }

    /**
     * Step 3: calculates how long the line is if you put all cells next to each other.
     */
    public static Length lengthOfTheLine(Dimensionless cells, Length widthOfACell) {
        return widthOfACell.scaleBy(cells.si);
    }

    /**
     * Step 4: calculates how long it takes to make this many cells at this speed.
     */
    public static Duration timeToMake(Dimensionless cells, Frequency speed) {
        return cells.divide(speed);
    }

    /**
     * Step 5: calculates how much blood somebody with this mass has.
     */
    public static Volume bloodOf(Mass person) {
        Mass blood = person.scaleBy(0.07);
        return blood.divide(BLOOD);
    }

    /** Extra: how many new cells you make in this time. */
    static double newCellsIn(Frequency speed, Duration time) {
        return speed.multiply(time).si;
    }

    /** Extra: the surface of all cells together. */
    static Area surfaceOf(Dimensionless cells, Area oneCell) {
        return oneCell.scaleBy(cells.si);
    }

    /** Extra: how wide a ball is, if its volume is this many times as large as that of a cell. */
    static Length widthOfTheGrain(Length widthOfACell, double timesTheVolume) {
        return widthOfACell.scaleBy(Math.cbrt(timesTheVolume));
    }
}
