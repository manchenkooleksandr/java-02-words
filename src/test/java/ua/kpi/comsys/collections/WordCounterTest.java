package ua.kpi.comsys.collections;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WordCounterTest {
    private final WordCounter counter = new WordCounter();

    @Test
    void countsAcrossLinesIgnoringCase() {
        var lines = List.of("Java, JAVA! 17", "java-17; JDK25");
        assertEquals(Map.of("java", 3, "17", 2, "jdk25", 1), counter.countWords(lines));
        assertEquals(Set.of("java", "17", "jdk25"), counter.getUniqueWords(lines));
    }

    @Test
    void splitsOnPunctuationWhitespaceAndNonAsciiCharacters() {
        var lines = List.of("ab_cd\txy/XY", "київ:42; AяB");
        var counts = Map.of("ab", 1, "cd", 1, "xy", 2, "42", 1, "a", 1, "b", 1);
        assertEquals(counts, counter.countWords(lines));
        assertEquals(counts.keySet(), counter.getUniqueWords(lines));
    }

    @Test
    void ignoresEmptyLinesSeparatorsAndEmptyInput() {
        for (List<String> lines : List.of(List.<String>of(), List.of("", "  ", "...", "світ"))) {
            assertTrue(counter.countWords(lines).isEmpty());
            assertTrue(counter.getUniqueWords(lines).isEmpty());
        }
    }

    @Test
    void keepsSeparateCallsIndependent() {
        counter.countWords(List.of("old"));
        counter.getUniqueWords(List.of("old"));
        assertEquals(Map.of("new", 1), counter.countWords(List.of("new")));
        assertEquals(Set.of("new"), counter.getUniqueWords(List.of("new")));
    }

    @Test
    void rejectsNullListAndNullElement() {
        var withNull = Arrays.asList("one", null);
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> counter.countWords(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> counter.getUniqueWords(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> counter.countWords(withNull)),
                () -> assertThrows(IllegalArgumentException.class, () -> counter.getUniqueWords(withNull)));
    }
}
