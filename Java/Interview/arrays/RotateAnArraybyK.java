package Java.Interview.arrays;

import java.util.Arrays;

public class RotateAnArraybyK {

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }
    }

    // https://chatgpt.com/c/6b17d2d9-1fd8-83e8-9579-97085ee9c0fc
    public static void main(String[] args) {
        // Rotate an array by K positions.

        int[] arr1 = { 1, 2, 3, 4, 5, 6, 7 };
        int k = 3;
        int n = arr1.length;

        k = k % n;

        reverse(arr1, 0, n - 1);
        reverse(arr1, 0, k - 1);
        reverse(arr1, k, n - 1);

        System.out.println(Arrays.toString(arr1));
    }
}
