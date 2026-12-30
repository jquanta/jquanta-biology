package jquanta.biology.exercises.level3;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.ToDoubleFunction;

/**
 * Solution of the exercise in docs/the_peppered_moth.
 */
public class PepperedMoth {

    enum Color { DARK, LIGHT }

    /** A gene for the color. Every moth has two: one from its mother, and one from its father. */
    enum Gene { DARK, LIGHT }

    record Moth(Gene fromMother, Gene fromFather) {

        /** One dark gene is enough to make a moth dark. */
        Color color() {
            return fromMother == Gene.DARK || fromFather == Gene.DARK ? Color.DARK : Color.LIGHT;
        }

        /** A child gets one of the two genes, by chance. */
        Gene pass(Random random) {
            return random.nextBoolean() ? fromMother : fromFather;
        }
    }

    /** How likely it is that a moth lives long enough to have children. Only the difference matters. */
    record Survival(double dark, double light) {

        double of(Color color) {
            return switch (color) {
                case DARK -> dark;
                case LIGHT -> light;
            };
        }
    }

    static final int MOTHS = 20_000;

    public static void main(String[] args) {
        Random random = new Random();

        // Step 1
        double light = 1 - 963.0 / 4522;
        double dark = 1 - 100.0 / 342;
        System.out.printf("Survived: light %.0f%%, dark %.0f%%, so dark %.2f times as often%n",
                100 * light, 100 * dark, dark / light);

        // Step 2
        List<Moth> start = population(0.01, MOTHS, random);
        Survival nobodyIsEaten = new Survival(1, 1);
        System.out.printf("Nobody is eaten: from 1%% to %.1f%% dark in 50 years%n",
                100 * share(Color.DARK, after(50, start, nobodyIsEaten, random)));

        // Step 3
        double lightSurvival = lightSurvivalInManchester(0.99, random);
        System.out.printf("Manchester: light moths survive %.2f times as often, so dark ones %.2f times%n",
                lightSurvival, 1 / lightSurvival);

        SimpleChart chart = new SimpleChart("Dark moths in Manchester");
        chart.setXAxis("Years since 1848");
        chart.setYAxis("Dark moths (%)");
        List<Moth> moths = start;
        for (int year = 1848; year <= 1898; year++) {
            chart.addPoint("Simulated", year - 1848, 100 * share(Color.DARK, moths));
            if ((year - 1848) % 10 == 0 || year == 1895) {
                System.out.printf("%d: %.0f%% dark%n", year, 100 * share(Color.DARK, moths));
            }
            moths = nextGeneration(moths, new Survival(1, lightSurvival), random);
        }
        chart.show();

        double withFewer = lightSurvivalInManchester(0.95, random);
        System.out.printf("If it was 95%% in the end: %.2f, so dark ones %.2f times%n", withFewer, 1 / withFewer);

        // Step 4
        double darkSurvival = darkSurvivalNearCambridge(random);
        System.out.printf("Cambridge: dark moths survive %.2f times as often%n", darkSurvival);
        for (int days = 1; days <= 6; days++) {
            System.out.printf("%d days: %.2f%n", days, Math.pow(dark / light, days));
        }

        // Step 5
        moths = population(0.99, MOTHS, random);
        System.out.printf("With 99%% dark moths, %.0f%% of the genes are light%n", 100 * shareOfLightGenes(moths));
        int years = 0;
        while (share(Color.DARK, moths) > 0.05) {
            moths = nextGeneration(moths, new Survival(darkSurvival, 1), random);
            years++;
        }
        System.out.println("Clean air: less than 5% dark after " + years + " years");

        // Extra challenge: a small island
        for (int run = 1; run <= 10; run++) {
            System.out.printf("Island %d: %.0f%% dark after 50 years%n",
                    run, 100 * share(Color.DARK, after(50, population(0.1, 20, random), nobodyIsEaten, random)));
        }

        // Extra challenge: the other way around
        System.out.println("If a moth needs two dark genes: " + yearsWithTwoDarkGenes(0.7, random) + " years");

        // Extra challenge: two cities
        for (double moving : new double[] {0, 0.05}) {
            List<List<Moth>> cities = twoCities(moving, 200, random);
            System.out.printf("%.0f%% moves: %.0f%% dark in the black city, and %.0f%% in the clean one%n", 100 * moving,
                    100 * share(Color.DARK, cities.get(0)), 100 * share(Color.DARK, cities.get(1)));
        }
    }

    static boolean hasTwoDarkGenes(Moth moth) {
        return moth.fromMother() == Gene.DARK && moth.fromFather() == Gene.DARK;
    }

    /** From 1% to 99% dark moths, if a moth needs two dark genes to be dark. A tenth of the genes is dark at the start. */
    static int yearsWithTwoDarkGenes(double lightSurvival, Random random) {
        List<Moth> moths = new ArrayList<>();
        for (int i = 0; i < MOTHS; i++) {
            moths.add(new Moth(randomGene(0.9, random), randomGene(0.9, random)));
        }
        int years = 0;
        while (moths.stream().filter(PepperedMoth::hasTwoDarkGenes).count() < 0.99 * MOTHS) {
            moths = nextGeneration(moths, moth -> hasTwoDarkGenes(moth) ? 1 : lightSurvival, random);
            years++;
        }
        return years;
    }

    /** A city with black trees and one with clean trees. Every year, a part of the moths moves to the other city. */
    static List<List<Moth>> twoCities(double moving, int years, Random random) {
        List<Moth> black = population(0.5, MOTHS, random);
        List<Moth> clean = population(0.5, MOTHS, random);
        int movers = (int) Math.round(moving * MOTHS);
        for (int year = 0; year < years; year++) {
            // The children are in a random order, so the first ones are as good as any
            for (int i = 0; i < movers; i++) {
                black.set(i, clean.set(i, black.get(i)));
            }
            black = nextGeneration(black, new Survival(1, 0.7), random);
            clean = nextGeneration(clean, new Survival(0.65, 1), random);
        }
        return List.of(black, clean);
    }

    /** A population with this share of dark moths, after generations of mating by chance. */
    static List<Moth> population(double darkMoths, int size, Random random) {
        // A light moth needs two light genes. So the share of light moths is the share of light genes, squared
        double lightGenes = Math.sqrt(1 - darkMoths);
        List<Moth> moths = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            moths.add(new Moth(randomGene(lightGenes, random), randomGene(lightGenes, random)));
        }
        return moths;
    }

    private static Gene randomGene(double lightGenes, Random random) {
        return random.nextDouble() < lightGenes ? Gene.LIGHT : Gene.DARK;
    }

    /** Birds eat some of the moths. The others are the parents of the next generation, which is just as large. */
    static List<Moth> nextGeneration(List<Moth> moths, Survival survival, Random random) {
        return nextGeneration(moths, moth -> survival.of(moth.color()), random);
    }

    /** The same, but the chance to survive can depend on anything of the moth. */
    static List<Moth> nextGeneration(List<Moth> moths, ToDoubleFunction<Moth> survival, Random random) {
        List<Moth> parents = new ArrayList<>();
        for (Moth moth : moths) {
            if (random.nextDouble() < survival.applyAsDouble(moth)) {
                parents.add(moth);
            }
        }
        if (parents.isEmpty()) {
            throw new IllegalStateException("No moth survived");
        }
        List<Moth> children = new ArrayList<>();
        for (int i = 0; i < moths.size(); i++) {
            Moth mother = parents.get(random.nextInt(parents.size()));
            Moth father = parents.get(random.nextInt(parents.size()));
            children.add(new Moth(mother.pass(random), father.pass(random)));
        }
        return children;
    }

    static List<Moth> after(int generations, List<Moth> moths, Survival survival, Random random) {
        for (int i = 0; i < generations; i++) {
            moths = nextGeneration(moths, survival, random);
        }
        return moths;
    }

    static double share(Color color, List<Moth> moths) {
        return (double) moths.stream().filter(moth -> moth.color() == color).count() / moths.size();
    }

    static double shareOfLightGenes(List<Moth> moths) {
        int light = 0;
        for (Moth moth : moths) {
            light += moth.fromMother() == Gene.LIGHT ? 1 : 0;
            light += moth.fromFather() == Gene.LIGHT ? 1 : 0;
        }
        return light / (2.0 * moths.size());
    }

    /** From 1% dark moths to this share in 50 generations: lower the survival of light moths until it fits. */
    static double lightSurvivalInManchester(double goal, Random random) {
        List<Moth> start = population(0.01, MOTHS, random);
        double survival = 1;
        while (share(Color.DARK, after(50, start, new Survival(1, survival), random)) < goal) {
            survival -= 0.01;
        }
        return survival;
    }

    /** From 12% dark moths in 2001 to 1% in 2007: lower the survival of dark moths until it fits. */
    static double darkSurvivalNearCambridge(Random random) {
        List<Moth> start = population(0.12, MOTHS, random);
        double survival = 1;
        while (share(Color.DARK, after(6, start, new Survival(survival, 1), random)) > 0.01) {
            survival -= 0.01;
        }
        return survival;
    }
}
