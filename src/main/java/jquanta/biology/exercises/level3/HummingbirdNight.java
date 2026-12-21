package jquanta.biology.exercises.level3;

import jquanta.common.charts.SimpleChart;
import java.util.function.Predicate;
import org.djunits.quantity.*;

/**
 * Solution of the exercise in docs/the_hummingbird.
 */
public class HummingbirdNight {

    static final Temperature WARM = celsius(37);
    static final Mass BIRD = grams(3);
    static final Mass FAT_AT_SUNSET = grams(0.25);
    static final Duration NIGHT = hours(10);
    static final Power FULL_POWER = new Power(0.5, Power.Unit.W);

    /** Measured: 194 mg of fat for a night of 20 degrees. The bird was 17 degrees warmer than the air. */
    static final Power LOST_PER_DEGREE = energyOf(grams(0.194)).divide(NIGHT).scaleBy(1.0 / 17);

    /** To make 1 gram of body 1 degree warmer, you need about 3.5 joules. */
    static final Energy ENERGY_PER_DEGREE = new Energy(3.5 * BIRD.getInUnit(Mass.Unit.g), Energy.Unit.J);

    private static final Duration STEP = new Duration(10, Duration.Unit.s);

    /** What the bird is doing. */
    enum State { WARM, TORPOR, WARMING_UP }

    /** The bird at one moment. */
    record Bird(State state, Temperature body, Mass fat) {

        boolean isAlive() {
            return fat.si > 0;
        }
    }

    /** How a night ended. The duration in torpor is 0 if the bird stayed warm. */
    record Morning(Bird bird, Temperature coldest, Duration inTorpor, Duration end) {

        boolean survived() {
            return bird.isAlive() && bird.state() == State.WARM;
        }
    }

    public static void main(String[] args) {
        // Step 1
        for (int degrees : new int[] {20, 10}) {
            Power power = heatLost(WARM, celsius(degrees));
            System.out.println("Warm at " + degrees + " degrees: " + power.format(Power.Unit.W) + ", so "
                    + fatFor(power.multiply(hours(1))).format(Mass.Unit.mg) + " of fat per hour");
        }

        // Step 2
        Predicate<Mass> never = fat -> false;
        Predicate<Mass> atSunset = fat -> true;
        print("20 degrees, always warm", night(celsius(20), never, hours(1), null));
        print("10 degrees, always warm", night(celsius(10), never, hours(1), null));

        // Step 3
        SimpleChart chart = new SimpleChart("A hummingbird in a cold night");
        chart.setXAxis("Time after sunset", Duration.Unit.h);
        chart.setYAxis("Body temperature", Temperature.Unit.degC);
        print("10 degrees, torpor at sunset", night(celsius(10), atSunset, hours(1), chart));
        chart.show();

        // Step 4
        System.out.println("Wake up at least " + latestAlarm(celsius(10)).format(Duration.Unit.min) + " before sunrise");

        // Step 5
        Mass lowest = lowestLimit(celsius(10));
        System.out.println("Lowest limit: " + lowest.format(Mass.Unit.mg));
        for (int degrees : new int[] {20, 10, 5}) {
            print(degrees + " degrees, the rule of real birds", night(celsius(degrees), belowLimit(BIRD.scaleBy(0.05)), hours(1), null));
        }

        // Extra challenge: you
        Energy you = new Energy(3.5 * 60_000 * 27, Energy.Unit.J);
        System.out.println("Warming you up: " + fatFor(you).format(Mass.Unit.g) + " of fat, at 1000 W "
                + you.divide(new Power(1000, Power.Unit.W)).format(Duration.Unit.h));
    }

    /** The heat that leaks away. Twice as much difference in temperature is twice as much heat. */
    static Power heatLost(Temperature body, Temperature air) {
        return LOST_PER_DEGREE.scaleBy(body.subtract(air).si);
    }

    static Energy energyOf(Mass fat) {
        return new Energy(37, Energy.Unit.kJ).scaleBy(fat.getInUnit(Mass.Unit.g));
    }

    static Mass fatFor(Energy energy) {
        return grams(1).scaleBy(energy.divide(energyOf(grams(1))).si);
    }

    /** The heat that the bird makes. In torpor, it makes only 5% of what it needs to stay warm. */
    static Power heatMade(State state, Temperature air) {
        return switch (state) {
            case WARM -> heatLost(WARM, air);
            case TORPOR -> heatLost(WARM, air).scaleBy(0.05);
            case WARMING_UP -> FULL_POWER;
        };
    }

    /** One small step in time: the bird burns fat, and gets warmer or colder. */
    static Bird live(Bird bird, Temperature air, Duration step) {
        Energy made = heatMade(bird.state(), air).multiply(step);
        Energy lost = heatLost(bird.body(), air).multiply(step);
        double degrees = made.subtract(lost).divide(ENERGY_PER_DEGREE).si;
        return new Bird(bird.state(), bird.body().add(new TemperatureDifference(degrees, Temperature.Unit.K)),
                bird.fat().subtract(fatFor(made)));
    }

    static Morning night(Temperature air, Predicate<Mass> switchOff, Duration alarm, SimpleChart chart) {
        return night(air, switchOff, alarm, chart, STEP);
    }

    /**
     * Simulates a night, until sunrise or until the fat is gone.
     *
     * @param switchOff looks at the fat that is left, and decides if the bird goes into torpor
     * @param alarm     how long before sunrise the bird starts to warm up
     * @param chart     draws the temperature here, or null
     */
    static Morning night(Temperature air, Predicate<Mass> switchOff, Duration alarm, SimpleChart chart, Duration step) {
        Bird bird = new Bird(State.WARM, WARM, FAT_AT_SUNSET);
        Temperature coldest = WARM;
        Duration inTorpor = Duration.ZERO;
        Duration time = Duration.ZERO;
        Duration wakeUp = NIGHT.subtract(alarm);
        long steps = Math.round(NIGHT.divide(step).si);
        for (long i = 0; i < steps && bird.isAlive(); i++) {
            time = step.scaleBy(i);
            bird = new Bird(nextState(bird, time.lt(wakeUp), switchOff), bird.body(), bird.fat());
            if (chart != null && i % 6 == 0) {
                chart.addPoint("Torpor", time, bird.body().subtract(celsius(0)));
            }
            if (bird.state() == State.TORPOR) {
                inTorpor = inTorpor.add(step);
            }
            bird = live(bird, air, step);
            coldest = bird.body().lt(coldest) ? bird.body() : coldest;
        }
        if (bird.state() == State.WARMING_UP && bird.body().ge(WARM)) {
            bird = new Bird(State.WARM, bird.body(), bird.fat());
        }
        return new Morning(bird, coldest, inTorpor, time.add(step));
    }

    private static State nextState(Bird bird, boolean beforeAlarm, Predicate<Mass> switchOff) {
        return switch (bird.state()) {
            case WARM -> beforeAlarm && switchOff.test(bird.fat()) ? State.TORPOR : State.WARM;
            case TORPOR -> beforeAlarm ? State.TORPOR : State.WARMING_UP;
            case WARMING_UP -> bird.body().ge(WARM) ? State.WARM : State.WARMING_UP;
        };
    }

    static Predicate<Mass> belowLimit(Mass limit) {
        return fat -> fat.le(limit);
    }

    /** The latest alarm with which the bird is warm at sunrise, in whole minutes. */
    static Duration latestAlarm(Temperature air) {
        Duration alarm = Duration.ZERO;
        while (!night(air, fat -> true, alarm, null).survived()) {
            alarm = alarm.add(new Duration(1, Duration.Unit.min));
        }
        return alarm;
    }

    /** The lowest limit with which the bird survives, in whole milligrams. */
    static Mass lowestLimit(Temperature air) {
        Mass limit = grams(0);
        while (!night(air, belowLimit(limit), hours(1), null).survived()) {
            limit = limit.add(new Mass(1, Mass.Unit.mg));
        }
        return limit;
    }

    private static void print(String name, Morning morning) {
        String end = morning.survived() ? morning.bird().fat().format(Mass.Unit.mg) + " of fat left" : "dies after " + morning.end().format(Duration.Unit.h);
        System.out.printf("%s: %s, %s in torpor, coldest %.1f degrees%n", name, end, morning.inTorpor().format(Duration.Unit.h),
                morning.coldest().getInUnit(Temperature.Unit.degC));
    }

    static Temperature celsius(double degrees) {
        return new Temperature(degrees, Temperature.Unit.degC);
    }

    static Mass grams(double grams) {
        return new Mass(grams, Mass.Unit.g);
    }

    static Duration hours(double hours) {
        return new Duration(hours, Duration.Unit.h);
    }
}
