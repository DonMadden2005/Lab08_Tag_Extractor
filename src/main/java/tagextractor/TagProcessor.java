package tagextractor;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class TagProcessor {

    public static Map<String, Integer> extractTags(File textFile, Set<String> stopWords) throws IOException {
        Map<String, Integer> tagMap = new TreeMap<>();

        try (Scanner scanner = new Scanner(textFile)) {
            while (scanner.hasNext()) {
                String word = scanner.next().toLowerCase().replaceAll("[^a-z]", "");
                if (word.isEmpty() || stopWords.contains(word)) continue;

                tagMap.put(word, tagMap.getOrDefault(word, 0) + 1);
            }
        }

        return tagMap;
    }
}
