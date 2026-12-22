package jquanta.biology.exercises.level2;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AminoAcidTest {

    @Test
    void everyLetterBelongsToOneAminoAcid() {
        Set<Character> letters = new HashSet<>();
        for (AminoAcid aminoAcid : AminoAcid.values()) {
            assertTrue(letters.add(aminoAcid.letter), "two amino acids have the letter " + aminoAcid.letter);
            assertEquals(aminoAcid, AminoAcid.of(aminoAcid.letter));
        }
        // 20 building blocks, and the stop
        assertEquals(21, letters.size());
        assertEquals(AminoAcid.LYSINE, AminoAcid.of('K'));
    }

    @Test
    void refusesALetterWithoutAnAminoAcid() {
        // B, J, O, U, X and Z are not used for the 20 amino acids
        assertThrows(IllegalArgumentException.class, () -> AminoAcid.of('B'));
    }
}
