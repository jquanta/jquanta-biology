package jquanta.biology.exercises.level2;

import org.djunits.quantity.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * One penguin that scientists measured near Palmer Station, in Antarctica. If they didn't measure something, it is null.
 *
 * @param species       which kind of penguin it is
 * @param island        where it had its nest
 * @param year          2007, 2008 or 2009
 * @param beakLength    from the tip of the beak to the feathers, or null
 * @param beakThickness how high the beak is, from above to below, or null
 * @param flipper       the length of a wing: a penguin swims with it, or null
 * @param mass          the mass, or null
 * @param sex           what the DNA in a drop of blood said
 * @param remark        what the scientists wrote down about this penguin, or NA if they wrote nothing
 */
public record Penguin(Species species, String island, int year, Length beakLength, Length beakThickness, Length flipper,
                      Mass mass, Sex sex, String remark) {

    /** The three species near Palmer Station. */
    public enum Species { ADELIE, CHINSTRAP, GENTOO }

    /** UNKNOWN means that nobody knows it: not that it is something else. */
    public enum Sex { FEMALE, MALE, UNKNOWN }

    private static final int PARTS = 9;

    /** Reads all penguins from a file in src/main/resources. Lines that start with # are skipped. */
    public static List<Penguin> fromResource(String file) {
        try (InputStream stream = Penguin.class.getResourceAsStream(file)) {
            if (stream == null) {
                throw new IllegalArgumentException("There is no file " + file + " in src/main/resources");
            }
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8).lines()
                    .filter(line -> !line.isBlank() && !line.startsWith("#")).map(Penguin::parse).toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Makes a penguin of one line of the file. */
    static Penguin parse(String line) {
        String[] parts = line.split(",\\s*");
        if (parts.length != PARTS) {
            throw new IllegalArgumentException("This line has " + parts.length + " parts, and not " + PARTS + ": " + line);
        }
        return new Penguin(Species.valueOf(parts[0].toUpperCase()), parts[1], Integer.parseInt(parts[2]), length(parts[3]),
                length(parts[4]), length(parts[5]),
                isMissing(parts[6]) ? null : new Mass(Double.parseDouble(parts[6]), Mass.Unit.g),
                isMissing(parts[7]) ? Sex.UNKNOWN : Sex.valueOf(parts[7]), parts[8]);
    }

    private static Length length(String millimeters) {
        return isMissing(millimeters) ? null : new Length(Double.parseDouble(millimeters), Length.Unit.mm);
    }

    private static boolean isMissing(String part) {
        return part.equals("NA");
    }

    /** Is there a beak, a flipper and a mass? The sex can still be unknown. */
    public boolean isMeasured() {
        return beakLength != null && beakThickness != null && flipper != null && mass != null;
    }
}
