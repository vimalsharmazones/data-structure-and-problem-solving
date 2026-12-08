package Java.Interview.StringQuestions;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Practice {

    public static void main(String[] args) {

        // Find the second-largest distinct element in an array.

        int[] input = { 9, 11, 8, 2, 7, 3, 6, 4, 5 };

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < input.length; i++) {
            int num = input[i];
            if (largest < num) {
                secondLargest = largest;
                largest = num;
            } else if (num < largest && secondLargest < num) {
                secondLargest = num;
            }
        }

        System.out.println(secondLargest);
    }
}
