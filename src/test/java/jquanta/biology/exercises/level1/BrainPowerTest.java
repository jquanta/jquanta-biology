package jquanta.biology.exercises.level1;

import static jquanta.biology.exercises.level1.BrainPower.*;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Checks the methods in BrainPower, and the answers on the page.
 */
public class BrainPowerTest {

    @Test
    public void testPowerOf() {
        // 86.4 kJ in a day of 86,400 seconds is 1 joule every second
        Assertions.assertEquals(1, powerOf(new Energy(86.4, Energy.Unit.kJ)).si(), 1e-9);
    }

    @Test
    public void testStep1TheBody() {
        Power body = powerOf(RESTING_ENERGY);
        Assertions.assertEquals(83.7, body.getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(16.7, body.scaleBy(0.2).getInUnit(Power.Unit.W), 0.05);
    }

    @Test
    public void testEnergyIn() {
        Assertions.assertEquals(37.2, energyIn(new Mass(10, Mass.Unit.g)).getInUnit(Energy.Unit.kcal), 1e-9);
    }

    @Test
    public void testPercent() {
        Assertions.assertEquals(25, percent(new Power(1, Power.Unit.W), new Power(4, Power.Unit.W)), 1e-9);
        Assertions.assertEquals(2, percent(new Mass(1, Mass.Unit.kg), new Mass(50, Mass.Unit.kg)), 1e-9);
    }

    @Test
    public void testStep2TheBrain() {
        Power brain = powerOf(energyIn(BRAIN_GLUCOSE));
        Assertions.assertEquals(16.0, brain.getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(19.1, percent(brain, powerOf(RESTING_ENERGY)), 0.05);
        Assertions.assertEquals(2.1, percent(BRAIN, BODY), 0.05);
    }

    @Test
    public void testStep3PerKilogram() {
        Assertions.assertEquals(5, perKilogram(new Power(10, Power.Unit.W), new Mass(2, Mass.Unit.kg)).si(), 1e-9);

        Power body = powerOf(RESTING_ENERGY);
        Power brain = powerOf(energyIn(BRAIN_GLUCOSE));
        Power oneKiloOfBrain = perKilogram(brain, BRAIN);
        Power oneKiloOfTheRest = perKilogram(body.subtract(brain), BODY.subtract(BRAIN));
        Assertions.assertEquals(11.0, oneKiloOfBrain.getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(1.0, oneKiloOfTheRest.getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(11, oneKiloOfBrain.divide(oneKiloOfTheRest).si(), 0.5);
    }

    @Test
    public void testStep4SugarCubesAndLamps() {
        Assertions.assertEquals(10, howLong(new Energy(100, Energy.Unit.J), new Power(10, Power.Unit.W)).si(), 1e-9);

        Power brain = powerOf(energyIn(BRAIN_GLUCOSE));
        Assertions.assertEquals(65, howLong(energyIn(SUGAR_CUBE), brain).getInUnit(Duration.Unit.min), 0.5);
        Assertions.assertEquals(22.2, BRAIN_GLUCOSE.divide(SUGAR_CUBE).si(), 0.05);
        Assertions.assertEquals(1.9, brain.divide(LED_LAMP).si(), 0.05);
    }

    @Test
    public void testStep5FromBabyToYou() {
        // The percentages of tables S1 and S2 of the paper, within the rounding of the tables
        Assertions.assertEquals(52.5, brainShare(BOYS_GLUCOSE[0], BOYS_RESTING[0]), 0.15);
        Assertions.assertEquals(59.8, brainShare(GIRLS_GLUCOSE[0], GIRLS_RESTING[0]), 0.15);
        Assertions.assertEquals(66.2, brainShare(BOYS_GLUCOSE[4], BOYS_RESTING[4]), 0.15);
        Assertions.assertEquals(64.8, brainShare(GIRLS_GLUCOSE[4], GIRLS_RESTING[4]), 0.15);
        Assertions.assertEquals(33.1, brainShare(BOYS_GLUCOSE[13], BOYS_RESTING[13]), 0.15);
        Assertions.assertEquals(35.2, brainShare(GIRLS_GLUCOSE[13], GIRLS_RESTING[13]), 0.15);

        // The highest share is at 4 years old, for boys and for girls
        Assertions.assertEquals(4, ageOfTheHighestShare(BOYS_GLUCOSE, BOYS_RESTING));
        Assertions.assertEquals(4, ageOfTheHighestShare(GIRLS_GLUCOSE, GIRLS_RESTING));

        // The brain of a boy of 5 and of 13
        Assertions.assertEquals(30.1, powerOf(energyIn(BOYS_GLUCOSE[5])).getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(24.2, powerOf(energyIn(BOYS_GLUCOSE[13])).getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(16, BOYS_GLUCOSE.length);
        Assertions.assertEquals(16, GIRLS_RESTING.length);
    }

    @Test
    public void testExtraChallengeAWoman() {
        Power woman = powerOf(new Energy(1243.4, Energy.Unit.kcal));
        Power herBrain = powerOf(energyIn(new Mass(80.2, Mass.Unit.g)));
        Assertions.assertEquals(14.4, herBrain.getInUnit(Power.Unit.W), 0.05);
        Assertions.assertEquals(24.0, percent(herBrain, woman), 0.05);
        Assertions.assertEquals(2.6, percent(new Mass(1310, Mass.Unit.g), new Mass(51.1, Mass.Unit.kg)), 0.05);
    }

    @Test
    public void testExtraChallengeAHardTest() {
        Power brain = powerOf(energyIn(BRAIN_GLUCOSE));
        Energy extra = brain.scaleBy(0.05).multiply(new Duration(1, Duration.Unit.h));
        Assertions.assertEquals(0.69, extra.getInUnit(Energy.Unit.kcal), 0.005);
        Assertions.assertEquals(0.185, extra.divide(ENERGY_PER_GRAM).si(), 0.005);
    }

    private static int ageOfTheHighestShare(Mass[] glucose, Energy[] resting) {
        int best = 0;
        for (int age = 1; age < glucose.length; age++) {
            if (brainShare(glucose[age], resting[age]) > brainShare(glucose[best], resting[best])) {
                best = age;
            }
        }
        return best;
    }

    @Test
    public void testExtraChallengeBreakfast() {
        Power brain = powerOf(energyIn(BRAIN_GLUCOSE));
        Assertions.assertEquals(14.5, howLong(new Energy(200, Energy.Unit.kcal), brain).getInUnit(Duration.Unit.h), 0.05);
    }

    @Test
    public void testStep5TheBrainOfAGirl() {
        Assertions.assertEquals(22, powerOf(energyIn(GIRLS_GLUCOSE[13])).getInUnit(Power.Unit.W), 0.5);
        Assertions.assertEquals(41, brainShare(BOYS_GLUCOSE[1], BOYS_RESTING[1]), 0.5);
        Assertions.assertEquals(43, brainShare(GIRLS_GLUCOSE[1], GIRLS_RESTING[1]), 0.5);
    }
}
