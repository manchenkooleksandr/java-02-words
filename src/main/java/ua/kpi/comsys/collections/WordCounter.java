package ua.kpi.comsys.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordCounter {
    private static final Pattern WORD = Pattern.compile("[A-Za-z0-9]+");

    public Map<String, Integer> countWords(List<String> textLines) {
        Map<String, Integer> counts = new HashMap<>();
        forEachWord(textLines, word -> counts.merge(word, 1, Integer::sum));
        return counts;
    }

    public Set<String> getUniqueWords(List<String> textLines) {
        Set<String> words = new HashSet<>();
        forEachWord(textLines, words::add);
        return words;
    }

    private static void forEachWord(List<String> lines, Consumer<String> action) {
        if (lines == null) {
            throw new IllegalArgumentException("textLines cannot be null");
        }
        for (String line : lines) {
            if (line == null) {
                throw new IllegalArgumentException("Text line cannot be null");
            }
            Matcher matcher = WORD.matcher(line);
            while (matcher.find()) {
                action.accept(matcher.group().toLowerCase(Locale.ROOT));
            }
        }
    }
}
