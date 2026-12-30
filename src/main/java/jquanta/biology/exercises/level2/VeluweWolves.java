package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.List;
import org.djunits.quantity.*;
import org.djunits.unit.system.UnitSystem;

/**
 * Solution of the exercise in docs/wolves_of_the_veluwe.
 */
public class VeluweWolves {

    /** DJUnits only knows animals per square meter, so we make our own unit: animals per square kilometer. */
    static final ArealObjectDensity.Unit PER_KM2 = (ArealObjectDensity.Unit) ArealObjectDensity.Unit.per_m2
            .deriveUnit("/km2", "per square kilometer", 1e-6, UnitSystem.SI_DERIVED);

    static final Area VELUWE = km2(1100);
    static final Duration DAY = new Duration(1, Duration.Unit.day);
    static final Duration YEAR = new Duration(365, Duration.Unit.day);

    // The spring count of 2025, and the roe deer per km² (2.24 per 100 hectares)
    static final double RED_DEER = 1822;
    static final double WILD_BOAR = 2412;
    static final ArealObjectDensity ROE_DEER = perKm2(2.24);

    // How many new animals each year, as a percentage of the spring count
    static final double RED_DEER_GROWTH = 30;
    static final double WILD_BOAR_GROWTH = 130;
    static final double ROE_DEER_GROWTH = 35;

    /** What a wolf eats: 5.58 kg a day. A Mass divided by a Duration is a FlowMass. */
    static final FlowMass FOOD = kg(5.58).divide(DAY);
    /** How many animals a wolf kills: 0.116 a day. A number divided by a Duration is a Frequency. */
    static final Frequency KILLS = Dimensionless.ofSi(0.116).divide(DAY);

    static final int PACK = 5;
    static final Area TERRITORY = km2(200);
    static final int REAL_PACKS = 7;

    public static void main(String[] args) {
        // Step 1
        ArealObjectDensity redDeer = density(RED_DEER, VELUWE);
        ArealObjectDensity wildBoar = density(WILD_BOAR, VELUWE);
        double roeDeer = animals(ROE_DEER, VELUWE);
        ArealObjectDensity prey = redDeer.add(wildBoar).add(ROE_DEER);
        System.out.println("Red deer: " + show(redDeer) + ", wild boar: " + show(wildBoar) + ", roe deer: " + count(roeDeer));
        System.out.println("All prey: " + show(prey) + ", " + count(animals(prey, VELUWE))
                + " animals, one in every " + prey.reciprocal().format(Area.Unit.ha));

        // Step 2
        System.out.println("A wolf eats " + eaten(1).format(Mass.Unit.kg) + " a year, a pack " + eaten(PACK).format(Mass.Unit.t));
        System.out.println("A pack kills " + count(kills(PACK)) + " animals a year, of " + perKill().format(Mass.Unit.kg));

        // Step 3
        double newAnimals = newAnimals(RED_DEER_GROWTH, WILD_BOAR_GROWTH, ROE_DEER_GROWTH);
        System.out.println("New animals: " + count(increase(RED_DEER, RED_DEER_GROWTH)) + " red deer, "
                + count(increase(WILD_BOAR, WILD_BOAR_GROWTH)) + " wild boar, " + count(increase(roeDeer, ROE_DEER_GROWTH))
                + " roe deer, together " + count(newAnimals) + ", or " + show(density(newAnimals, VELUWE)));
        System.out.printf("That feeds %.1f packs, or %.0f wolves%n", packsFed(newAnimals, PACK), packsFed(newAnimals, PACK) * PACK);

        // Step 4
        double start = animals(prey, VELUWE);
        double growth = 100 * newAnimals / start;
        System.out.printf("All prey together grows by %.1f%% a year%n", growth);
        SimpleChart chart = new SimpleChart("How long does the prey last?");
        chart.setXAxis("Year");
        chart.setYAxis("Red deer, wild boar and roe deer");
        for (int packs : new int[] {21, 22, 25}) {
            List<Double> years = preyOverYears(start, growth, packs, PACK, 8);
            for (int year = 0; year < years.size(); year++) {
                chart.addPoint(packs + " packs", year, years.get(year));
            }
            System.out.println(packs + " packs: " + years.stream().map(VeluweWolves::count).toList());
        }
        chart.show();

        // Step 5
        System.out.println("Territories of " + TERRITORY.format(Area.Unit.km2) + ": " + show(TERRITORY.reciprocal())
                + ", so " + territories(TERRITORY, VELUWE) + " fit");
        System.out.println("From " + territories(km2(400), VELUWE) + " to " + territories(km2(80), VELUWE) + " packs");
        System.out.println(REAL_PACKS + " real packs: " + areaPerPack(REAL_PACKS, VELUWE).format(Area.Unit.km2) + " each");

        // Step 6
        double eaten = kills(REAL_PACKS * PACK);
        System.out.printf("%d packs eat %s animals, %.0f%% of the new ones%n",
                REAL_PACKS, count(eaten), 100 * eaten / newAnimals);
        ArealObjectDensity wolves = density(REAL_PACKS * PACK, VELUWE);
        System.out.println("Wolves: " + wolves.format(PER_KM2) + ", prey per wolf: " + count(prey.divide(wolves).si));

        // Extra challenges: a year without acorns, a year with many of them, and big packs
        double noAcorns = newAnimals(RED_DEER_GROWTH, 0, ROE_DEER_GROWTH);
        System.out.printf("No acorns: %s new animals, %.1f packs. The real packs eat %.0f%% of them%n",
                count(noAcorns), packsFed(noAcorns, PACK), 100 * eaten / noAcorns);
        System.out.printf("Many acorns: %.1f packs%n", packsFed(newAnimals(RED_DEER_GROWTH, 200, ROE_DEER_GROWTH), PACK));
        System.out.printf("Packs of 13: %.1f packs, and 7 of them eat %.0f%% of the new animals%n",
                packsFed(newAnimals, 13), 100 * kills(REAL_PACKS * 13) / newAnimals);

        // Extra challenge: three herds
        for (Herd herd : HERDS) {
            System.out.println(herd.name + " with 25 packs: "
                    + herd.overYears(25, 8).stream().map(VeluweWolves::count).toList());
            System.out.printf("The %s can feed %.1f packs%n", herd.name, herd.packsFed());
        }

        // Extra challenge: more than a hundred wolves
        System.out.printf("100 wolves eat %s animals, %.0f%% of the new ones%n", count(kills(100)), 100 * kills(100) / newAnimals);

        // Extra challenge: the real wolves in a chart
        SimpleChart real = new SimpleChart("Wolves in the Netherlands");
        real.setXAxis("Year");
        real.setYAxis("Number in that year");
        for (int i = 0; i < WOLVES.length; i++) {
            real.addPoint("Wolves found by DNA", 2015 + i, WOLVES[i]);
            real.addPoint("Attacks on farm animals", 2015 + i, ATTACKS[i]);
        }
        real.show();
        System.out.printf("From 2021 to 2025, the wolves grew by %.0f%% a year, and the attacks by %.0f%%%n",
                growthPerYear(WOLVES[6], WOLVES[10], 4), growthPerYear(ATTACKS[6], ATTACKS[10], 4));
    }

    /** One kind of prey, with its own growth, and its share of what the wolves eat. Both in percent. */
    record Herd(String name, double animals, double growth, double share) {

        List<Double> overYears(int packs, int years) {
            return preyOverYears(animals, growth, kills(packs * PACK) * share / 100, years);
        }

        /** How many packs can take their share, without eating the herd itself. */
        double packsFed() {
            return increase(animals, growth) / (kills(PACK) * share / 100);
        }
    }

    static final List<Herd> HERDS = List.of(
            new Herd("wild boar", WILD_BOAR, WILD_BOAR_GROWTH, 60),
            new Herd("red deer", RED_DEER, RED_DEER_GROWTH, 18),
            new Herd("roe deer", animals(ROE_DEER, VELUWE), ROE_DEER_GROWTH, 16));

    // The table of BIJ12, from 2015 to 2025
    static final int[] WOLVES = {1, 1, 3, 9, 8, 13, 23, 45, 73, 101, 131};
    static final int[] ATTACKS = {4, 0, 9, 44, 25, 96, 117, 312, 427, 804, 1114};

    /** By how many percent it grew every year, if that was the same percentage each year. */
    static double growthPerYear(double first, double last, int years) {
        return 100 * (Math.pow(last / first, 1.0 / years) - 1);
    }

    /** How many animals live on one square kilometer, if this many live on this area. */
    static ArealObjectDensity density(double animals, Area area) {
        // One animal on the whole area is 1 / area. This many animals is that many times as much.
        return area.reciprocal().scaleBy(animals);
    }

    /** How many animals live on this area. An ArealObjectDensity times an Area is just a number. */
    static double animals(ArealObjectDensity density, Area area) {
        return density.multiply(area).si;
    }

    /** How much meat this many wolves eat in a year. */
    static Mass eaten(int wolves) {
        return FOOD.multiply(YEAR).scaleBy(wolves);
    }

    /** How many animals this many wolves kill in a year. */
    static double kills(int wolves) {
        return KILLS.multiply(YEAR).si * wolves;
    }

    /** How much meat a wolf gets from one kill. */
    static Mass perKill() {
        return FOOD.divide(KILLS);
    }

    /** How many young animals are born to this many animals in a year, and live. */
    static double increase(double animals, double growthPercent) {
        return animals * growthPercent / 100;
    }

    /** All new red deer, wild boar and roe deer of a year, with these growth percentages. */
    static double newAnimals(double redDeerGrowth, double wildBoarGrowth, double roeDeerGrowth) {
        return increase(RED_DEER, redDeerGrowth) + increase(WILD_BOAR, wildBoarGrowth)
                + increase(animals(ROE_DEER, VELUWE), roeDeerGrowth);
    }

    /** How many packs of this size can live on this many new animals a year, without eating the herd itself. */
    static double packsFed(double newAnimals, int packSize) {
        return newAnimals / kills(packSize);
    }

    /** The number of prey animals at the start of every year: new animals are born, and the wolves eat. */
    static List<Double> preyOverYears(double start, double growthPercent, int packs, int packSize, int years) {
        return preyOverYears(start, growthPercent, kills(packs * packSize), years);
    }

    static List<Double> preyOverYears(double start, double growthPercent, double eatenPerYear, int years) {
        List<Double> prey = new ArrayList<>();
        prey.add(start);
        double now = start;
        for (int year = 1; year <= years && now > 0; year++) {
            now = Math.max(0, now + increase(now, growthPercent) - eatenPerYear);
            prey.add(now);
        }
        return prey;
    }

    /** How many whole territories of this size fit on the area. */
    static int territories(Area territory, Area area) {
        // One territory per territory size is a density of packs
        return (int) Math.floor(animals(territory.reciprocal(), area));
    }

    /** How much space every pack has, if this many packs share the area. */
    static Area areaPerPack(int packs, Area area) {
        return density(packs, area).reciprocal();
    }

    static Area km2(double value) {
        return new Area(value, Area.Unit.km2);
    }

    static Mass kg(double value) {
        return new Mass(value, Mass.Unit.kg);
    }

    static ArealObjectDensity perKm2(double value) {
        return new ArealObjectDensity(value, PER_KM2);
    }

    private static String show(ArealObjectDensity density) {
        return density.format(PER_KM2);
    }

    private static String count(double animals) {
        return String.format("%,.0f", animals);
    }
}
