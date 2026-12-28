package jquanta.biology.exercises.level3;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Solution of the exercise in docs/bacteria_that_beat_a_drug.
 */
public class ResistantBacteria {

    /** An antibiotic, with the chance that a bacterium becomes resistant to it when it divides. */
    enum Drug {
        STREPTOMYCIN(2.95e-8), ISONIAZID(2.56e-8), RIFAMPICIN(2.25e-10);

        final double chance;

        Drug(double chance) {
            this.chance = chance;
        }
    }

    /** The bacteria in one patient, for one drug. */
    record Infection(double sensitive, double resistant) {

        double total() {
            return sensitive + resistant;
        }

        /** Every bacterium divides. Some of the sensitive ones get a resistant child. */
        Infection divide(Drug drug, Random random) {
            long mutations = poisson(sensitive * drug.chance, random);
            return new Infection(2 * sensitive - mutations, 2 * resistant + mutations);
        }

        /** One day with the drug: half of the sensitive bacteria are left, and the resistant ones divide. */
        Infection dayWithDrug() {
            return new Infection(sensitive / 2, 2 * resistant);
        }
    }

    /** From 1 to 134 million bacteria. */
    static final int DIVISIONS = 27;
    static final double FULL = Math.pow(2, DIVISIONS);

    public static void main(String[] args) {
        Random random = new Random();

        // Step 1
        for (int patient = 1; patient <= 10; patient++) {
            System.out.printf("Patient %d: %.0f resistant bacteria%n", patient, grow(DIVISIONS, Drug.STREPTOMYCIN, random).resistant());
        }

        // Step 2
        SimpleChart chart = new SimpleChart("One drug against 134 million bacteria");
        chart.setXAxis("Time with the drug (days)");
        chart.setYAxis("Bacteria (powers of ten)");
        Infection start = new Infection(FULL - 10, 10);
        List<Infection> days = treat(start);
        for (int day = 0; day < days.size(); day++) {
            Infection now = days.get(day);
            chart.addPoint("All bacteria", day, Math.log10(now.total()));
            if (now.sensitive() >= 1) {
                chart.addPoint("Sensitive", day, Math.log10(now.sensitive()));
            }
            chart.addPoint("Resistant", day, Math.log10(now.resistant()));
        }
        chart.show();
        int best = fewest(days);
        System.out.printf("Fewest on day %d: %.0f. As many as before on day %d%n", best, days.get(best).total(), days.size() - 1);

        // Step 3
        for (int divisions : new int[] {DIVISIONS, DIVISIONS - 1}) {
            for (Drug drug : Drug.values()) {
                System.out.printf("%.0f million bacteria, %s: %.1f%% of the patients have a resistant one%n",
                        Math.pow(2, divisions) / 1e6, drug, 100 * shareWithResistance(divisions, drug, 100_000, random));
            }
        }

        // Step 4
        double quick = FULL * Drug.STREPTOMYCIN.chance * Drug.ISONIAZID.chance;
        double together = chanceOfDoubleResistance(Drug.STREPTOMYCIN, Drug.ISONIAZID);
        System.out.printf("Two drugs together, quick estimate: 1 in %.0f. One mutation after the other: 1 in %.0f%n", 1 / quick, 1 / together);
        double afterEachOther = chanceOfResistance(Drug.STREPTOMYCIN) * chanceOfResistance(Drug.ISONIAZID);
        System.out.printf("One drug after the other: %.0f%% of the patients%n", 100 * afterEachOther);

        // Step 5
        double left = FULL / Math.pow(2, 14);
        System.out.printf("After 14 days: %.0f left. Fewer than 1 after %d days%n", left, daysUntilGone());
    }

    /** From one bacterium that is not resistant to a full lung. */
    static Infection grow(int divisions, Drug drug, Random random) {
        Infection infection = new Infection(1, 0);
        for (int i = 0; i < divisions; i++) {
            infection = infection.divide(drug, random);
        }
        return infection;
    }

    /** Every day with the drug, until there are as many bacteria as at the start. */
    static List<Infection> treat(Infection start) {
        List<Infection> days = new ArrayList<>(List.of(start));
        Infection now = start.dayWithDrug();
        while (now.total() < start.total()) {
            days.add(now);
            now = now.dayWithDrug();
        }
        days.add(now);
        return days;
    }

    /** The day with the fewest bacteria. */
    static int fewest(List<Infection> days) {
        int best = 0;
        for (int day = 1; day < days.size(); day++) {
            if (days.get(day).total() < days.get(best).total()) {
                best = day;
            }
        }
        return best;
    }

    static double shareWithResistance(int divisions, Drug drug, int patients, Random random) {
        int with = 0;
        for (int i = 0; i < patients; i++) {
            with += grow(divisions, drug, random).resistant() > 0 ? 1 : 0;
        }
        return (double) with / patients;
    }

    /** The same as the simulation, with a formula: the chance that not all divisions go without a mutation. */
    static double chanceOfResistance(Drug drug) {
        return 1 - Math.exp(-(FULL - 1) * drug.chance);
    }

    /** The chance that a patient has a bacterium that is resistant to both, before the drugs start. */
    static double chanceOfDoubleResistance(Drug one, Drug two) {
        double all = 1;
        double onlyOne = 0;
        double onlyTwo = 0;
        double chance = 0;
        for (int i = 0; i < DIVISIONS; i++) {
            chance += onlyOne * two.chance + onlyTwo * one.chance;
            onlyOne = 2 * onlyOne + all * one.chance;
            onlyTwo = 2 * onlyTwo + all * two.chance;
            all = 2 * all;
        }
        return chance;
    }

    /** How many days it takes until less than one bacterium is left, if none of them is resistant. */
    static int daysUntilGone() {
        double left = FULL;
        int days = 0;
        while (left >= 1) {
            left /= 2;
            days++;
        }
        return days;
    }

    /** How often something rare happens, if this is the average: 0, 1, 2 or more times. */
    static long poisson(double average, Random random) {
        double limit = Math.exp(-average);
        double product = random.nextDouble();
        long times = 0;
        while (product > limit) {
            product *= random.nextDouble();
            times++;
        }
        return times;
    }
}
