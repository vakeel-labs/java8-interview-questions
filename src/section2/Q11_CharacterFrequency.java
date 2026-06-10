package section2;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Count frequency of each character — use chars(), mapToObj, groupingBy + counting()
public class Q11_CharacterFrequency {

    public static void main(String[] args) {

        String input = "banana";
        // Expected: {b=1, a=3, n=2}

        Map<Character, Long> collect = input.chars()
                .mapToObj(x -> (char) x)
                .collect(Collectors.groupingBy(x->x, Collectors.counting()));
        System.out.println(collect);

    }
}
