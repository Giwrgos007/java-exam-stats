import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class ExamStats {
    record Result(String center, String language, int score) {
        boolean passed() { return score >= 60; }
    }

    static Result parse(String line) {
        String[] p = line.split(",");
        if (p.length != 3) throw new IllegalArgumentException("Λάθος γραμμή: " + line);
        int score = Integer.parseInt(p[2].trim());
        if (score < 0 || score > 100) throw new IllegalArgumentException("Βαθμός εκτός ορίων: " + line);
        return new Result(p[0].trim(), p[1].trim(), score);
    }

    static Map<String, DoubleSummaryStatistics> byLanguage(List<Result> results) {
        return results.stream().collect(Collectors.groupingBy(
                Result::language, TreeMap::new, Collectors.summarizingDouble(Result::score)));
    }

    static double passRate(List<Result> results) {
        return results.isEmpty() ? 0 : 100.0 * results.stream().filter(Result::passed).count() / results.size();
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "results.csv");
        List<Result> results = Files.readAllLines(file, StandardCharsets.UTF_8).stream()
                .skip(1).filter(l -> !l.isBlank()).map(ExamStats::parse).toList();
        byLanguage(results).forEach((language, s) -> System.out.printf(
                "%s: %d %s, μέσος όρος %.1f%n", language, s.getCount(),
                s.getCount() == 1 ? "υποψήφιος" : "υποψήφιοι", s.getAverage()));
        System.out.printf("Ποσοστό επιτυχίας: %.1f%%%n", passRate(results));
    }
}
