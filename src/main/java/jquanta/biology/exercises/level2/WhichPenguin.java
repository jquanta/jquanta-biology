package jquanta.biology.exercises.level2;

import jquanta.biology.exercises.level2.Penguin.Sex;
import jquanta.biology.exercises.level2.Penguin.Species;
import jquanta.common.charts.SimpleChart;
import jquanta.common.charts.SimpleDrawing;
import org.djunits.quantity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.ToDoubleFunction;

/**
 * Exercise: Which penguin is this?
 *
 * The assignment is in docs/which_penguin_is_this.md. Every method below that says TODO is yours to finish.
 */
public class WhichPenguin {

    /** All 344 penguins, also the ones that the scientists couldn't measure. */
    static final List<Penguin> ALL = Penguin.fromResource("/data/antarctica/palmer-station/penguins.csv");
    static final List<String> ISLANDS = List.of("Biscoe", "Dream", "Torgersen");

    /** Learn from the penguins of 2007 and 2008, and test with the ones of 2009. Only the measured ones are in these lists. */
    static final List<Penguin> LEARN =
            ALL.stream().filter(Penguin::isMeasured).filter(penguin -> penguin.year() < 2009).toList();
    static final List<Penguin> TEST =
            ALL.stream().filter(Penguin::isMeasured).filter(penguin -> penguin.year() == 2009).toList();

    public static void main(String[] args) {
        // The first five lines of the file
        ALL.stream().limit(5).forEach(System.out::println);

        // Your program starts here
    }

    // These read a number of a penguin. They stop the program if the scientists didn't measure it.

    static double beak(Penguin penguin) {
        return penguin.beakLength().getInUnit(Length.Unit.mm);
    }

    static double thickness(Penguin penguin) {
        return penguin.beakThickness().getInUnit(Length.Unit.mm);
    }

    static double flipper(Penguin penguin) {
        return penguin.flipper().getInUnit(Length.Unit.mm);
    }

    static double grams(Penguin penguin) {
        return penguin.mass().getInUnit(Mass.Unit.g);
    }

    /** Only the penguins of this species. */
    static List<Penguin> only(List<Penguin> penguins, Species species) {
        return penguins.stream().filter(penguin -> penguin.species() == species).toList();
    }

    /** Such as "Gentoo". */
    static String name(Species species) {
        return species.name().charAt(0) + species.name().substring(1).toLowerCase(Locale.ENGLISH);
    }

    /** Step 1: how many penguins of this species have their nest on this island? */
    static int count(List<Penguin> penguins, Species species, String island) {
        // TODO
        return 0;
    }

    /** Step 2: only the penguins that the scientists measured. */
    static List<Penguin> measured(List<Penguin> penguins) {
        // TODO
        return null;
    }

    /** Step 2: the average of one number, such as the mass. */
    static double average(List<Penguin> penguins, ToDoubleFunction<Penguin> number) {
        // TODO
        return 0;
    }

    /** Step 3: the penguins with a beak that is longer than the average of this list. */
    static List<Penguin> longBeaks(List<Penguin> penguins) {
        // TODO
        return null;
    }

    /** Step 3: all other penguins of this list. This one is ready for you. */
    static List<Penguin> shortBeaks(List<Penguin> penguins) {
        List<Penguin> shortBeaks = new ArrayList<>(penguins);
        shortBeaks.removeAll(longBeaks(penguins));
        return shortBeaks;
    }

    /** Step 3: prints how thick the short and the long beaks are, on average. This one is ready for you. */
    static void printThickness(String name, List<Penguin> penguins) {
        System.out.printf("%s: short beaks are %.1f mm thick, and long beaks %.1f mm%n", name,
                average(shortBeaks(penguins), WhichPenguin::thickness), average(longBeaks(penguins), WhichPenguin::thickness));
    }

    /** Step 3: a line from the short beaks to the long ones, for all penguins and for every species. This one is ready for you. */
    static SimpleChart thicknessChart(List<Penguin> penguins) {
        SimpleChart chart = new SimpleChart("Are long beaks thicker?");
        chart.setXAxis("Length of the beak (mm)");
        chart.setYAxis("Thickness of the beak (mm)");
        for (Species species : Species.values()) {
            addLine(chart, name(species), only(penguins, species));
        }
        addLine(chart, "All together", penguins);
        return chart;
    }

    private static void addLine(SimpleChart chart, String line, List<Penguin> penguins) {
        for (List<Penguin> half : List.of(shortBeaks(penguins), longBeaks(penguins))) {
            chart.addPoint(line, average(half, WhichPenguin::beak), average(half, WhichPenguin::thickness));
        }
    }

    /** Step 3: a dot for every penguin: a longer beak is more to the right, and a thicker one is higher. This one is ready. */
    static SimpleDrawing beakDrawing(List<Penguin> penguins) {
        SimpleDrawing drawing = new SimpleDrawing("Longer beaks to the right, thicker beaks higher");
        for (Species species : Species.values()) {
            for (Penguin penguin : only(penguins, species)) {
                // Three times the thickness: otherwise all dots are in a flat cloud
                drawing.addDot(name(species), beak(penguin), 3 * thickness(penguin));
            }
        }
        return drawing;
    }

    /** Step 4: a rule with two limits, both in millimeters. */
    record Rule(double flipperLimit, double beakLimit) {

        /** Long flippers: a gentoo. Otherwise, a long beak: a chinstrap. And all others are Adelies. */
        Species guess(Penguin penguin) {
            // TODO
            return null;
        }
    }

    /** Step 4: how many penguins does this rule get right? */
    static int right(List<Penguin> penguins, Rule rule) {
        // TODO
        return 0;
    }

    /** Step 4: tries all limits, and keeps the best rule. If two are equally good, the first one wins. */
    static Rule bestRule(List<Penguin> penguins) {
        // TODO
        return null;
    }

    /** Step 5: only the penguins of which we know if they are male or female. This one is ready for you. */
    static List<Penguin> knownSex(List<Penguin> penguins) {
        return penguins.stream().filter(penguin -> penguin.sex() != Sex.UNKNOWN).toList();
    }

    /** Step 5: a penguin that is heavier than its limit is a male. How many do you get right? */
    static int rightSex(List<Penguin> penguins, ToDoubleFunction<Penguin> limit) {
        // TODO
        return 0;
    }

    /** Step 5: the average mass of a species, in grams. This one is ready for you. */
    static double limitOf(List<Penguin> penguins, Species species) {
        return average(only(penguins, species), WhichPenguin::grams);
    }
}
