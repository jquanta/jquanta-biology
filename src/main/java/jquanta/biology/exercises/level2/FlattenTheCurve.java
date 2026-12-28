package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.IntToDoubleFunction;
import org.djunits.quantity.Duration;

/**
 * Solution of the exercise in docs/flatten_the_curve.
 */
public class FlattenTheCurve {

    /** How many people are not infected yet, contagious or immune on one day, and how many are in a bed in intensive care. */
    record Day(double notInfected, double contagious, double immune, double inIntensiveCare) {

        /** The next day, if people have this part of their normal contacts: 1 is all of them, 0.5 is half. */
        Day next(double contacts) {
            double infected = contagious * INFECTS * contacts * partInOneDay(CONTAGIOUS) * notInfected / PEOPLE;
            double noLongerContagious = contagious * partInOneDay(CONTAGIOUS);
            double arriving = noLongerContagious * NEEDS_INTENSIVE_CARE;
            double leaving = inIntensiveCare * partInOneDay(IN_INTENSIVE_CARE);
            return new Day(notInfected - infected, contagious + infected - noLongerContagious,
                    immune + noLongerContagious, inIntensiveCare + arriving - leaving);
        }
    }

    static final double PEOPLE = 17_400_000;
    static final double FIRST_CONTAGIOUS = 1000;
    static final double BEDS = 1150;

    /** How many others one person infects, if nobody is immune and nobody does anything. */
    static final double INFECTS = 2.4;
    static final Duration CONTAGIOUS = new Duration(6.5, Duration.Unit.day);
    static final Duration IN_INTENSIVE_CARE = new Duration(10, Duration.Unit.day);
    /** 4.4% of the infected people go to a hospital, and 30% of those to intensive care. */
    static final double NEEDS_INTENSIVE_CARE = 0.044 * 0.30;

    static final Duration DAY = new Duration(1, Duration.Unit.day);

    public static void main(String[] args) {
        // Step 1 and 2
        List<Day> nothing = epidemic(300, day -> 1);
        SimpleChart people = new SimpleChart("An epidemic, if nobody does anything");
        people.setXAxis("Time (days)");
        people.setYAxis("People (millions)");
        for (int day = 0; day <= 150; day++) {
            people.addPoint("Not infected yet", day, million(nothing.get(day).notInfected()));
            people.addPoint("Contagious", day, million(nothing.get(day).contagious()));
            people.addPoint("Immune", day, million(nothing.get(day).immune()));
        }
        people.show();
        print("Nothing", nothing);

        // Step 3
        SimpleChart curves = new SimpleChart("Flattening the curve");
        curves.setXAxis("Time (days)");
        curves.setYAxis("People in intensive care");
        for (int fewer : new int[] {0, 25, 40, 50}) {
            double contacts = 1 - fewer / 100.0;
            List<Day> days = epidemic(1500, day -> contacts);
            print(fewer + "% fewer contacts", days);
            for (int day = 0; day <= 365; day++) {
                curves.addPoint(fewer == 0 ? "Nothing changes" : fewer + "% fewer contacts", day, days.get(day).inIntensiveCare());
            }
        }
        curves.addPoint("Beds", 0, BEDS);
        curves.addPoint("Beds", 365, BEDS);
        curves.show();
        System.out.println("It fits from " + fewerContactsThatFit() + "% fewer contacts");

        // Step 4
        int latest = latestStart(0.3);
        System.out.println("70% fewer contacts must start at the latest on day " + latest);
        for (int weeks = 0; weeks <= 2; weeks++) {
            int start = latest + 7 * weeks;
            print("Start on day " + start, epidemic(300, day -> day < start ? 1 : 0.3));
        }

        // Step 5
        SimpleChart waves = new SimpleChart("Back to normal after 60 days");
        waves.setXAxis("Time (days)");
        waves.setYAxis("People in intensive care");
        List<Day> stopped = epidemic(400, day -> day < latest || day >= latest + 60 ? 1 : 0.3);
        print("Back to normal after 60 days", stopped);
        for (int day = 0; day <= 250; day++) {
            waves.addPoint("In intensive care", day, stopped.get(day).inIntensiveCare());
        }
        waves.addPoint("Beds", 0, BEDS);
        waves.addPoint("Beds", 250, BEDS);
        waves.show();
    }

    /** Every day of an epidemic. The function says which part of the normal contacts people have on a day. */
    static List<Day> epidemic(int days, IntToDoubleFunction contacts) {
        List<Day> all = new ArrayList<>();
        Day today = new Day(PEOPLE - FIRST_CONTAGIOUS, FIRST_CONTAGIOUS, 0, 0);
        for (int day = 0; day <= days; day++) {
            all.add(today);
            today = today.next(contacts.applyAsDouble(day));
        }
        return all;
    }

    /** Which part of a longer time one day is. A day of 6.5 days is 1/6.5. */
    static double partInOneDay(Duration duration) {
        return DAY.divide(duration).si;
    }

    static double mostBeds(List<Day> days) {
        return days.stream().mapToDouble(Day::inIntensiveCare).max().orElseThrow();
    }

    /** The number of the day with the most people in intensive care. */
    static int busiestDay(List<Day> days) {
        return days.indexOf(days.stream().max(Comparator.comparingDouble(Day::inIntensiveCare)).orElseThrow());
    }

    /** Which part of all people was infected, on the last day of this list. */
    static double infected(List<Day> days) {
        return 1 - days.getLast().notInfected() / PEOPLE;
    }

    /** The smallest percentage of fewer contacts, from the first day, with which there are always enough beds. */
    static int fewerContactsThatFit() {
        int fewer = 0;
        while (mostBeds(withFewerContacts(fewer)) > BEDS) {
            fewer++;
        }
        return fewer;
    }

    static List<Day> withFewerContacts(int percent) {
        return epidemic(1500, day -> 1 - percent / 100.0);
    }

    /** The last day on which people can start with this part of their contacts, if there must always be enough beds. */
    static int latestStart(double contacts) {
        int start = 0;
        while (mostBeds(startingOn(start + 1, contacts)) <= BEDS) {
            start++;
        }
        return start;
    }

    static List<Day> startingOn(int start, double contacts) {
        return epidemic(300, day -> day < start ? 1 : contacts);
    }

    private static double million(double people) {
        return people / 1e6;
    }

    private static void print(String name, List<Day> days) {
        System.out.printf("%s: at most %.0f in intensive care, on day %d. Infected in the end: %.1f%%%n",
                name, mostBeds(days), busiestDay(days), 100 * infected(days));
    }
}
