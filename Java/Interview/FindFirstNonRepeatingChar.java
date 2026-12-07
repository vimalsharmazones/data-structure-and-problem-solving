package Java.Interview;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FindFirstNonRepeatingChar {
    public static void main(String[] args) {
        String word = "swiss";

        FirstNonRepeating firstNonRepeating = new FirstNonRepeating();

        firstNonRepeating.usingStream(word);
        firstNonRepeating.usingStreamNHashMap(word);

        int[] frequency = new int[26];

        for (char ch : word.toCharArray()) {
            frequency[ch - 'a']++;
        }

        for (char ch : word.toCharArray()) {
            if (frequency[ch - 'a'] == 1) {
                System.out.println(ch);
                break;
            }
        }

    }
}

class FirstNonRepeating {

    public void usingStream(String str) {

        Map<Character, Long> map = str.chars().mapToObj(ch -> (char) ch)
                .collect(
                        Collectors.groupingBy(
                                ch -> ch,
                                LinkedHashMap::new,
                                Collectors.counting()));

        for (Map.Entry<Character, Long> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                System.out.println("Firstttt: " + entry.getKey());
                break;
            }
        }

    }

    public void usingStreamNHashMap(String str) {

        Map<Character, Long> map = str.chars()
                .mapToObj(ch -> (char) ch)
                .collect(
                        Collectors.groupingBy(
                                ch -> ch,
                                Collectors.counting()));

        for (char ch : str.toCharArray()) {
            if (map.get(ch) == 1) {
                System.out.println("First :" + ch);
                break;
            }
        }

    }

}