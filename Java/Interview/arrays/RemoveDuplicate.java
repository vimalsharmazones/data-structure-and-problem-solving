package Java.Interview.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {
    public static void main(String[] args) {

        int[] input = { 1, 6, 9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3, 6, 7, 9 };

        Set<Integer> set = new HashSet<>();

        for (int num : input) {
            set.add(num);
        }

        Integer[] uniqueItems1 = set.toArray(Integer[]::new);

        System.out.println(Arrays.toString(uniqueItems1));

        // Stream

        Integer[] uniqueItems2 = Arrays.stream(input)
                .boxed()
                .distinct()
                .toArray(Integer[]::new);

        System.out.println(Arrays.stream(uniqueItems2));
    }
}
