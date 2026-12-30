package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.ReadTheDna.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level2.ReadTheDna.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.djunits.quantity.Length;
import org.junit.jupiter.api.Test;

class ReadTheDnaTest {

    @Test
    void readsCodons() {
        assertEquals(AminoAcid.METHIONINE, new Codon(Base.A, Base.T, Base.G).aminoAcid());
        assertEquals(AminoAcid.TRYPTOPHAN, new Codon(Base.T, Base.G, Base.G).aminoAcid());
        assertEquals(AminoAcid.GLYCINE, new Codon(Base.G, Base.G, Base.G).aminoAcid());
        assertEquals(AminoAcid.STOP, new Codon(Base.T, Base.A, Base.A).aminoAcid());
    }

    @Test
    void stopsAtAStop() {
        assertEquals(List.of(AminoAcid.METHIONINE), translate(read("ATGTAAATG")));
    }

    @Test
    void refusesLettersThatAreNotInDna() {
        assertThrows(IllegalArgumentException.class, () -> read("ATX"));
    }

    /** The databases of biologists say that this protein has 147 amino acids. */
    @Test
    void readsTheWholeGene() {
        assertEquals(147, translate(read(GENE)).size());
    }

    @Test
    void sickleCellDiseaseIsOneOtherAminoAcid() {
        List<Base> gene = read(GENE);
        List<AminoAcid> before = translate(gene);
        List<AminoAcid> after = translate(change(gene, 19, Base.T));
        assertEquals(AminoAcid.GLUTAMIC_ACID, before.get(6));
        assertEquals(AminoAcid.VALINE, after.get(6));
        assertEquals(before.subList(7, 147), after.subList(7, 147));
        assertEquals(Effect.OTHER_AMINO_ACID, effect(gene, change(gene, 19, Base.T)));
    }

    @Test
    void recognizesTheOtherEffects() {
        List<Base> gene = read("ATGGGTTAAGGG");
        assertEquals(Effect.NOTHING, effect(gene, change(gene, 5, Base.C)));
        assertEquals(Effect.STOPS_TOO_EARLY, effect(read("ATGTACTAA"), read("ATGTAATAA")));
        assertEquals(Effect.GOES_ON_TOO_LONG, effect(gene, change(gene, 6, Base.C)));
    }

    @Test
    void answersOfStep4() {
        List<Base> gene = read(GENE);
        assertEquals(444, gene.size());
        assertEquals(Map.of(Effect.NOTHING, 325, Effect.OTHER_AMINO_ACID, 966, Effect.STOPS_TOO_EARLY, 34,
                Effect.GOES_ON_TOO_LONG, 7), allMutations(gene));
        assertArrayEquals(new int[] {18, 1, 306}, nothingPerPlace(gene));
    }

    @Test
    void answersOfStep5And6() {
        List<Base> gene = read(GENE);
        List<Base> shorter = new ArrayList<>(gene);
        shorter.remove(19);
        List<AminoAcid> before = translate(gene);
        List<AminoAcid> after = translate(shorter);
        assertEquals(18, after.size());
        assertEquals(before.subList(0, 6), after.subList(0, 6));
        for (int i = 6; i < 18; i++) {
            assertNotEquals(before.get(i), after.get(i), "amino acid " + (i + 1));
        }
        assertEquals(151, lengthOf(444).getInUnit(Length.Unit.nm), 0.5);
        assertEquals(2.1, lengthOf(6.2e9).si, 0.05);
    }

    @Test
    void answersOfTheExtraChallenges() {
        assertEquals("MARK", letters(translate(read(codonsFor("MARK")))));
        assertEquals("ATGGCTCGTAAA", codonsFor("MARK"));
        assertEquals("BJOUXZ", impossibleLetters());

        List<Base> gene = read(GENE);
        List<AminoAcid> after = translate(change(gene, 18, Base.A));
        assertEquals(AminoAcid.LYSINE, after.get(6));

        Map<Effect, Integer> pairs = allPairs(gene);
        assertEquals(3987, pairs.values().stream().mapToInt(Integer::intValue).sum());
        assertEquals(43, pairs.get(Effect.NOTHING));
    }
}
