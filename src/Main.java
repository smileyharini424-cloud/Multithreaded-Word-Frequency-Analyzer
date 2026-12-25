import java.util.*;
import java.nio.file.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {

        String folder = "/content/Multithreaded-Word-Frequency-Analyzer/books/";

        List<String> files = List.of(
            folder + "alice.txt",
            folder + "sherlock_holmes.txt",
            folder + "frankenstein.txt",
            folder + "dracula.txt",
            folder + "pride_and_prejudice.txt"
        );

        double singleTotal = 0;
        double multiTotal = 0;

        Map<String, Integer> singleResult = null;
        Map<String, Integer> multiResult = null;

        System.out.println("WORD FREQUENCY ANALYZER");
        System.out.println("=======================");

        for (int i = 1; i <= 3; i++) {

            long start = System.nanoTime();
            singleResult = SingleThreadAnalyzer.countWords(files);
            long end = System.nanoTime();

            double singleTime = (end - start) / 1_000_000.0;
            singleTotal += singleTime;

            long multiStart = System.nanoTime();
            multiResult = MultiThreadAnalyzer.countWords(files);
            long multiEnd = System.nanoTime();

            double multiTime = (multiEnd - multiStart) / 1_000_000.0;
            multiTotal += multiTime;

            System.out.println("\nRun " + i);
            System.out.printf("Single-threaded: %.2f ms%n", singleTime);
            System.out.printf("Multithreaded: %.2f ms%n", multiTime);
            System.out.println("Results match: " + singleResult.equals(multiResult));
        }

        double singleAverage = singleTotal / 3;
        double multiAverage = multiTotal / 3;

        System.out.println("\nAVERAGE EXECUTION TIME");
        System.out.printf("Single-threaded: %.2f ms%n", singleAverage);
        System.out.printf("Multithreaded: %.2f ms%n", multiAverage);

        List<Map.Entry<String, Integer>> sorted =
            new ArrayList<>(singleResult.entrySet());

        sorted.sort(
            Map.Entry.<String, Integer>comparingByValue()
                .reversed()
                .thenComparing(Map.Entry.comparingByKey())
        );

        System.out.println("\nTOP 20 MOST FREQUENT WORDS");

        for (int i = 0; i < Math.min(20, sorted.size()); i++) {
            System.out.println(sorted.get(i).getKey() + " : " +
                               sorted.get(i).getValue());
        }

        Path resultsFolder = Path.of(
            "/content/Multithreaded-Word-Frequency-Analyzer/results"
        );

        Files.createDirectories(resultsFolder);

        StringBuilder csv = new StringBuilder("Word,Frequency\n");

        for (Map.Entry<String, Integer> entry : sorted) {
            csv.append(entry.getKey())
               .append(",")
               .append(entry.getValue())
               .append("\n");
        }

        Files.writeString(
            resultsFolder.resolve("word_frequency.csv"),
            csv.toString()
        );

        String timingCsv =
            "Version,Average_Time_ms\n" +
            String.format(Locale.US, "Single-threaded,%.2f%n", singleAverage) +
            String.format(Locale.US, "Multithreaded,%.2f%n", multiAverage);

        Files.writeString(
            resultsFolder.resolve("performance.csv"),
            timingCsv
        );

        System.out.println("\nCSV files saved successfully!");
        System.out.println("Final results match: " +
                           singleResult.equals(multiResult));
    }
}
