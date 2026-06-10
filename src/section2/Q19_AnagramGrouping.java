package section2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Group anagrams — use groupingBy(s -> sorted chars of s as signature key)
public class Q19_AnagramGrouping {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");
        // sort each word's chars to get the key: "eat" -> "aet", "tea" -> "aet"
        // Expected: {aet=[eat, tea, ate], ant=[tan, nat], abt=[bat]}

        Map<String, List<String>> collect = words.stream()
                .collect(Collectors.groupingBy(x -> {

                    char[] charArray = x.toCharArray();
                    Arrays.sort(charArray);
                    return new String(charArray);
                }));
        System.out.println(collect);

    }
}
