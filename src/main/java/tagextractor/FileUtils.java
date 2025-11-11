package tagextractor;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

public class FileUtils {

    public static void saveResults(File file, Map<String, Integer> tags) throws IOException {
        try (PrintWriter out = new PrintWriter(file)) {
            for (Map.Entry<String, Integer> entry : tags.entrySet()) {
                out.printf("%s,%d%n", entry.getKey(), entry.getValue());
            }
        }
    }
}
