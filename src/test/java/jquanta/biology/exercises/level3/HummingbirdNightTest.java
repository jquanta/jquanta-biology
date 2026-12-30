package jquanta.biology.exercises.level3;

import static jquanta.biology.exercises.level3.HummingbirdNight.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level3.HummingbirdNight.*;
import org.djunits.quantity.*;
import org.junit.jupiter.api.Test;

class HummingbirdNightTest {

    private static final Temperature COLD = celsius(10);

    @Test
    void warmBirdBurnsAboutAsMuchAsScientistsMeasuredInTheCold() {
        // Rufous hummingbirds at 10 degrees: 33.8 mg per hour
        assertEquals(33.8, fatFor(heatLost(WARM, COLD).multiply(hours(1))).getInUnit(Mass.Unit.mg), 4);
    }

    @Test
    void survivesAWarmNightButNotAColdOneWithoutTorpor() {
        assertTrue(night(celsius(20), fat -> false, hours(1), null).survived());
        assertFalse(night(COLD, fat -> false, hours(1), null).survived());
        assertTrue(night(COLD, fat -> true, hours(1), null).survived());
    }

    @Test
    void noEnergyDisappears() {
        Bird bird = new Bird(State.TORPOR, WARM, FAT_AT_SUNSET);
        Duration second = new Duration(1, Duration.Unit.s);
        Energy lost = Energy.ZERO;
        for (int i = 0; i < 3600; i++) {
            lost = lost.add(heatLost(bird.body(), COLD).multiply(second));
            bird = live(bird, COLD, second);
        }
        Energy burned = energyOf(FAT_AT_SUNSET.subtract(bird.fat()));
        Energy fromCooling = ENERGY_PER_DEGREE.scaleBy(WARM.subtract(bird.body()).si);
        assertEquals(lost.si, burned.add(fromCooling).si, 1e-6);
    }

    @Test
    void bodyInTorporStaysJustAboveTheAir() {
        double above = night(COLD, fat -> true, hours(1), null).coldest().subtract(COLD).si;
        assertEquals(0.05 * 27, above, 0.01);
    }

    @Test
    void smallerStepsGiveTheSameNight() {
        Mass tenSeconds = night(COLD, belowLimit(BIRD.scaleBy(0.05)), hours(1), null).bird().fat();
        Mass second = night(COLD, belowLimit(BIRD.scaleBy(0.05)), hours(1), null, new Duration(1, Duration.Unit.s)).bird().fat();
        assertEquals(second.getInUnit(Mass.Unit.mg), tenSeconds.getInUnit(Mass.Unit.mg), 0.5);
    }

    @Test
    void alarmAndLimitAreTheLastOnesThatWork() {
        Duration alarm = latestAlarm(COLD);
        assertFalse(night(COLD, fat -> true, alarm.subtract(new Duration(1, Duration.Unit.min)), null).survived());
        Mass limit = lowestLimit(COLD);
        assertFalse(night(COLD, belowLimit(limit.subtract(new Mass(1, Mass.Unit.mg))), hours(1), null).survived());
    }

    /** With an alarm to the step of 10 seconds, the bird is warm again exactly at sunrise. That counts as warm. */
    @Test
    void justWarmAtSunriseIsWarm() {
        Duration tenSeconds = new Duration(10, Duration.Unit.s);
        Duration alarm = latestAlarm(COLD).subtract(new Duration(1, Duration.Unit.min));
        while (!night(COLD, fat -> true, alarm, null).survived()) {
            alarm = alarm.add(tenSeconds);
        }
        Morning morning = night(COLD, fat -> true, alarm, null);
        assertEquals(State.WARM, morning.bird().state());
        assertTrue(morning.bird().body().ge(WARM));
        assertTrue(alarm.le(latestAlarm(COLD)));
        assertFalse(night(COLD, fat -> true, alarm.subtract(tenSeconds), null).survived());
    }

    @Test
    void answersOfStep1And2() {
        assertEquals(0.20, heatLost(WARM, celsius(20)).si, 0.005);
        assertEquals(0.012, LOST_PER_DEGREE.si, 0.0005);
        assertEquals(0.32, heatLost(WARM, COLD).si, 0.005);
        assertEquals(31, milligrams(fatFor(heatLost(WARM, COLD).multiply(hours(1)))), 0.5);
        assertEquals(56, milligrams(night(celsius(20), fat -> false, hours(1), null).bird().fat()), 0.5);
        assertEquals(8.1, night(COLD, fat -> false, hours(1), null).end().getInUnit(Duration.Unit.h), 0.05);
    }

    @Test
    void answersOfStep3To5() {
        Morning torpor = night(COLD, fat -> true, hours(1), null);
        assertEquals(201, milligrams(torpor.bird().fat()), 0.5);
        assertEquals(11.4, torpor.coldest().getInUnit(Temperature.Unit.degC), 0.06);
        assertEquals(308, milligrams(fatFor(heatLost(WARM, COLD).multiply(NIGHT))), 0.5);
        assertEquals(15, latestAlarm(COLD).getInUnit(Duration.Unit.min), 1);
        assertEquals(40, milligrams(lowestLimit(COLD)), 1.5);
        assertEquals(106, milligrams(night(COLD, belowLimit(BIRD.scaleBy(0.05)), hours(1), null).bird().fat()), 0.5);
    }

    @Test
    void everyNapSavesSomething() {
        double[][] expected = {{5, 4.8, 5.5}, {15, 9, 13}, {60, 13, 38}, {120, 15, 69}};
        for (double[] row : expected) {
            Nap nap = nap(new Duration(row[0], Duration.Unit.min), COLD);
            assertEquals(row[1], milligrams(nap.burned()), 0.6, row[0] + " minutes");
            assertEquals(row[2], milligrams(nap.ifWarm()), 0.6, row[0] + " minutes");
        }
    }

    @Test
    void aNightThatCoolsDown() {
        Duration step = new Duration(10, Duration.Unit.s);
        Morning warm = night(HummingbirdNight::coolingDown, fat -> false, hours(1), null, step);
        assertFalse(warm.survived());
        assertEquals(8.4, warm.end().getInUnit(Duration.Unit.h), 0.05);
        assertEquals(196, milligrams(night(HummingbirdNight::coolingDown, fat -> true, hours(1), null, step).bird().fat()), 0.5);
        assertEquals(101, milligrams(night(HummingbirdNight::coolingDown, belowLimit(BIRD.scaleBy(0.05)), hours(1), null, step)
                .bird().fat()), 0.5);
        Mass limit = new Mass(44, Mass.Unit.mg);
        assertTrue(night(HummingbirdNight::coolingDown, belowLimit(limit), hours(1), null, step).survived());
        assertFalse(night(HummingbirdNight::coolingDown, belowLimit(limit.scaleBy(43.0 / 44)), hours(1), null, step).survived());
    }

    @Test
    void warmingYouUp() {
        Energy you = toWarmUp(new Mass(60, Mass.Unit.kg), 27);
        assertEquals(153, fatFor(you).getInUnit(Mass.Unit.g), 0.5);
        assertEquals(1.6, you.divide(new Power(1000, Power.Unit.W)).getInUnit(Duration.Unit.h), 0.05);
        assertEquals(7.7, milligrams(fatFor(toWarmUp(BIRD, 27))), 0.05);
    }

    private static double milligrams(Mass mass) {
        return mass.getInUnit(Mass.Unit.mg);
    }
}
