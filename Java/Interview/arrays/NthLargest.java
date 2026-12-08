package Java.Interview.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class NthLargest {

    public static void main(String[] args) {
        int[] input = { 9, 11, 8, 2, 7, 3, 6, 4, 5, 11, 9 };
        int n = 3;

        int nthLargest1 = Arrays.stream(input)
                .boxed()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(n - 1)
                .findFirst()
                .orElseThrow();

        System.out.println("Stream");
        System.out.println(nthLargest1);

        // TreeSet

        TreeSet<Integer> set = new TreeSet<>();

        for (int num : input) {
            set.add(num);

            if (set.size() > n) {
                set.pollFirst();
            }
        }

        if (set.size() == n) {
            System.out.println(set.first()); // 8
        }

    }

}
