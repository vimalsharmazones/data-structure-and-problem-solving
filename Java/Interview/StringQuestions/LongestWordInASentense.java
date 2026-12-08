package Java.Interview.StringQuestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class LongestWordInASentense {

    public static void main(String[] args) {
        // Find the longest word in a sentence.

        String sentence = "Group employees by department and filter employees earning more than";

        String longestWord = Arrays.stream(sentence.split(" "))
                .max(Comparator.comparingInt(word -> word.length()))
                .orElse("");

        System.out.println(longestWord);

        // Using Loop
        String longestWord2 = "";
        for (String word : sentence.split(" ")) {
            if (longestWord2.length() < word.length()) {
                longestWord2 = word;
            }
        }

        System.out.println(longestWord2);
    }
}
