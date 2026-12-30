package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.List;
import org.djunits.quantity.*;
import org.djunits.unit.system.UnitSystem;

/**
 * Solution of the exercise in docs/caffeine_at_night.
 */
public class CaffeineAtNight {

    /** Milligrams per liter, for a little caffeine in a lot of water. 1 mg/L is 0.001 kg/m3. */
    static final Density.Unit MG_PER_L = (Density.Unit) Density.Unit.kg_m3
            .deriveUnit("mg/L", "milligram per liter", 1e-3, UnitSystem.SI_DERIVED);

    static final Mass COFFEE = mg(60);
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
            System.out.println("After " + time.format(Duration.Unit.h) + ": "
                    + left(COFFEE, time, HALF_LIFE).format(Mass.Unit.mg));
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
        printLastDrink("Coffee", COFFEE);
        printLastDrink("Cola", COLA);
        printLastDrink("Energy drink", ENERGY_DRINK);

        // Extra challenge: three coffees
        System.out.println("Coffee at 8:00, 12:00 and 16:00: " + threeCoffees(16).format(Mass.Unit.mg) + " at 16:00, and "
                + threeCoffees(23).format(Mass.Unit.mg) + " at 23:00");
        SimpleChart day = new SimpleChart("Three coffees on one day");
        day.setXAxis("Time of the day (hours)");
        day.setYAxis("Caffeine in your body (mg)");
        for (int minute = 8 * 60; minute <= 24 * 60; minute += 5) {
            double hour = minute / 60.0;
            day.addPoint("Caffeine", hour, threeCoffees(hour).getInUnit(Mass.Unit.mg));
        }
        day.show();

        // Extra challenge: every day the same
        for (int halfLife : new int[] {4, 15}) {
            List<Mass> tops = everyDay(hours(halfLife), 14);
            System.out.println("Every day, with a half-life of " + halfLife + " hours: "
                    + tops.stream().map(top -> top.format(Mass.Unit.mg)).toList());
            System.out.println("The last day at 23:00: "
                    + left(tops.getLast(), FROM_16_TO_23, hours(halfLife)).format(Mass.Unit.mg));
        }

        // Extra challenge: the first 45 minutes
        List<Mass> slowly = slowly(COFFEE, 45, 7 * 60);
        System.out.println("The top: " + slowly.stream().max(Mass::compareTo).orElseThrow().format(Mass.Unit.mg)
                + ", and at 23:00: " + slowly.getLast().format(Mass.Unit.mg));
    }

    private static void printLastDrink(String name, Mass caffeine) {
        double wait = timeUntil(caffeine, mg(10), HALF_LIFE).getInUnit(Duration.Unit.h);
        System.out.printf("%s: %.1f hours, so drink it before %s%n", name, wait, clock(23 - wait));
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

    /** The caffeine in your body at this hour, after a coffee at 8:00, at 12:00 and at 16:00. */
    static Mass threeCoffees(double hour) {
        Mass total = mg(0);
        for (int coffee : new int[] {8, 12, 16}) {
            if (hour >= coffee) {
                total = total.add(left(COFFEE, hours(hour - coffee), HALF_LIFE));
            }
        }
        return total;
    }

    /** One coffee every day at 16:00: what is in your body right after each coffee. */
    static List<Mass> everyDay(Duration halfLife, int days) {
        List<Mass> tops = new ArrayList<>();
        Mass now = mg(0);
        for (int day = 0; day < days; day++) {
            now = left(now, hours(24), halfLife).add(COFFEE);
            tops.add(now);
        }
        return tops;
    }

    /** What is in your body after every minute, if the caffeine comes in evenly during the first minutes. */
    static List<Mass> slowly(Mass caffeine, int minutesToComeIn, int minutes) {
        List<Mass> amounts = new ArrayList<>();
        Mass now = mg(0);
        for (int minute = 1; minute <= minutes; minute++) {
            now = left(now, hours(1 / 60.0), HALF_LIFE);
            if (minute <= minutesToComeIn) {
                now = now.add(caffeine.divideBy(minutesToComeIn));
            }
            amounts.add(now);
        }
        return amounts;
    }

    /** Writes 12.66 hours as 12:40. */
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
