
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class MultiThreadAnalyzer {

    private static Map<String, Integer> countOneFile(String file)
            throws IOException {

        Map<String, Integer> counts = new HashMap<>();

        String content = Files.readString(Path.of(file))
                .toLowerCase();

        Matcher matcher = Pattern.compile("[a-z]+")
                .matcher(content);

        while (matcher.find()) {
            counts.merge(matcher.group(), 1, Integer::sum);
        }

        return counts;
    }

    public static Map<String, Integer> countWords(List<String> files)
            throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(files.size());

        try {
            List<Future<Map<String, Integer>>> futures =
                    new ArrayList<>();

            for (String file : files) {
                futures.add(executor.submit(() -> countOneFile(file)));
            }

            Map<String, Integer> totalCounts = new HashMap<>();

            for (Future<Map<String, Integer>> future : futures) {
                Map<String, Integer> result = future.get();

                result.forEach((word, count) ->
                        totalCounts.merge(word, count, Integer::sum));
            }

            return totalCounts;

        } finally {
            executor.shutdown();
        }
    }
}
