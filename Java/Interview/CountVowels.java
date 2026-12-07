package Java.Interview;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class CountVowels {
        public static void main(String[] args) {

                String[] words = { "SpringBoot", "Java", "aaee", "o", "e", "Microservices", "eeeeeeeeee", "Java8" };

                Map<Character, Long> map = Arrays.stream(words)
                                .flatMap((word) -> word.chars().mapToObj((ch) -> Character.toLowerCase((char) ch)))
                                .filter((ch) -> "aeiou".indexOf(ch) != -1)
                                .collect(
                                                Collectors.groupingBy(
                                                                ch -> ch,
                                                                Collectors.counting()));
                System.out.println(map);

                Arrays.stream(words)
                                .collect(Collectors.joining(""))
                                .chars()
                                .mapToObj((ch) -> (char) ch)
                                .filter((ch) -> "aeiou".indexOf(ch) != -1)
                                .collect(Collectors.groupingBy((ch) -> ch, Collectors.counting()));

        }
}
