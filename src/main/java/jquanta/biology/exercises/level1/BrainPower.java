package jquanta.biology.exercises.level1;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;

/**
 * Exercise: how many watts does your brain use?
 *
 * The assignment is in docs/the_brain. Every method below that says TODO is yours to finish.
 */
public class BrainPower {

    // An adult man (Kuzawa and others, 2014, table S1)
    static final Mass BODY = new Mass(68.6, Mass.Unit.kg);
    static final Mass BRAIN = new Mass(1450, Mass.Unit.g);
    /** The energy that his body uses in one day, at rest. */
    static final Energy RESTING_ENERGY = new Energy(1727.6, Energy.Unit.kcal);
    /** The glucose that his brain takes up in one day. */
    static final Mass BRAIN_GLUCOSE = new Mass(88.8, Mass.Unit.g);

    /** The energy that your body gets out of 1 gram of glucose. */
    static final Energy ENERGY_PER_GRAM = new Energy(3.72, Energy.Unit.kcal);
    static final Duration ONE_DAY = new Duration(1, Duration.Unit.day);

    static final Mass SUGAR_CUBE = new Mass(4, Mass.Unit.g);
    static final Power LED_LAMP = new Power(8.5, Power.Unit.W);

    // Children of 0 to 15 years old: the place in the array is the age (Kuzawa and others, 2014, tables S1 and S2)
    static final Mass[] BOYS_GLUCOSE = grams(19.7, 54.1, 107.2, 145.3, 162.4, 167.0, 165.4, 161.3, 155.5, 148.7, 142.0,
            136.9, 134.5, 134.4, 134.3, 131.6);
    static final Energy[] BOYS_RESTING = kilocalories(139.4, 496.0, 745.8, 865.5, 912.4, 951.6, 994.2, 1048.1, 1113.5,
            1190.2, 1261.1, 1337.1, 1420.6, 1510.5, 1601.9, 1689.4);
    static final Mass[] GIRLS_GLUCOSE = grams(17.5, 51.8, 97.9, 127.6, 141.7, 146.0, 145.0, 141.9, 137.2, 131.7, 126.3,
            122.2, 120.5, 120.9, 121.2, 119.1);
    static final Energy[] GIRLS_RESTING = kilocalories(109.1, 443.8, 665.6, 778.6, 813.7, 845.8, 887.1, 944.7, 1014.9,
            1092.4, 1145.8, 1196.2, 1241.1, 1277.6, 1306.3, 1328.3);

    public static void main(String[] args) {
        // Step 1
        Power body = powerOf(RESTING_ENERGY);
        System.out.println("Your body at rest: " + body);

        // Step 2

        // Step 3

        // Step 4

        // Step 5
    }

    /**
     * Step 1: the power of something that uses this much energy in one day.
     */
    static Power powerOf(Energy perDay) {
        return null; // TODO
    }

    /**
     * Step 2: the energy in this much glucose.
     */
    static Energy energyIn(Mass glucose) {
        return null; // TODO
    }

    /**
     * Step 2: how many percent the part is of the whole.
     */
    static double percent(Power part, Power whole) {
        return 0; // TODO
    }

    /**
     * Step 2: how many percent the part is of the whole.
     */
    static double percent(Mass part, Mass whole) {
        return 0; // TODO
    }

    /**
     * Step 3: the power of one kilogram, if this mass uses this power.
     */
    static Power perKilogram(Power power, Mass mass) {
        return null; // TODO
    }

    /**
     * Step 4: how long this energy lasts at this power.
     */
    static Duration howLong(Energy energy, Power power) {
        return null; // TODO
    }

    /**
     * Step 5: how many percent of the resting energy the brain uses, if it takes up this much glucose in a day.
     */
    static double brainShare(Mass glucosePerDay, Energy restingPerDay) {
        return 0; // TODO
    }

    static Mass[] grams(double... values) {
        Mass[] masses = new Mass[values.length];
        for (int i = 0; i < values.length; i++) {
            masses[i] = new Mass(values[i], Mass.Unit.g);
        }
        return masses;
    }

    static Energy[] kilocalories(double... values) {
        Energy[] energies = new Energy[values.length];
        for (int i = 0; i < values.length; i++) {
            energies[i] = new Energy(values[i], Energy.Unit.kcal);
        }
        return energies;
    }
}
