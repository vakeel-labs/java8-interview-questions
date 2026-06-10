package section4;

import java.util.Arrays;
import java.util.List;

// Count total words using parallelStream() — use mapToLong(s -> s.split("\\s+").length).sum()
public class Q37_ParallelStreamWordCount {

    public static void main(String[] args) {

        List<String> sentences = Arrays.asList(
            "Java 8 introduced the Stream API",
            "Lambda expressions make code concise",
            "Parallel streams use ForkJoinPool",
            "Collectors provide powerful aggregation",
            "Optional eliminates NullPointerException"
        );
        // sequential count and parallel count must produce the same result
        // Expected: 23

        int sum = sentences.stream()
                .mapToInt(s -> s.split(" ").length)
                .sum();
        System.out.println(sum);
        int sum1 = sentences.parallelStream()
                .mapToInt(s -> s.split(" ").length)
                .sum();
        System.out.println(sum1);
    }
}

/*
Parallel Stream Word Count — Internal Working
Sequential Flow
sentences.stream()
    ↓
[s1] → split → count=5
[s2] → split → count=6     ← one by one, single thread
[s3] → split → count=7
[s4] → split → count=5
                ↓
            sum = 23

Parallel Flow
sentences.parallelStream()
         ↓
    ForkJoinPool splits list
    ┌─────────────┬─────────────┐
  [s1,s2]       [s3,s4]     ← 2 chunks (threads)
    ↓               ↓
  5+6=11          7+5=12
    └──────┬────────┘
         11+12 = 23         ← combiner merges results


 */