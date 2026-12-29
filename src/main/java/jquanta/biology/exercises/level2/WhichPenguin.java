package jquanta.biology.exercises.level2;

import jquanta.biology.exercises.level2.Penguin.Sex;
import jquanta.biology.exercises.level2.Penguin.Species;
import jquanta.common.charts.SimpleChart;
import jquanta.common.charts.SimpleDrawing;
import org.djunits.quantity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

/**
 * Solution of the exercise in docs/which_penguin_is_this.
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
        // Step 1
        for (Species species : Species.values()) {
            for (String island : ISLANDS) {
                System.out.println(name(species) + " on " + island + ": " + count(ALL, species, island));
            }
        }

        // Step 2
        List<Penguin> measured = measured(ALL);
        ALL.stream().filter(penguin -> !measured.contains(penguin)).forEach(System.out::println);
        System.out.printf("Average mass: %.0f g, and %.0f g if a missing one counts as 0%n", average(measured, WhichPenguin::grams),
                averageWithZeros(ALL));
        for (Species species : Species.values()) {
            List<Penguin> group = only(measured, species);
            System.out.printf("%s: beak %.1f mm long and %.1f mm thick, flipper %.0f mm, mass %.0f g%n", name(species),
                    average(group, WhichPenguin::beak), average(group, WhichPenguin::thickness),
                    average(group, WhichPenguin::flipper), average(group, WhichPenguin::grams));
        }

        // Step 3
        printThickness("All together", measured);
        for (Species species : Species.values()) {
            printThickness(name(species), only(measured, species));
        }
        thicknessChart(measured).show();
        beakDrawing(measured).show();

        // Step 4
        Rule best = bestRule(LEARN);
        System.out.println(best + ": " + right(LEARN, best) + " of " + LEARN.size() + " right, and in 2009 " + right(TEST, best)
                + " of " + TEST.size());
        for (Penguin penguin : TEST) {
            if (best.guess(penguin) != penguin.species()) {
                System.out.println("The rule says " + name(best.guess(penguin)) + ": " + penguin);
            }
        }

        // Step 5
        double limit = average(LEARN, WhichPenguin::grams);
        System.out.printf("One limit of %.0f g: %d of %d right%n", limit, rightSex(TEST, penguin -> limit), knownSex(TEST).size());
        System.out.printf("A limit for each species: %d of %d right%n",
                rightSex(TEST, penguin -> limitOf(LEARN, penguin.species())), knownSex(TEST).size());

        // Extra challenges
        System.out.println("All males: " + rightSex(TEST, penguin -> 0));
        double thin = bestThickness(LEARN, best);
        System.out.println("A gentoo has a beak of less than " + thin + " mm: " + rightWithThinBeaks(LEARN, best, thin) + " and "
                + rightWithThinBeaks(TEST, best, thin));
        System.out.println("Nearest neighbor: " + rightNeighbors(LEARN, TEST, List.of(WhichPenguin::beak, WhichPenguin::thickness,
                WhichPenguin::flipper, WhichPenguin::grams)));
        System.out.println("The same, with a fair scale: " + rightNeighbors(LEARN, TEST, fair(LEARN)));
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
        int count = 0;
        for (Penguin penguin : penguins) {
            if (penguin.species() == species && penguin.island().equals(island)) {
                count++;
            }
        }
        return count;
    }

    /** Step 2: only the penguins that the scientists measured. */
    static List<Penguin> measured(List<Penguin> penguins) {
        List<Penguin> measured = new ArrayList<>();
        for (Penguin penguin : penguins) {
            if (penguin.isMeasured()) {
                measured.add(penguin);
            }
        }
        return measured;
    }

    /** Step 2: the average of one number, such as the mass. */
    static double average(List<Penguin> penguins, ToDoubleFunction<Penguin> number) {
        double sum = 0;
        for (Penguin penguin : penguins) {
            sum += number.applyAsDouble(penguin);
        }
        return sum / penguins.size();
    }

    /** Step 2: what you get if you quietly count a missing mass as 0. */
    static double averageWithZeros(List<Penguin> penguins) {
        return average(penguins, penguin -> penguin.isMeasured() ? grams(penguin) : 0);
    }

    /** Step 3: the penguins with a beak that is longer than the average of this list. */
    static List<Penguin> longBeaks(List<Penguin> penguins) {
        double average = average(penguins, WhichPenguin::beak);
        List<Penguin> longBeaks = new ArrayList<>();
        for (Penguin penguin : penguins) {
            if (beak(penguin) > average) {
                longBeaks.add(penguin);
            }
        }
        return longBeaks;
    }

    /** Step 3: all other penguins of this list. */
    static List<Penguin> shortBeaks(List<Penguin> penguins) {
        List<Penguin> shortBeaks = new ArrayList<>(penguins);
        shortBeaks.removeAll(longBeaks(penguins));
        return shortBeaks;
    }

    static void printThickness(String name, List<Penguin> penguins) {
        System.out.printf("%s: short beaks are %.1f mm thick, and long beaks %.1f mm%n", name,
                average(shortBeaks(penguins), WhichPenguin::thickness), average(longBeaks(penguins), WhichPenguin::thickness));
    }

    /** Step 3: a line from the short beaks to the long ones, for all penguins and for every species. */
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

    /** Step 3: a dot for every penguin: a longer beak is more to the right, and a thicker one is higher. */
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
            if (flipper(penguin) >= flipperLimit) {
                return Species.GENTOO;
            }
            return beak(penguin) >= beakLimit ? Species.CHINSTRAP : Species.ADELIE;
        }
    }

    /** Step 4: how many penguins does this rule get right? */
    static int right(List<Penguin> penguins, Rule rule) {
        int right = 0;
        for (Penguin penguin : penguins) {
            if (rule.guess(penguin) == penguin.species()) {
                right++;
            }
        }
        return right;
    }

    /** Step 4: tries all limits, and keeps the best rule. If two are equally good, the first one wins. */
    static Rule bestRule(List<Penguin> penguins) {
        Rule best = new Rule(190, 35);
        for (int flipper = 190; flipper <= 220; flipper++) {
            for (double beak = 35; beak <= 55; beak += 0.5) {
                Rule rule = new Rule(flipper, beak);
                if (right(penguins, rule) > right(penguins, best)) {
                    best = rule;
                }
            }
        }
        return best;
    }

    /** Step 5: only the penguins of which we know if they are male or female. */
    static List<Penguin> knownSex(List<Penguin> penguins) {
        return penguins.stream().filter(penguin -> penguin.sex() != Sex.UNKNOWN).toList();
    }

    /** Step 5: a penguin that is heavier than its limit is a male. How many do you get right? */
    static int rightSex(List<Penguin> penguins, ToDoubleFunction<Penguin> limit) {
        int right = 0;
        for (Penguin penguin : knownSex(penguins)) {
            Sex guess = grams(penguin) > limit.applyAsDouble(penguin) ? Sex.MALE : Sex.FEMALE;
            if (guess == penguin.sex()) {
                right++;
            }
        }
        return right;
    }

    /** Step 5: the average mass of a species, in grams. */
    static double limitOf(List<Penguin> penguins, Species species) {
        return average(only(penguins, species), WhichPenguin::grams);
    }

    /** Extra challenge: a gentoo has long flippers and also a thin beak. How many are right with that rule? */
    static int rightWithThinBeaks(List<Penguin> penguins, Rule rule, double thicknessLimit) {
        int right = 0;
        for (Penguin penguin : penguins) {
            Species guess = rule.guess(penguin);
            if (guess == Species.GENTOO && thickness(penguin) >= thicknessLimit) {
                guess = beak(penguin) >= rule.beakLimit() ? Species.CHINSTRAP : Species.ADELIE;
            }
            if (guess == penguin.species()) {
                right++;
            }
        }
        return right;
    }

    /** Extra challenge: the limit for the thickness that gets the most penguins right. */
    static double bestThickness(List<Penguin> penguins, Rule rule) {
        double best = 14;
        for (double limit = 14; limit <= 20; limit += 0.5) {
            if (rightWithThinBeaks(penguins, rule, limit) > rightWithThinBeaks(penguins, rule, best)) {
                best = limit;
            }
        }
        return best;
    }

    /** Extra challenge: how many are right if you copy the species of the known penguin that looks most like it? */
    static int rightNeighbors(List<Penguin> known, List<Penguin> penguins, List<ToDoubleFunction<Penguin>> numbers) {
        int right = 0;
        for (Penguin penguin : penguins) {
            if (nearest(known, penguin, numbers).species() == penguin.species()) {
                right++;
            }
        }
        return right;
    }

    static Penguin nearest(List<Penguin> known, Penguin penguin, List<ToDoubleFunction<Penguin>> numbers) {
        Penguin nearest = known.getFirst();
        for (Penguin other : known) {
            if (distance(other, penguin, numbers) < distance(nearest, penguin, numbers)) {
                nearest = other;
            }
        }
        return nearest;
    }

    private static double distance(Penguin one, Penguin other, List<ToDoubleFunction<Penguin>> numbers) {
        double sum = 0;
        for (ToDoubleFunction<Penguin> number : numbers) {
            sum += Math.pow(number.applyAsDouble(one) - number.applyAsDouble(other), 2);
        }
        return Math.sqrt(sum);
    }

    /** Extra challenge: the same four numbers, but each one from 0 for the smallest penguin to 1 for the largest. */
    static List<ToDoubleFunction<Penguin>> fair(List<Penguin> known) {
        List<Function<Penguin, Double>> all = List.of(WhichPenguin::beak, WhichPenguin::thickness, WhichPenguin::flipper,
                WhichPenguin::grams);
        List<ToDoubleFunction<Penguin>> fair = new ArrayList<>();
        for (Function<Penguin, Double> number : all) {
            double least = known.stream().mapToDouble(number::apply).min().orElseThrow();
            double most = known.stream().mapToDouble(number::apply).max().orElseThrow();
            fair.add(penguin -> (number.apply(penguin) - least) / (most - least));
        }
        return fair;
    }
}
