package jquanta.biology.exercises.level1;

import static jquanta.biology.exercises.level1.CanalWater.*;

import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Checks the answers on the page of CanalWater.
 */
public class CanalWaterAnswersTest {

    private static final Volume BACTERIUM = boxAround(BACTERIUM_LONG, BACTERIUM_WIDE);
    private static final Volume SLIPPER = boxAround(SLIPPER_LONG, SLIPPER_WIDE);

    @Test
    public void testStep1Bacteria() {
        Assertions.assertEquals(50_000, numberIn(BACTERIA_IN_WATER, DROP), 1e-3);
    }

    @Test
    public void testStep2WhatFits() {
        Assertions.assertEquals(25e9, howManyFit(BACTERIUM, DROP), 1e3);
        Assertions.assertEquals(100_000, howManyFit(SLIPPER, DROP), 1e-3);
        Assertions.assertEquals(500_000, howManyFit(BACTERIUM, DROP) / numberIn(BACTERIA_IN_WATER, DROP), 1e-3);
        Assertions.assertEquals(250_000, howManyFit(BACTERIUM, SLIPPER), 1e-3);
    }

    @Test
    public void testStep3Microscope() {
        Assertions.assertEquals(4.6, widthOfDrop(DROP).getInUnit(Length.Unit.mm), 0.05);
        Assertions.assertEquals(1.14, magnified(widthOfDrop(DROP), MICROSCOPE).getInUnit(Length.Unit.m), 0.005);
        Assertions.assertEquals(0.5, magnified(BACTERIUM_LONG, MICROSCOPE).getInUnit(Length.Unit.mm), 1e-9);
        Assertions.assertEquals(5, magnified(SLIPPER_LONG, MICROSCOPE).getInUnit(Length.Unit.cm), 1e-9);
        Assertions.assertEquals(0.28, SMALLEST_YOU_SEE.scaleBy(1 / MICROSCOPE).getInUnit(Length.Unit.mum), 1e-9);
    }

    /** The numbers that Van Leeuwenhoek wrote himself, in 1680. */
    @Test
    public void testStep4TheGrainOfSand() {
        Assertions.assertEquals(1728, fitInside(12), 1e-9);
        Assertions.assertEquals(110_592, fitInside(12) * fitInside(4), 1e-6);
        Assertions.assertEquals(110_592_000, fitInside(12) * fitInside(4) * fitInside(10), 1e-3);
        Assertions.assertEquals(fitInside(12 * 4 * 10), fitInside(12) * fitInside(4) * fitInside(10), 1e-3);
    }

    @Test
    public void testStep5HisDrop() {
        Assertions.assertEquals(20, 1e6 / numberIn(BACTERIA_IN_WATER, DROP), 1e-6);
        Assertions.assertEquals(55, 2_730_000 / numberIn(BACTERIA_IN_WATER, DROP), 0.5);
    }

    @Test
    public void testExtraChallenges() {
        Assertions.assertEquals(380, timeUntilFull(50_000, 25e9).getInUnit(Duration.Unit.min), 1e-6);
        Assertions.assertEquals(1.5e15, numberIn(BACTERIA_IN_WATER, CANAL), 1e6);
        Assertions.assertEquals(187_500, numberIn(BACTERIA_IN_WATER, CANAL) / 8e9, 1e-3);
        Assertions.assertEquals(1.04, smallestAnimal(new Length(0.5, Length.Unit.mm)).getInUnit(Length.Unit.mum), 0.005);
    }
}
