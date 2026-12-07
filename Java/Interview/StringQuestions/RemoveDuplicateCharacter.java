package Java.Interview.StringQuestions;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateCharacter {

    public static void main(String[] args) {

        // Remove duplicate characters while preserving the original order.

        String str = "abcabcdefdefijklmnomno";

        StringBuilder sb = new StringBuilder();
        Set<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (set.add(ch)) {
                sb.append(ch);
            }
        }

        System.out.println(sb);

        // Stream approach

        String output = str.chars()
                .distinct()
                .mapToObj(ch -> String.valueOf((char) ch))
                .collect(
                        Collectors.joining());
        System.out.println(output);

    }

}
