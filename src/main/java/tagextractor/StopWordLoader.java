package tagextractor;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class StopWordLoader {

    public static Set<String> loadStopWords(File stopFile) throws IOException {
        Set<String> stopWords = new HashSet<>();

        try (Scanner sc = new Scanner(stopFile)) {
            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim().toLowerCase();
                if (!word.isEmpty()) {
                    stopWords.add(word);
                }
            }
        }
        return stopWords;
    }
}
