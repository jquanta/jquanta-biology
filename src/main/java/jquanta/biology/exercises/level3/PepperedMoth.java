package jquanta.biology.exercises.level3;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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
        System.out.printf("Survived: light %.0f%%, dark %.0f%%, so dark %.2f times as often%n", 100 * light, 100 * dark, dark / light);

        // Step 2
        List<Moth> start = population(0.01, MOTHS, random);
        Survival nobodyIsEaten = new Survival(1, 1);
        System.out.printf("Nobody is eaten: from 1%% to %.1f%% dark in 50 years%n",
                100 * share(Color.DARK, after(50, start, nobodyIsEaten, random)));

        // Step 3
        double lightSurvival = lightSurvivalInManchester(0.99, random);
        System.out.printf("Manchester: light moths survive %.2f times as often, so dark ones %.2f times%n", lightSurvival, 1 / lightSurvival);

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
        List<Moth> parents = new ArrayList<>();
        for (Moth moth : moths) {
            if (random.nextDouble() < survival.of(moth.color())) {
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
