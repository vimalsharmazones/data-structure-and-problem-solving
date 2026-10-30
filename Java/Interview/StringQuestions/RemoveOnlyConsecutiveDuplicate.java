package Java.Interview.StringQuestions;

public class RemoveOnlyConsecutiveDuplicate {
    public static void main(String[] args) {
        String input = "aabbcc";
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);

            if (i == input.length() - 1 || currentChar != input.charAt(i + 1)) {
                sb.append(currentChar);
            }
        }

        System.out.println(sb);
    }
}
