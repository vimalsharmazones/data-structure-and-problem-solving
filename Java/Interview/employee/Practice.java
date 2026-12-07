package Java.Interview.employee;

import java.util.HashSet;
import java.util.Set;

public class Practice {
        public static void main(String[] args) {

                int[] input = { 4, 7, 12, 15, 18, 21, 25, 30 };
                int target = 33;

                Set<Integer> set = new HashSet<>();

                int first;
                int second;

                for (int i = 0; i < input.length; i++) {
                        first = input[i];
                        second = target - first;

                        if (set.contains(second)) {
                                System.out.println(first + " + " + second + " = " + target);
                                break;
                        }

                        set.add(first);
                }

        }

}
