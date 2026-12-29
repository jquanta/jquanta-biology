package jquanta.biology.exercises;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks that all data say where they come from and what you may do with them. The folders are
 * data/area/source, such as data/antarctica/palmer-station.
 */
public class DataTest {

    private static final Path DATA = Path.of("src/main/resources/data");
    private static final long MAX_BYTES = 3_000_000;

    @Test
    public void testEverySourceHasALicenseAndAnAddress() throws IOException {
        List<Path> sources = folders(DATA).stream().flatMap(area -> folders(area).stream()).toList();
        assertFalse(sources.isEmpty(), "no data in " + DATA.toAbsolutePath());
        for (Path source : sources) {
            assertTrue(Files.isRegularFile(source.resolve("LICENSE.md")), source + " has no LICENSE.md");
            Path text = source.resolve("SOURCE.md");
            assertTrue(Files.isRegularFile(text), source + " has no SOURCE.md");
            assertTrue(Files.readString(text).contains("https://"), text + " has no address of the source");
        }
    }

    @Test
    public void testNoFileIsOutsideTheFolderOfASource() throws IOException {
        try (Stream<Path> files = Files.walk(DATA)) {
            files.filter(Files::isRegularFile).forEach(file -> assertTrue(DATA.relativize(file).getNameCount() > 2,
                    file + " is not in a folder data/area/source"));
        }
    }

    @Test
    public void testTheDataStaySmall() throws IOException {
        long bytes = 0;
        try (Stream<Path> files = Files.walk(DATA)) {
            for (Path file : files.filter(Files::isRegularFile).toList()) {
                bytes += Files.size(file);
            }
        }
        assertTrue(bytes < MAX_BYTES, "all data together are " + bytes + " bytes");
    }

    private static List<Path> folders(Path parent) {
        try (Stream<Path> children = Files.list(parent)) {
            return children.filter(Files::isDirectory).sorted().toList();
        } catch (IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }
}
