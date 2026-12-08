package Java.Interview.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class FindDuplicate {
    public static void main(String[] args) {
        // Find duplicate elements in an array

        int[] input = { 1, 6, 9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3, 6, 7, 9 };
        Set<Integer> set0 = new HashSet<>();

        Integer[] duplicateItems0 = Arrays.stream(input)
                .boxed()
                .filter(num -> !set0.add(num))
                .distinct()
                .toArray(Integer[]::new);

        System.out.println(Arrays.toString(duplicateItems0));

        // Loop
        List<Integer> list = new LinkedList<>();
        Set<Integer> set = new HashSet<>();

        for (int num : input) {
            if (set.add(num) == false) {
                list.add(num);
            }
        }

        Integer[] duplicateItems1 = list.stream().distinct().toArray(Integer[]::new);

        System.out.println(Arrays.toString(duplicateItems1));

    }
}
