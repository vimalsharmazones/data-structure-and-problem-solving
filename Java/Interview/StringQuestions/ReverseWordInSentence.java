package Java.Interview.StringQuestions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseWordInSentence {
    public static void main(String[] args) {
        // Reverse the order of words in a sentence.

        String str = "Reverse the order of words in a sentence";

        List<String> words = Arrays.asList(str.split("\\s+"));

        Collections.reverse(words);

        System.out.println(String.join(" ", words));

    }
}
