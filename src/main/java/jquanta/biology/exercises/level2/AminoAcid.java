package jquanta.biology.exercises.level2;

/**
 * The 20 building blocks of proteins, and the sign that a protein is finished.
 * Every one has a letter, which biologists use to write a protein down.
 */
public enum AminoAcid {
    ALANINE('A'), ARGININE('R'), ASPARAGINE('N'), ASPARTIC_ACID('D'), CYSTEINE('C'), GLUTAMINE('Q'),
    GLUTAMIC_ACID('E'), GLYCINE('G'), HISTIDINE('H'), ISOLEUCINE('I'), LEUCINE('L'), LYSINE('K'),
    METHIONINE('M'), PHENYLALANINE('F'), PROLINE('P'), SERINE('S'), THREONINE('T'), TRYPTOPHAN('W'),
    TYROSINE('Y'), VALINE('V'), STOP('*');

    public final char letter;

    AminoAcid(char letter) {
        this.letter = letter;
    }

    /** Finds the amino acid with this letter. */
    public static AminoAcid of(char letter) {
        for (AminoAcid aminoAcid : values()) {
            if (aminoAcid.letter == letter) {
                return aminoAcid;
            }
        }
        throw new IllegalArgumentException("No amino acid has the letter " + letter);
    }
}
