
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class SingleThreadAnalyzer {

    public static Map<String, Integer> countWords(List<String> files)
            throws IOException {

        Map<String, Integer> wordCount = new HashMap<>();

        for (String file : files) {

            String content = Files.readString(Path.of(file));

            content = content.toLowerCase();

            Pattern pattern = Pattern.compile("[a-z]+");
            Matcher matcher = pattern.matcher(content);

            while (matcher.find()) {
                String word = matcher.group();

                wordCount.merge(word, 1, Integer::sum);
            }
        }

        return wordCount;
    }
}
