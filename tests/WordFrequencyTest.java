import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;
import java.util.*;

public class WordFrequencyTest {

    @Test
    void testSingleThreadWordCount() throws Exception {
        Path file = Files.createTempFile("sample", ".txt");
        Files.writeString(file, "Hello hello WORLD world!");

        Map<String, Integer> result =
            SingleThreadAnalyzer.countWords(List.of(file.toString()));

        assertEquals(2, result.get("hello"));
        assertEquals(2, result.get("world"));

        Files.deleteIfExists(file);
    }

    @Test
    void testMultiThreadWordCount() throws Exception {
        Path file = Files.createTempFile("sample", ".txt");
        Files.writeString(file, "Java java Python!");

        Map<String, Integer> result =
            MultiThreadAnalyzer.countWords(List.of(file.toString()));

        assertEquals(2, result.get("java"));
        assertEquals(1, result.get("python"));

        Files.deleteIfExists(file);
    }

    @Test
    void testBothMethodsGiveSameResult() throws Exception {
        Path file = Files.createTempFile("sample", ".txt");
        Files.writeString(file, "Apple apple Banana banana!");

        List<String> files = List.of(file.toString());

        assertEquals(
            SingleThreadAnalyzer.countWords(files),
            MultiThreadAnalyzer.countWords(files)
        );

        Files.deleteIfExists(file);
    }
}
