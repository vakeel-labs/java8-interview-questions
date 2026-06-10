package section2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

// Find first non-repeated character — use LinkedHashMap to preserve insertion order, filter count == 1
public class Q12_FirstNonRepeatedCharacter {

    public static void main(String[] args) {

        String input1 = "swiss";
        // s=3, w=1, i=1 — first non-repeated is 'w'
        // Expected: w

        String input2 = "aabbcc";
        // Expected: no non-repeated character found

        Optional<Character> first = input2.chars()
                .mapToObj(x -> (char) x)
                .collect(Collectors.groupingBy(x -> x, LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() == 1)
                .map(x -> x.getKey())
                .findFirst();
        System.out.println(first);


    }
}
