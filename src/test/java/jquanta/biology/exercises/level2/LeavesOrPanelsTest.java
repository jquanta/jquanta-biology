package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.LeavesOrPanels.*;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeavesOrPanelsTest {

    private static final Energy SUN = sunlight(0, 11);
    private static final Energy CORN = energyIn(perSquareMeter(CORN_PER_HECTARE, HECTARE));
    private static final Energy FOREST = energyIn(FOREST_PER_M2);

    /** The KNMI gives 364.8 kJ per square centimeter for a whole year, which is 3648 MJ per square meter. */
    @Test
    public void testStep1Sunlight() {
        Assertions.assertEquals(12, SUNLIGHT.length);
        Assertions.assertEquals(3648, SUN.getInUnit(Energy.Unit.MJ), 1e-6);
        Assertions.assertEquals(1013, SUN.getInUnit(Energy.Unit.kWh), 0.5);
        Assertions.assertEquals(116, SUN.divide(YEAR).getInUnit(Power.Unit.W), 0.5);
    }

    @Test
    public void testStep2Plants() {
        Assertions.assertEquals(1.64, perSquareMeter(CORN_PER_HECTARE, HECTARE).getInUnit(Mass.Unit.kg), 1e-9);
        Assertions.assertEquals(25.6, CORN.getInUnit(Energy.Unit.MJ), 0.05);
        Assertions.assertEquals(18.7, FOREST.getInUnit(Energy.Unit.MJ), 0.05);
        Assertions.assertEquals(0.70, percent(CORN, SUN), 0.005);
        Assertions.assertEquals(0.51, percent(FOREST, SUN), 0.005);
    }

    @Test
    public void testStep3Panel() {
        Energy panel = SUN.scaleBy(PANEL);
        Assertions.assertEquals(223, panel.getInUnit(Energy.Unit.kWh), 0.5);
        Assertions.assertEquals(31, panel.divide(CORN).si, 0.5);
        Assertions.assertEquals(43, panel.divide(FOREST).si, 0.5);
        Assertions.assertEquals(10, SUNLIGHT[6] / SUNLIGHT[11], 0.5);
    }

    @Test
    public void testStep4InsideALeaf() {
        Assertions.assertEquals(5.4, 100 * leftInALeaf(), 0.05);
        Assertions.assertEquals(2429, sunlight(4, 8).getInUnit(Energy.Unit.MJ), 1e-6);
        Assertions.assertEquals(1.05, percent(CORN, sunlight(4, 8)), 0.005);
    }

    @Test
    public void testStep5AFieldForYou() {
        Energy food = new Energy(2000, Energy.Unit.kcal).scaleBy(365);
        Assertions.assertEquals(3054, food.getInUnit(Energy.Unit.MJ), 0.5);
        Assertions.assertEquals(119, areaFor(food, CORN).getInUnit(Area.Unit.m2), 0.5);
    }

    @Test
    public void testAnswersOfTheExtraChallenges() {
        Energy panel = SUN.scaleBy(PANEL);
        double electric = kilometers(panel, 0.2);
        double alcohol = kilometers(CORN.scaleBy(0.5), 0.6);
        Assertions.assertEquals(1115, electric, 0.5);
        Assertions.assertEquals(5.9, alcohol, 0.05);
        Assertions.assertEquals(188, electric / alcohol, 0.5);

        Assertions.assertEquals(267.5, panel.divideBy(3).getInUnit(Energy.Unit.MJ), 0.05);
        Assertions.assertEquals(20.5, CORN.scaleBy(0.8).getInUnit(Energy.Unit.MJ), 0.05);

        Energy country = SUN.scaleBy(LAND.divide(ONE_M2).si);
        Assertions.assertEquals(124_000, country.getInUnit(Energy.Unit.PJ), 100);
        Assertions.assertEquals(9.5, percent(USED_IN_A_YEAR, country.scaleBy(PANEL)), 0.05);
    }
}
