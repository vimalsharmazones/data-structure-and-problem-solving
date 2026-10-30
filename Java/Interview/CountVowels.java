package Java.Interview;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class CountVowels {
        public static void main(String[] args) {

                String[] words = { "SpringBoot", "Java", "aaee", "o", "e", "Microservices", "eeeeeeeeee", "Java8" };

                Map<Character, Long> map = Arrays.asList(words).stream()
                                .flatMap((word) -> word.chars().mapToObj((ch) -> Character.toLowerCase((char) ch)))
                                .filter((ch) -> "aeiou".indexOf(ch) != -1)
                                .collect(
                                                Collectors.groupingBy(
                                                                ch -> ch,
                                                                Collectors.counting()));
                System.out.println(map);

                // Advantages
                // - Avoids creating an intermediate concatenated string.
                // - Processes characters directly from individual words.
                // - Expresses the transformation naturally using flatMap().

                Arrays.asList(words).stream()
                                .collect(Collectors.joining(""))
                                .chars()
                                .mapToObj((ch) -> (char) ch)
                                .filter((ch) -> "aeiou".indexOf(ch) != -1)
                                .collect(Collectors.groupingBy((ch) -> ch, Collectors.counting()));

                // Disadvantages
                // - Creates an intermediate concatenated String.
                // - Requires additional memory for that string.
                // - The concatenation is unnecessary when the goal is simply to count
                // characters.
        }
}
