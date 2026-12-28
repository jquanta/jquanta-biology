package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.*;
import org.djunits.unit.system.UnitSystem;

/**
 * Solution of the exercise in docs/caffeine_at_night.
 */
public class CaffeineAtNight {

    /** Milligrams per liter, for a little caffeine in a lot of water. 1 mg/L is 0.001 kg/m3. */
    static final Density.Unit MG_PER_L = (Density.Unit) Density.Unit.kg_m3
            .deriveUnit("mg/L", "milligram per liter", 1e-3, UnitSystem.SI_DERIVED);

    static final Mass COFFEE = mg(85);
    static final Mass ENERGY_DRINK = mg(80);
    static final Mass COLA = mg(33);

    static final Duration HALF_LIFE = hours(4);
    static final Duration FROM_16_TO_23 = hours(7);

    /** The caffeine spreads through about 0.6 liters for every kilogram of your body. */
    static final double LITERS_PER_KG = 0.6;

    public static void main(String[] args) {
        // Step 1
        for (int halfLives = 0; halfLives <= 5; halfLives++) {
            Duration time = HALF_LIFE.scaleBy(halfLives);
            System.out.println("After " + time.format(Duration.Unit.h) + ": " + left(COFFEE, time, HALF_LIFE).format(Mass.Unit.mg));
        }

        // Step 2
        System.out.println("Coffee at 23:00: " + left(COFFEE, FROM_16_TO_23, HALF_LIFE).format(Mass.Unit.mg));
        System.out.println("Energy drink at 23:00: " + left(ENERGY_DRINK, FROM_16_TO_23, HALF_LIFE).format(Mass.Unit.mg));
        System.out.println("Cola at 23:00: " + left(COLA, FROM_16_TO_23, HALF_LIFE).format(Mass.Unit.mg));
        System.out.println("Coffee, half-life of 2 hours: " + left(COFFEE, FROM_16_TO_23, hours(2)).format(Mass.Unit.mg));
        System.out.println("Coffee, half-life of 8 hours: " + left(COFFEE, FROM_16_TO_23, hours(8)).format(Mass.Unit.mg));

        // Step 3
        SimpleChart chart = new SimpleChart("Caffeine in your body after a coffee at 16:00");
        chart.setXAxis("Time after the coffee", Duration.Unit.h);
        chart.setYAxis("Caffeine", Mass.Unit.mg);
        for (int halfLife : new int[] {2, 4, 8}) {
            for (int quarter = 0; quarter <= 4 * 16; quarter++) {
                Duration time = hours(quarter / 4.0);
                chart.addPoint("Half-life " + halfLife + " hours", time, left(COFFEE, time, hours(halfLife)));
            }
        }
        chart.show();

        // Step 4
        for (int kg : new int[] {40, 80}) {
            Mass you = new Mass(kg, Mass.Unit.kg);
            Mass atNight = left(COFFEE, FROM_16_TO_23, HALF_LIFE);
            System.out.println(kg + " kg: " + concentration(COFFEE, you).format(MG_PER_L) + " at 16:00, "
                    + concentration(atNight, you).format(MG_PER_L) + " at 23:00");
            System.out.printf("%d kg: %.1f mg of caffeine for each kilogram%n", kg, perKilogram(COFFEE, you));
        }

        // Step 5
        Duration wait = timeUntil(COFFEE, mg(10), HALF_LIFE);
        System.out.println("Until 10 mg is left: " + wait.format(Duration.Unit.h) + ", so drink it before " + clock(23 - wait.getInUnit(Duration.Unit.h)));
        wait = timeUntil(COLA, mg(10), HALF_LIFE);
        System.out.println("For cola: " + wait.format(Duration.Unit.h) + ", so before " + clock(23 - wait.getInUnit(Duration.Unit.h)));

        // Extra challenges
        System.out.println("Coffee at 8:00, 12:00 and 16:00: " + threeCoffees().format(Mass.Unit.mg) + " at 23:00");
    }

    /** What is left of the caffeine after this time. Every half-life, half of it disappears. */
    static Mass left(Mass start, Duration time, Duration halfLife) {
        return start.scaleBy(Math.pow(0.5, time.divide(halfLife).si));
    }

    /** How much caffeine there is in every liter of body water. */
    static Density concentration(Mass caffeine, Mass body) {
        return caffeine.divide(water(body));
    }

    /** The volume in which the caffeine spreads. */
    static Volume water(Mass body) {
        return new Volume(LITERS_PER_KG * body.getInUnit(Mass.Unit.kg), Volume.Unit.L);
    }

    /** Milligrams of caffeine for every kilogram of your body. */
    static double perKilogram(Mass caffeine, Mass body) {
        return caffeine.getInUnit(Mass.Unit.mg) / body.getInUnit(Mass.Unit.kg);
    }

    /** How long it takes until only the goal is left: the number of halvings, times the half-life. */
    static Duration timeUntil(Mass start, Mass goal, Duration halfLife) {
        double halvings = Math.log(start.divide(goal).si) / Math.log(2);
        return halfLife.scaleBy(halvings);
    }

    static Mass threeCoffees() {
        return left(COFFEE, hours(15), HALF_LIFE).add(left(COFFEE, hours(11), HALF_LIFE)).add(left(COFFEE, hours(7), HALF_LIFE));
    }

    /** Writes 10.65 hours as 10:39. */
    static String clock(double hours) {
        long minutes = Math.round(hours * 60);
        return String.format("%d:%02d", minutes / 60, minutes % 60);
    }

    static Mass mg(double value) {
        return new Mass(value, Mass.Unit.mg);
    }

    static Duration hours(double value) {
        return new Duration(value, Duration.Unit.h);
    }
}
