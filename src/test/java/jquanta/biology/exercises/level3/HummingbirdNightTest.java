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
}
