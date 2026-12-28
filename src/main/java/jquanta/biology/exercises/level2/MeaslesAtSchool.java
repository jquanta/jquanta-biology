package jquanta.biology.exercises.level2;

import jquanta.common.charts.SimpleChart;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.djunits.quantity.Duration;

/**
 * Solution of the exercise in docs/measles_at_school.
 */
public class MeaslesAtSchool {

    /** What the virus can do with a student. */
    enum State { NOT_IMMUNE, SICK, IMMUNE }

    /** How many others one sick person infects, if the virus meets no extra protection. */
    enum Virus {
        FLU_IN_WINTER(1.28), FLU_OF_1918(1.80), COVID_19_IN_2020(2.4), MEASLES(15);

        final double infects;

        Virus(double infects) {
            this.infects = infects;
        }
    }

    static final double ONE_DOSE = 0.93;
    static final double TWO_DOSES = 0.97;

    static final int STUDENTS = 663;
    static final int CONTACTS = 15;
    static final Duration ROUND = new Duration(2, Duration.Unit.wk);

    public static void main(String[] args) {
        Random random = new Random();

        // Step 1
        SimpleChart chart = new SimpleChart("Measles at a school without vaccinations");
        chart.setXAxis("Time (weeks)");
        chart.setYAxis("Sick students");
        List<Integer> rounds = outbreak(0, random);
        for (int i = 0; i < rounds.size(); i++) {
            chart.addPoint("Sick", ROUND.scaleBy(i).getInUnit(Duration.Unit.wk), rounds.get(i));
        }
        chart.show();
        System.out.println("No vaccinations: " + rounds + ", together " + total(rounds)
                + ", in " + ROUND.scaleBy(rounds.size()).format(Duration.Unit.wk));

        // Step 2
        for (int i = 0; i < 10; i++) {
            System.out.println("629 of 663 immune: " + outbreak(629, random));
        }

        // Step 3
        SimpleChart shares = new SimpleChart("How many students without protection get measles?");
        shares.setXAxis("Immune students (%)");
        shares.setYAxis("Sick, of those who are not immune (%)");
        for (int percent = 0; percent <= 98; percent += 2) {
            double share = 100 * averageShare(percent * STUDENTS / 100, 1000, random);
            shares.addPoint("Average of 1000 outbreaks", percent, share);
            if (percent % 10 == 0 || percent > 90) {
                System.out.printf("%d%% immune: %.0f%% of the others get sick%n", percent, share);
            }
        }
        shares.show();

        // Step 4
        int times = 100_000;
        int eightOrMore = 0;
        int nobodyElse = 0;
        double sum = 0;
        for (int i = 0; i < times; i++) {
            int sick = total(outbreak(629, random));
            sum += sick;
            eightOrMore += sick >= 8 ? 1 : 0;
            nobodyElse += sick == 1 ? 1 : 0;
        }
        System.out.printf("The real school: %.1f on average, only one in %.0f%%, 8 or more in %.0f%%%n",
                sum / times, 100.0 * nobodyElse / times, 100.0 * eightOrMore / times);

        // Step 5
        for (Virus virus : Virus.values()) {
            System.out.printf("%s: more than %.0f%% must be immune%n", virus, 100 * limit(virus.infects));
        }
        for (int contacts : new int[] {12, 15, 18}) {
            System.out.printf("Measles with %d contacts: vaccinate %.1f%% twice, or %.1f%% once%n", contacts,
                    100 * mustBeVaccinated(contacts, TWO_DOSES), 100 * mustBeVaccinated(contacts, ONE_DOSE));
        }
        double immuneChildren = 0.77 * TWO_DOSES + (0.84 - 0.77) * ONE_DOSE;
        System.out.printf("The world in 2025: %.0f%% of the children immune, so one infects %.1f others%n",
                100 * immuneChildren, CONTACTS * (1 - immuneChildren));
    }

    /** Which part must be immune, so that one sick person infects fewer than one other. */
    static double limit(double infects) {
        return 1 - 1 / infects;
    }

    /** Which part must be vaccinated, if the vaccine protects only this part of the people who get it. More than 1 is impossible. */
    static double mustBeVaccinated(double infects, double protects) {
        return limit(infects) / protects;
    }

    /** The number of sick students in every round, until nobody is sick. */
    static List<Integer> outbreak(int immune, Random random) {
        State[] school = new State[STUDENTS];
        Arrays.fill(school, State.NOT_IMMUNE);
        Arrays.fill(school, 0, immune, State.IMMUNE);
        school[STUDENTS - 1] = State.SICK;

        List<Integer> rounds = new ArrayList<>();
        int sick = 1;
        while (sick > 0) {
            rounds.add(sick);
            school = nextRound(school, random);
            sick = count(school, State.SICK);
        }
        return rounds;
    }

    /** Everybody who is sick meets 15 others, and is immune after that. */
    static State[] nextRound(State[] school, Random random) {
        State[] next = school.clone();
        for (int i = 0; i < school.length; i++) {
            if (school[i] == State.SICK) {
                next[i] = State.IMMUNE;
                for (int contact = 0; contact < CONTACTS; contact++) {
                    int other = random.nextInt(school.length);
                    if (school[other] == State.NOT_IMMUNE) {
                        next[other] = State.SICK;
                    }
                }
            }
        }
        return next;
    }

    /** Which part of the students who can get sick does get sick, without the first one. */
    static double averageShare(int immune, int times, Random random) {
        double sum = 0;
        for (int i = 0; i < times; i++) {
            sum += total(outbreak(immune, random)) - 1;
        }
        return sum / times / (STUDENTS - immune - 1);
    }

    static int count(State[] school, State state) {
        return (int) Arrays.stream(school).filter(s -> s == state).count();
    }

    static int total(List<Integer> rounds) {
        return rounds.stream().mapToInt(Integer::intValue).sum();
    }
}
