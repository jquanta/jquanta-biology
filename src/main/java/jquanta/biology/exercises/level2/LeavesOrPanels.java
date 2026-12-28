package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/leaves_or_solar_panels.
 */
public class LeavesOrPanels {

    static final Area ONE_M2 = new Area(1, Area.Unit.m2);
    static final Area HECTARE = new Area(1, Area.Unit.ha);
    static final Duration YEAR = new Duration(365, Duration.Unit.day);

    /** The sunlight on one square meter in De Bilt, for each month from January, in MJ. */
    static final double[] SUNLIGHT = {73, 129, 267, 424, 542, 551, 553, 469, 314, 188, 84, 54};

    // New plant material in one year, without the water
    static final Mass CORN_PER_HECTARE = new Mass(16.4, Mass.Unit.t);
    static final Mass FOREST_PER_M2 = new Mass(1.2, Mass.Unit.kg);

    /** The energy in 1 gram of glucose. */
    static final Energy ENERGY_PER_GRAM = new Energy(15.6, Energy.Unit.kJ);

    static final double PANEL = 0.22;

    /** Which part of the energy is left after each step in a leaf. */
    static final double[] STEPS_IN_A_LEAF = {0.53, 0.70, 0.76, 0.32, 0.60};

    public static void main(String[] args) {
        // Step 1
        Energy sun = sunlight(0, 11);
        System.out.println("Sunlight on 1 m2 in a year: " + sun.format(Energy.Unit.MJ) + ", or " + sun.format(Energy.Unit.kWh));
        System.out.println("On average: " + sun.divide(YEAR).format(Power.Unit.W));

        // Step 2
        Mass corn = perSquareMeter(CORN_PER_HECTARE, HECTARE);
        System.out.println("Corn on 1 m2: " + corn.format(Mass.Unit.kg) + ", with " + energyIn(corn).format(Energy.Unit.MJ));
        System.out.printf("Corn stores %.2f%% of the sunlight%n", percent(energyIn(corn), sun));
        System.out.printf("Forest: %s, %.2f%%%n", energyIn(FOREST_PER_M2).format(Energy.Unit.MJ), percent(energyIn(FOREST_PER_M2), sun));

        // Step 3
        Energy panel = sun.scaleBy(PANEL);
        System.out.println("Solar panel: " + panel.format(Energy.Unit.kWh));
        System.out.printf("As much as %.0f m2 of corn, or %.0f m2 of forest%n",
                panel.divide(energyIn(corn)).si, panel.divide(energyIn(FOREST_PER_M2)).si);
        SimpleChart chart = new SimpleChart("Energy on one square meter in the Netherlands");
        chart.setXAxis("Month");
        chart.setYAxis("Energy (MJ in a month)");
        for (int month = 0; month < SUNLIGHT.length; month++) {
            chart.addPoint("Sunlight", month + 1, SUNLIGHT[month]);
            chart.addPoint("Solar panel", month + 1, PANEL * SUNLIGHT[month]);
        }
        chart.show();
        System.out.printf("The best month gives %.0f times as much as the worst%n", SUNLIGHT[6] / SUNLIGHT[11]);

        // Step 4
        double left = 1;
        for (double step : STEPS_IN_A_LEAF) {
            left = left * step;
            System.out.printf("%.0f%% is left: %.1f%%%n", 100 * step, 100 * left);
        }
        Energy growing = sunlight(4, 8);
        System.out.printf("May to September: %s, corn stores %.2f%%%n", growing.format(Energy.Unit.MJ), percent(energyIn(corn), growing));

        // Step 5
        Energy food = new Energy(2000, Energy.Unit.kcal).scaleBy(365);
        System.out.println("Your food in a year: " + food.format(Energy.Unit.MJ));
        System.out.println("Corn field for one person: " + areaFor(food, energyIn(corn)).format(Area.Unit.m2));
    }

    /** The sunlight on one square meter, from the first month to the last. January is 0. */
    static Energy sunlight(int firstMonth, int lastMonth) {
        Energy total = Energy.ZERO;
        for (int month = firstMonth; month <= lastMonth; month++) {
            total = total.add(new Energy(SUNLIGHT[month], Energy.Unit.MJ));
        }
        return total;
    }

    /** How much of this harvest grew on one square meter. */
    static Mass perSquareMeter(Mass harvest, Area field) {
        return harvest.scaleBy(ONE_M2.divide(field).si);
    }

    /** The energy in this much plant, as if all of it were glucose. */
    static Energy energyIn(Mass plant) {
        return ENERGY_PER_GRAM.scaleBy(plant.getInUnit(Mass.Unit.g));
    }

    static double percent(Energy part, Energy whole) {
        return 100 * part.divide(whole).si;
    }

    /** What is left of the energy after all steps in a leaf. */
    static double leftInALeaf() {
        double left = 1;
        for (double step : STEPS_IN_A_LEAF) {
            left = left * step;
        }
        return left;
    }

    /** How much land you need for this much energy. */
    static Area areaFor(Energy energy, Energy perSquareMeter) {
        return ONE_M2.scaleBy(energy.divide(perSquareMeter).si);
    }
}
