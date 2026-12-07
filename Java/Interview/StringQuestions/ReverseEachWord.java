package Java.Interview.StringQuestions;

public class ReverseEachWord {
    public static void main(String[] args) {

        String sentence = "Hello, how are you? Nice. Nice to meet you";
        String separator = ", .?";

        StringBuilder wordReversed = new StringBuilder();
        StringBuilder sentenceReversed = new StringBuilder();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (separator.indexOf(ch) != -1) {
                sentenceReversed.append(wordReversed.reverse());
                wordReversed.setLength(0);
                sentenceReversed.append(ch);
            } else
                wordReversed.append(ch);
        }

        sentenceReversed.append(wordReversed.reverse());
        System.out.println(sentenceReversed);

        char[] chars = sentence.toCharArray();
        int start = 0;

        for (int i = 0; i <= chars.length; i++) {

            if (i == chars.length || separator.indexOf(chars[i]) != -1) {

                int left = start;
                int right = i - 1;

                while (left < right) {
                    char temp = chars[left];
                    chars[left++] = chars[right];
                    chars[right--] = temp;
                }

                start = i + 1;
            }
        }

        System.out.println(new String(chars));

    }
}
