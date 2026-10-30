package Java.Interview.StringQuestions;

public class ReverseEachWord {
    public static void main(String[] args) {

        String str = "Hello, how are you? Nice. Nice to meet you";

        StringBuilder sb = new StringBuilder();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (",. ?".indexOf(ch) != -1) {
                sb.append(word.reverse());
                word.setLength(0);
                sb.append(ch);
            } else {
                word.append(ch);
            }
        }

        sb.append(word.reverse());

        System.out.println(sb.toString());

    }
}
