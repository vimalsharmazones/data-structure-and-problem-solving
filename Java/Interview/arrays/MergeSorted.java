
package Java.Interview.arrays;

import java.util.Arrays;

public class MergeSorted {
    public static void main(String[] args) {

        // Merge two sorted arrays.
        int[] arr1 = { 1, 3, 5, 7, 9, 11 };
        int[] arr2 = { 2, 4, 5, 6, 8, 10, 12, 14 };

        int[] array = new int[arr1.length + arr2.length];

        int i1 = 0;
        int i2 = 0;
        int i = 0;

        while (i1 < arr1.length && i2 < arr2.length) {

            if (arr1[i1] < arr2[i2]) {
                array[i++] = arr1[i1++];
            } else {
                array[i++] = arr2[i2++];
            }
        }

        while (i1 < arr1.length) {
            array[i++] = arr1[i1++];
        }

        while (i2 < arr2.length) {
            array[i++] = arr2[i2++];
        }

        System.out.println(Arrays.toString(array));

    }
}
