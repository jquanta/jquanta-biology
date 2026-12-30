package jquanta.biology.exercises.level3;

import jquanta.common.charts.SimpleChart;
import java.util.List;
import java.util.function.ToDoubleFunction;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/from_shrew_to_whale.
 */
public class ShrewToWhale {

    /** An animal: its mass, its power at rest, its heartbeats per minute at rest, and the longest life that we know of. */
    record Animal(String name, Mass mass, Power atRest, double beatsPerMinute, Duration longestLife) {

        /** Uses grams, watts and years. */
        static Animal of(String name, double grams, double watts, double beatsPerMinute, double years) {
            return new Animal(name, new Mass(grams, Mass.Unit.g), new Power(watts, Power.Unit.W), beatsPerMinute, YEAR.scaleBy(years));
        }

        double wattsPerKilogram() {
            return atRest.getInUnit(Power.Unit.W) / mass.getInUnit(Mass.Unit.kg);
        }

        double heartbeats() {
            return beatsPerMinute * longestLife.getInUnit(Duration.Unit.min);
        }
    }

    /** The straight line y = slope * x + start through points on a log scale. */
    record Line(double slope, double start) {

        double at(double x) {
            return slope * x + start;
        }
    }

    static final Duration YEAR = new Duration(365, Duration.Unit.day);

    static final Animal SHREW = Animal.of("Shrew", 8.4, 0.348, 684, 3.2);
    static final Animal MOUSE = Animal.of("Mouse", 18, 0.271, 600, 4);
    static final Animal RAT = Animal.of("Rat", 206.9, 1.404, 325, 3.8);
    static final Animal RABBIT = Animal.of("Rabbit", 2167.9, 7.395, 265, 13);
    static final Animal HUMAN = Animal.of("Human", 70_000, 82.78, 70, 122.5);
    static final Animal COW = Animal.of("Cow", 347_000, 306.77, 66, 20);
    static final Animal ELEPHANT = Animal.of("Elephant", 3_672_000, 2336.5, 30, 79.6);
    static final List<Animal> ANIMALS = List.of(SHREW, MOUSE, RAT, RABBIT, HUMAN, COW, ELEPHANT);

    // Nobody can measure the power of a blue whale at rest
    static final Mass BLUE_WHALE = new Mass(70, Mass.Unit.t);
    static final double WHALE_BEATS_PER_MINUTE = 15;
    static final Duration WHALE_LIFE = YEAR.scaleBy(110);

    static final Energy ENERGY_PER_GRAM_OF_SUGAR = new Energy(15.6, Energy.Unit.kJ);

    public static void main(String[] args) {
        // Step 1
        for (Animal animal : ANIMALS) {
            System.out.printf("%s: %.2f W for each kilogram%n", animal.name(), animal.wattsPerKilogram());
        }

        // Step 2
        for (double exponent : new double[] {1, 2.0 / 3, 3.0 / 4}) {
            System.out.printf("Elephant, with exponent %.2f: %s%n", 
                    exponent, scaleUp(MOUSE, ELEPHANT.mass(), exponent).format(Power.Unit.W));
        }

        // Step 3
        Line power = fit(ANIMALS, animal -> animal.atRest().getInUnit(Power.Unit.W));
        System.out.printf("The slope is %.2f%n", power.slope());
        for (Animal left : List.of(SHREW, ELEPHANT)) {
            Line others = fit(without(left), animal -> animal.atRest().getInUnit(Power.Unit.W));
            System.out.printf("Without the %s: %.2f%n", left.name().toLowerCase(), others.slope());
        }
        SimpleChart chart = new SimpleChart("Power at rest, from shrew to elephant");
        chart.setXAxis("Mass (powers of ten, in kg)");
        chart.setYAxis("Power at rest (powers of ten, in W)");
        for (Animal animal : ANIMALS) {
            chart.addPoint(animal.name(), logMass(animal.mass()), Math.log10(animal.atRest().getInUnit(Power.Unit.W)));
        }
        chart.addPoint("Your line", -2.5, power.at(-2.5));
        chart.addPoint("Your line", 5, power.at(5));
        chart.show();
        Power whale = predict(power, BLUE_WHALE);
        System.out.println("Blue whale: " + whale.format(Power.Unit.kW));
        System.out.printf("With exponent 2/3: %s, with 3/4: %s%n",
                scaleUp(ELEPHANT, BLUE_WHALE, 2.0 / 3).format(Power.Unit.kW),
                scaleUp(ELEPHANT, BLUE_WHALE, 0.75).format(Power.Unit.kW));

        // Step 4
        Line heart = fit(ANIMALS, Animal::beatsPerMinute);
        Line life = fit(ANIMALS, animal -> animal.longestLife().divide(YEAR).si);
        System.out.printf("Slope of the heart rate: %.2f, and of the longest life: %.2f%n", heart.slope(), life.slope());
        System.out.printf("Heart of a blue whale: %.0f per minute%n", Math.pow(10, heart.at(logMass(BLUE_WHALE))));

        // Step 5
        SimpleChart beats = new SimpleChart("Heartbeats in the longest life");
        beats.setXAxis("Mass (powers of ten, in kg)");
        beats.setYAxis("Heartbeats (billions)");
        for (Animal animal : ANIMALS) {
            System.out.printf("%s: %.2f billion heartbeats%n", animal.name(), animal.heartbeats() / 1e9);
            beats.addPoint(animal.name(), logMass(animal.mass()), animal.heartbeats() / 1e9);
        }
        double whaleBeats = WHALE_BEATS_PER_MINUTE * WHALE_LIFE.getInUnit(Duration.Unit.min);
        System.out.printf("Blue whale: %.2f billion heartbeats%n", whaleBeats / 1e9);
        beats.addPoint("Blue whale", logMass(BLUE_WHALE), whaleBeats / 1e9);
        beats.show();

        // Extra challenge: how much sugar a day, as a part of your mass
        for (Animal animal : ANIMALS) {
            System.out.printf("%s: %.1f g of sugar a day, %.2f%% of its mass%n",
                    animal.name(), sugar(animal).getInUnit(Mass.Unit.g), sugarPercent(animal));
        }

        // Extra challenge: a giant mouse
        Power giant = scaleUp(MOUSE, ELEPHANT.mass(), 1);
        System.out.printf("A giant mouse: %s on %s, so %.0f W for each square meter%n", giant.format(Power.Unit.kW),
                skin(ELEPHANT.mass()).format(Area.Unit.m2), perSquareMeter(giant, ELEPHANT.mass()));
        for (Animal animal : List.of(ELEPHANT, MOUSE)) {
            System.out.printf("A real %s: %.0f W for each square meter%n",
                    animal.name().toLowerCase(), perSquareMeter(animal.atRest(), animal.mass()));
        }

        // Extra challenge: how sure is your slope?
        for (Animal left : ANIMALS) {
            Line others = fit(without(left), animal -> animal.atRest().getInUnit(Power.Unit.W));
            System.out.printf("Without the %s: %.2f%n", left.name().toLowerCase(), others.slope());
        }
    }

    /** The skin of an animal with this mass, as if it were a ball with the density of water. */
    static Area skin(Mass mass) {
        double cubicMeters = mass.getInUnit(Mass.Unit.kg) / 1000;
        double radius = Math.cbrt(3 * cubicMeters / (4 * Math.PI));
        return new Area(4 * Math.PI * radius * radius, Area.Unit.m2);
    }

    static double perSquareMeter(Power power, Mass mass) {
        return power.getInUnit(Power.Unit.W) / skin(mass).getInUnit(Area.Unit.m2);
    }

    /** How much sugar the animal burns at rest in one day. */
    static Mass sugar(Animal animal) {
        Energy day = animal.atRest().multiply(new Duration(1, Duration.Unit.day));
        return new Mass(day.divide(ENERGY_PER_GRAM_OF_SUGAR).si, Mass.Unit.g);
    }

    /** The power that an animal of another mass would have, if power grows with mass to this exponent. */
    static Power scaleUp(Animal animal, Mass mass, double exponent) {
        return animal.atRest().scaleBy(Math.pow(mass.divide(animal.mass()).si, exponent));
    }

    /** The power of ten of a mass in kilograms: 0 is 1 kg, 1 is 10 kg, 2 is 100 kg. */
    static double logMass(Mass mass) {
        return Math.log10(mass.getInUnit(Mass.Unit.kg));
    }

    /** The straight line with the smallest squares, through the log of the mass and the log of this value. */
    static Line fit(List<Animal> animals, ToDoubleFunction<Animal> value) {
        double meanX = animals.stream().mapToDouble(animal -> logMass(animal.mass())).average().orElseThrow();
        double meanY = animals.stream().mapToDouble(animal -> Math.log10(value.applyAsDouble(animal))).average().orElseThrow();
        double together = 0;
        double squares = 0;
        for (Animal animal : animals) {
            double x = logMass(animal.mass()) - meanX;
            together += x * (Math.log10(value.applyAsDouble(animal)) - meanY);
            squares += x * x;
        }
        double slope = together / squares;
        return new Line(slope, meanY - slope * meanX);
    }

    /** All animals except this one. */
    static List<Animal> without(Animal left) {
        return ANIMALS.stream().filter(animal -> animal != left).toList();
    }

    /** The power at rest of an animal with this mass, if it is on the line. */
    static Power predict(Line line, Mass mass) {
        return new Power(Math.pow(10, line.at(logMass(mass))), Power.Unit.W);
    }

    /** How much sugar the animal burns at rest in one day, as a percentage of its own mass. */
    static double sugarPercent(Animal animal) {
        return 100 * sugar(animal).divide(animal.mass()).si;
    }
}
