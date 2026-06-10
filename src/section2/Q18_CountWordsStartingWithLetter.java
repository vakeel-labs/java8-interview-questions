package section2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Count strings starting with a given letter (case-insensitive) — use filter + count()
public class Q18_CountWordsStartingWithLetter {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Alice", "Bob", "Anna", "Charlie", "alex", "David", "Amelia");
        char letter = 'A';
        // Expected: 4  (Alice, Anna, alex, Amelia)
        List<String> collect = names.stream()
                .filter(x -> Character.toLowerCase(x.charAt(0)) == Character.toLowerCase(letter))
                .collect(Collectors.toList());
        System.out.println(collect);


    }
}
