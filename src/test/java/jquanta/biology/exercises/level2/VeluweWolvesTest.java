package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.VeluweWolves.*;

import java.util.List;
import org.djunits.quantity.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class VeluweWolvesTest {

    @Test
    public void testOurOwnUnit() {
        Assertions.assertEquals(1e-6, perKm2(1).si, 1e-15);
        Assertions.assertEquals("3.5 /km2", perKm2(3.5).format(PER_KM2).trim());
        Assertions.assertEquals(0.005, km2(200).reciprocal().getInUnit(PER_KM2), 1e-12);
    }

    @Test
    public void testDensityAndAnimalsAreOpposites() {
        Assertions.assertEquals(1234, animals(density(1234, km2(56)), km2(56)), 1e-9);
        Assertions.assertEquals(2, density(200, km2(100)).getInUnit(PER_KM2), 1e-12);
    }

    /** Step 1, with the spring count of 2025 and 2.24 roe deer per 100 hectares. */
    @Test
    public void testPreyPerSquareKilometer() {
        Assertions.assertEquals(1.66, density(RED_DEER, VELUWE).getInUnit(PER_KM2), 0.005);
        Assertions.assertEquals(2.19, density(WILD_BOAR, VELUWE).getInUnit(PER_KM2), 0.005);
        Assertions.assertEquals(2464, animals(ROE_DEER, VELUWE), 0.5);
        ArealObjectDensity prey = density(RED_DEER, VELUWE).add(density(WILD_BOAR, VELUWE)).add(ROE_DEER);
        Assertions.assertEquals(6.09, prey.getInUnit(PER_KM2), 0.005);
        Assertions.assertEquals(6698, animals(prey, VELUWE), 0.5);
        Assertions.assertEquals(16.4, prey.reciprocal().getInUnit(Area.Unit.ha), 0.05);
    }

    /** Step 2: 5.58 kg and 0.116 animals per wolf per day. */
    @Test
    public void testWhatAPackEats() {
        Assertions.assertEquals(2037, eaten(1).getInUnit(Mass.Unit.kg), 0.5);
        Assertions.assertEquals(10.2, eaten(PACK).getInUnit(Mass.Unit.t), 0.05);
        Assertions.assertEquals(212, kills(PACK), 0.5);
        Assertions.assertEquals(48, perKill().getInUnit(Mass.Unit.kg), 0.5);
    }

    /** Step 3: 30% more red deer, 130% more wild boar and 35% more roe deer each year. */
    @Test
    public void testNewAnimalsAndPacks() {
        Assertions.assertEquals(547, increase(RED_DEER, RED_DEER_GROWTH), 0.5);
        Assertions.assertEquals(3136, increase(WILD_BOAR, WILD_BOAR_GROWTH), 0.5);
        Assertions.assertEquals(862, increase(animals(ROE_DEER, VELUWE), ROE_DEER_GROWTH), 0.5);
        double newAnimals = newAnimals(RED_DEER_GROWTH, WILD_BOAR_GROWTH, ROE_DEER_GROWTH);
        Assertions.assertEquals(4545, newAnimals, 0.5);
        Assertions.assertEquals(4.13, density(newAnimals, VELUWE).getInUnit(PER_KM2), 0.005);
        Assertions.assertEquals(21.5, packsFed(newAnimals, PACK), 0.05);
        Assertions.assertEquals(107, packsFed(newAnimals, PACK) * PACK, 0.5);
    }

    /** Step 4: below 21.5 packs the prey grows, above it the prey is gone in a few years. */
    @Test
    public void testPreyOverYears() {
        double start = 6698;
        double growth = 100 * 4545 / start;
        Assertions.assertEquals(67.9, 100 * newAnimals(RED_DEER_GROWTH, WILD_BOAR_GROWTH, ROE_DEER_GROWTH) / start, 0.05);
        List<Double> fewer = preyOverYears(start, growth, 21, PACK, 8);
        Assertions.assertEquals(9, fewer.size());
        Assertions.assertTrue(fewer.get(8) > 2 * start);
        List<Double> more = preyOverYears(start, growth, 22, PACK, 8);
        Assertions.assertEquals(0, more.get(8), 1e-9);
        Assertions.assertTrue(more.get(7) > 0);
        List<Double> many = preyOverYears(start, growth, 25, PACK, 8);
        Assertions.assertEquals(5, many.size());
        Assertions.assertEquals(0, many.get(4), 1e-9);
    }

    @Test
    public void testPreyWithoutWolvesGrows() {
        Assertions.assertEquals(List.of(100.0, 150.0, 225.0), preyOverYears(100, 50, 0, PACK, 2));
    }

    /** Step 5: a territory is about 200 km², and between 80 and 400 km². */
    @Test
    public void testTerritories() {
        Assertions.assertEquals(5, territories(TERRITORY, VELUWE));
        Assertions.assertEquals(2, territories(km2(400), VELUWE));
        Assertions.assertEquals(13, territories(km2(80), VELUWE));
        Assertions.assertEquals(157, areaPerPack(REAL_PACKS, VELUWE).getInUnit(Area.Unit.km2), 0.5);
    }

    /** Step 6: Kroondomein Het Loo estimated that wolves took 25 to 40% of the new deer. */
    @Test
    public void testSevenRealPacks() {
        double newAnimals = newAnimals(RED_DEER_GROWTH, WILD_BOAR_GROWTH, ROE_DEER_GROWTH);
        Assertions.assertEquals(1482, kills(REAL_PACKS * PACK), 0.5);
        Assertions.assertEquals(33, 100 * kills(REAL_PACKS * PACK) / newAnimals, 0.5);
        ArealObjectDensity wolves = density(REAL_PACKS * PACK, VELUWE);
        Assertions.assertEquals(0.032, wolves.getInUnit(PER_KM2), 0.0005);
        ArealObjectDensity prey = perKm2(6698.0 / 1100);
        Assertions.assertEquals(191, prey.divide(wolves).si, 0.5);
    }

    /** The extra challenges: years with and without acorns, and big packs. */
    @Test
    public void testExtraChallenges() {
        Assertions.assertEquals(6.7, packsFed(newAnimals(RED_DEER_GROWTH, 0, ROE_DEER_GROWTH), PACK), 0.05);
        Assertions.assertEquals(29.4, packsFed(newAnimals(RED_DEER_GROWTH, 200, ROE_DEER_GROWTH), PACK), 0.05);
        double newAnimals = newAnimals(RED_DEER_GROWTH, WILD_BOAR_GROWTH, ROE_DEER_GROWTH);
        Assertions.assertEquals(8.3, packsFed(newAnimals, 13), 0.05);
        Assertions.assertEquals(85, 100 * kills(REAL_PACKS * 13) / newAnimals, 0.5);
    }

    @Test
    public void testAnswersOfTheExtraChallenges() {
        double noAcorns = newAnimals(RED_DEER_GROWTH, 0, ROE_DEER_GROWTH);
        Assertions.assertEquals(1409, noAcorns, 0.5);
        Assertions.assertEquals(105, 100 * kills(REAL_PACKS * PACK) / noAcorns, 0.5);

        double newAnimals = newAnimals(RED_DEER_GROWTH, WILD_BOAR_GROWTH, ROE_DEER_GROWTH);
        Assertions.assertEquals(4234, kills(100), 0.5);
        Assertions.assertEquals(93, 100 * kills(100) / newAnimals, 0.5);

        Assertions.assertEquals(54, growthPerYear(WOLVES[6], WOLVES[10], 4), 0.5);
        Assertions.assertEquals(76, growthPerYear(ATTACKS[6], ATTACKS[10], 4), 0.5);
    }

    /** With 25 packs, the red deer are gone after 4 years, the wild boar after 6, and the roe deer stay. */
    @Test
    public void testThreeHerds() {
        List<Double> boar = HERDS.get(0).overYears(25, 8);
        List<Double> redDeer = HERDS.get(1).overYears(25, 8);
        List<Double> roeDeer = HERDS.get(2).overYears(25, 8);
        Assertions.assertEquals(5, redDeer.size());
        Assertions.assertEquals(0, redDeer.get(4), 1e-9);
        Assertions.assertEquals(7, boar.size());
        Assertions.assertEquals(0, boar.get(6), 1e-9);
        Assertions.assertTrue(roeDeer.get(8) > roeDeer.get(0));
        Assertions.assertEquals(14.3, HERDS.get(1).packsFed(), 0.05);
        Assertions.assertEquals(24.7, HERDS.get(0).packsFed(), 0.05);
        Assertions.assertEquals(25.5, HERDS.get(2).packsFed(), 0.05);
    }
}
