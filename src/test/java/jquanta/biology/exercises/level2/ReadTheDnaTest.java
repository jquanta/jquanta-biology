package jquanta.biology.exercises.level2;

import static jquanta.biology.exercises.level2.ReadTheDna.*;
import static org.junit.jupiter.api.Assertions.*;

import jquanta.biology.exercises.level2.ReadTheDna.*;
import java.util.List;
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
}
