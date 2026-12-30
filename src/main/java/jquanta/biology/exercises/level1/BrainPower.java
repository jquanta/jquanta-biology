package jquanta.biology.exercises.level1;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/the_brain.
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
        System.out.println("20% of it: " + body.scaleBy(0.2));

        // Step 2
        Power brain = powerOf(energyIn(BRAIN_GLUCOSE));
        System.out.println("Your brain: " + brain);
        System.out.printf("That is %.1f%% of the power, for %.1f%% of the mass%n", percent(brain, body), percent(BRAIN, BODY));

        // Step 3
        System.out.println("One kilogram of brain: " + perKilogram(brain, BRAIN));
        System.out.println("One kilogram of the rest: " + perKilogram(body.subtract(brain), BODY.subtract(BRAIN)));

        // Step 4
        System.out.println("One sugar cube lasts " + howLong(energyIn(SUGAR_CUBE), brain).format(Duration.Unit.min));
        System.out.printf("Sugar cubes in a day: %.1f%n", BRAIN_GLUCOSE.divide(SUGAR_CUBE).si());
        System.out.printf("LED lamps: %.1f%n", brain.divide(LED_LAMP).si());

        // Step 5
        SimpleChart chart = new SimpleChart("How much of your resting energy goes to your brain?");
        chart.setXAxis("Age (years)");
        chart.setYAxis("Brain (% of the resting energy)");
        for (int age = 0; age < BOYS_GLUCOSE.length; age++) {
            double boy = brainShare(BOYS_GLUCOSE[age], BOYS_RESTING[age]);
            double girl = brainShare(GIRLS_GLUCOSE[age], GIRLS_RESTING[age]);
            chart.addPoint("Boys", age, boy);
            chart.addPoint("Girls", age, girl);
            System.out.printf("Age %d: boys %.1f%%, girls %.1f%%, the brain of a boy uses %s%n", age, boy, girl,
                    powerOf(energyIn(BOYS_GLUCOSE[age])).format(Power.Unit.W));
        }
        chart.show();

        // Extra challenge: an adult woman (table S2)
        Power woman = powerOf(new Energy(1243.4, Energy.Unit.kcal));
        Power herBrain = powerOf(energyIn(new Mass(80.2, Mass.Unit.g)));
        System.out.printf("A woman: brain %s, %.1f%% of the power, %.1f%% of the mass%n", herBrain.format(Power.Unit.W),
                percent(herBrain, woman), percent(new Mass(1310, Mass.Unit.g), new Mass(51.1, Mass.Unit.kg)));

        // Extra challenge: a hard test of an hour, with 5% more power for the whole brain
        Energy extra = brain.scaleBy(0.05).multiply(new Duration(1, Duration.Unit.h));
        System.out.printf("A hard test: %s, or %.2f g of glucose%n", extra.format(Energy.Unit.kcal),
                extra.divide(ENERGY_PER_GRAM).si());

        // Extra challenge: a breakfast of 200 kcal
        System.out.println("A breakfast of 200 kcal lasts "
                + howLong(new Energy(200, Energy.Unit.kcal), brain).format(Duration.Unit.h));
    }

    /**
     * Step 1: the power of something that uses this much energy in one day.
     */
    static Power powerOf(Energy perDay) {
        return perDay.divide(ONE_DAY);
    }

    /**
     * Step 2: the energy in this much glucose.
     */
    static Energy energyIn(Mass glucose) {
        return ENERGY_PER_GRAM.scaleBy(glucose.getInUnit(Mass.Unit.g));
    }

    /**
     * Step 2: how many percent the part is of the whole.
     */
    static double percent(Power part, Power whole) {
        return 100 * part.divide(whole).si();
    }

    /**
     * Step 2: how many percent the part is of the whole.
     */
    static double percent(Mass part, Mass whole) {
        return 100 * part.divide(whole).si();
    }

    /**
     * Step 3: the power of one kilogram, if this mass uses this power.
     */
    static Power perKilogram(Power power, Mass mass) {
        return power.scaleBy(1 / mass.getInUnit(Mass.Unit.kg));
    }

    /**
     * Step 4: how long this energy lasts at this power.
     */
    static Duration howLong(Energy energy, Power power) {
        return energy.divide(power);
    }

    /**
     * Step 5: how many percent of the resting energy the brain uses, if it takes up this much glucose in a day.
     */
    static double brainShare(Mass glucosePerDay, Energy restingPerDay) {
        return percent(powerOf(energyIn(glucosePerDay)), powerOf(restingPerDay));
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
