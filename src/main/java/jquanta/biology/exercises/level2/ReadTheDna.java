package jquanta.biology.exercises.level2;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.djunits.quantity.Length;

/**
 * Solution of the exercise in docs/read_the_dna.
 */
public class ReadTheDna {

    /** The human gene for a part of hemoglobin, the protein that makes your blood red. */
    static final String GENE = ""
            + "ATGGTGCATCTGACTCCTGAGGAGAAGTCTGCCGTTACTGCCCTGTGGGGCAAGGTGAAC"
            + "GTGGATGAAGTTGGTGGTGAGGCCCTGGGCAGGCTGCTGGTGGTCTACCCTTGGACCCAG"
            + "AGGTTCTTTGAGTCCTTTGGGGATCTGTCCACTCCTGATGCTGTTATGGGCAACCCTAAG"
            + "GTGAAGGCTCATGGCAAGAAAGTGCTCGGTGCCTTTAGTGATGGCCTGGCTCACCTGGAC"
            + "AACCTCAAGGGCACCTTTGCCACACTGAGTGAGCTGCACTGTGACAAGCTGCACGTGGAT"
            + "CCTGAGAACTTCAGGCTCCTGGGCAACGTGCTGGTCTGTGTGCTGGCCCATCACTTTGGC"
            + "AAAGAATTCACCCCACCAGTGCAGGCTGCCTATCAGAAAGTGGTGGCTGGTGTGGCTAAT"
            + "GCCCTGGCCCACAAGTATCACTAA";

    /** The genetic code, for TTT, TTC, TTA, TTG, TCT and so on. Every letter is an amino acid, and * means stop. */
    static final String CODE = "FFLLSSSSYY**CC*WLLLLPPPPHHQQRRRRIIIMTTTTNNKKSSRRVVVVAAAADDEEGGGG";

    /** The four letters of DNA, in the order of the genetic code. */
    enum Base { T, C, A, G }

    /** Three letters, which together mean one amino acid. */
    record Codon(Base first, Base second, Base third) {

        AminoAcid aminoAcid() {
            int place = 16 * first.ordinal() + 4 * second.ordinal() + third.ordinal();
            return AminoAcid.of(CODE.charAt(place));
        }
    }

    /** What one changed letter does to a protein. */
    enum Effect { NOTHING, OTHER_AMINO_ACID, STOPS_TOO_EARLY, GOES_ON_TOO_LONG }

    public static void main(String[] args) {
        // Step 1
        List<Base> gene = read(GENE);
        System.out.println(gene.size() + " letters");

        // Step 2
        List<AminoAcid> protein = translate(gene);
        System.out.println(protein.size() + " amino acids: " + letters(protein));
        System.out.println("It begins with " + protein.subList(0, 9));

        // Step 3
        List<Base> sickle = change(gene, 19, Base.T);
        System.out.println("Letter 20 was " + gene.get(19));
        printDifferences(protein, translate(sickle));

        // Step 4
        print(allMutations(gene));
        int[] nothing = nothingPerPlace(gene);
        System.out.printf("Changes of the first, second and third letter that do nothing: %d, %d and %d of %d%n",
                nothing[0], nothing[1], nothing[2], gene.size());

        // Step 5
        List<Base> shorter = new ArrayList<>(gene);
        shorter.remove(19);
        System.out.println("Without letter 20: " + translate(shorter).size() + " amino acids: " + letters(translate(shorter)));

        // Step 6
        System.out.println("This gene: " + lengthOf(gene.size()).format(Length.Unit.nm));
        System.out.println("All DNA in one cell: " + lengthOf(6.2e9).format(Length.Unit.m));

        // Extra challenge: write your name
        System.out.println("MARK: " + codonsFor("MARK"));
        System.out.println("Letters without an amino acid: " + impossibleLetters());

        // Extra challenge: the letter next to it
        printDifferences(protein, translate(change(gene, 18, Base.A)));

        // Extra challenge: two letters at once
        print(allPairs(gene));
    }

    static List<Base> read(String text) {
        List<Base> bases = new ArrayList<>();
        for (char letter : text.toCharArray()) {
            bases.add(Base.valueOf(String.valueOf(letter)));
        }
        return bases;
    }

    /** Reads three letters at a time, until the gene says stop or the letters are finished. */
    static List<AminoAcid> translate(List<Base> bases) {
        List<AminoAcid> protein = new ArrayList<>();
        for (int i = 0; i + 2 < bases.size(); i += 3) {
            AminoAcid next = new Codon(bases.get(i), bases.get(i + 1), bases.get(i + 2)).aminoAcid();
            if (next == AminoAcid.STOP) {
                return protein;
            }
            protein.add(next);
        }
        return protein;
    }

    /** A copy of these letters, with one other letter. The first place is 0. */
    static List<Base> change(List<Base> bases, int place, Base base) {
        List<Base> changed = new ArrayList<>(bases);
        changed.set(place, base);
        return changed;
    }

    static Effect effect(List<Base> gene, List<Base> changed) {
        List<AminoAcid> before = translate(gene);
        List<AminoAcid> after = translate(changed);
        if (after.equals(before)) {
            return Effect.NOTHING;
        }
        if (after.size() < before.size()) {
            return Effect.STOPS_TOO_EARLY;
        }
        return after.size() > before.size() ? Effect.GOES_ON_TOO_LONG : Effect.OTHER_AMINO_ACID;
    }

    /** How many of all possible mutations of one letter have each effect. */
    static Map<Effect, Integer> allMutations(List<Base> gene) {
        Map<Effect, Integer> counts = new EnumMap<>(Effect.class);
        for (int i = 0; i < gene.size(); i++) {
            for (Base base : Base.values()) {
                if (base != gene.get(i)) {
                    counts.merge(effect(gene, change(gene, i, base)), 1, Integer::sum);
                }
            }
        }
        return counts;
    }

    /** How many mutations do nothing, for the first, the second and the third letter of the codons. */
    static int[] nothingPerPlace(List<Base> gene) {
        int[] counts = new int[3];
        for (int i = 0; i < gene.size(); i++) {
            for (Base base : Base.values()) {
                if (base != gene.get(i) && effect(gene, change(gene, i, base)) == Effect.NOTHING) {
                    counts[i % 3]++;
                }
            }
        }
        return counts;
    }

    /** The same as allMutations, but now two letters next to each other change, both of them. */
    static Map<Effect, Integer> allPairs(List<Base> gene) {
        Map<Effect, Integer> counts = new EnumMap<>(Effect.class);
        for (int i = 0; i + 1 < gene.size(); i++) {
            for (Base one : Base.values()) {
                for (Base other : Base.values()) {
                    if (one != gene.get(i) && other != gene.get(i + 1)) {
                        List<Base> changed = change(change(gene, i, one), i + 1, other);
                        counts.merge(effect(gene, changed), 1, Integer::sum);
                    }
                }
            }
        }
        return counts;
    }

    private static void print(Map<Effect, Integer> counts) {
        int total = counts.values().stream().mapToInt(Integer::intValue).sum();
        counts.forEach((effect, count) ->
                System.out.printf("%s: %d of %d, %.1f%%%n", effect, count, total, 100.0 * count / total));
    }

    /** For every letter of the name the first codon that means it. */
    static String codonsFor(String name) {
        StringBuilder text = new StringBuilder();
        for (char letter : name.toCharArray()) {
            int place = CODE.indexOf(letter);
            if (place < 0) {
                throw new IllegalArgumentException("There is no amino acid with the letter " + letter);
            }
            text.append(Base.values()[place / 16]).append(Base.values()[place / 4 % 4]).append(Base.values()[place % 4]);
        }
        return text.toString();
    }

    static String impossibleLetters() {
        StringBuilder text = new StringBuilder();
        for (char letter = 'A'; letter <= 'Z'; letter++) {
            if (CODE.indexOf(letter) < 0) {
                text.append(letter);
            }
        }
        return text.toString();
    }

    /** Two neighbors in DNA are 0.34 nanometers apart. */
    static Length lengthOf(double bases) {
        return new Length(0.34, Length.Unit.nm).scaleBy(bases);
    }

    private static void printDifferences(List<AminoAcid> one, List<AminoAcid> other) {
        for (int i = 0; i < one.size(); i++) {
            if (one.get(i) != other.get(i)) {
                System.out.println("Amino acid " + (i + 1) + ": " + one.get(i) + " becomes " + other.get(i));
            }
        }
    }

    static String letters(List<AminoAcid> protein) {
        StringBuilder text = new StringBuilder();
        for (AminoAcid aminoAcid : protein) {
            text.append(aminoAcid.letter);
        }
        return text.toString();
    }
}
