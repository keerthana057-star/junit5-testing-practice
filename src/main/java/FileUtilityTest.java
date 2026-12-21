import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class FileUtilityTest {

    @TempDir
    Path tempDir;

    @Test
    void testFileWriteAndRead() throws IOException {

        Path file = tempDir.resolve("test.txt");

        Files.writeString(file, "Hello JUnit");

        assertTrue(Files.exists(file));

        String result = Files.readString(file);

        assertEquals("Hello JUnit", result);
    }
}
