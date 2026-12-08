package Java.Interview.arrays;

import java.util.Arrays;

public class FindMissingNumber {
    public static void main(String[] args) {
        // Find the missing number in an array containing numbers from 1 to N.

        int[] input = { 3, 7, 1, 9, 2, 8, 4, 10, 6 };
        int n = 10;

        Arrays.sort(input);
        int missing = n;

        for (int i = 0; i < input.length; i++) {
            if (input[i] != i + 1) {
                missing = i + 1;
                break;
            }
        }

        System.out.println("Missing: " + missing);

    }
}
