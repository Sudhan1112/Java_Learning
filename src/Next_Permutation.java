import java.util.*;

public class Next_Permutation {

    // Function to generate the next permutation in-place
    public static void nextPermutation(int[] arr) {
        int n = arr.length;

        // 1. Find pivot (first decreasing from right)
        int i = n - 2;
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // 2. If pivot exists, find rightmost successor
        if (i >= 0) {
            int j = n - 1;
            while (arr[j] <= arr[i]) {
                j--;
            }
            swap(arr, i, j);
        }

        // 3. Reverse suffix
        reverse(arr, i + 1, n - 1);
    }

    // Helper: swap two elements
    public static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    // Helper: reverse subarray
    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            swap(arr, left++, right--);
        }
    }

    public static void main(String[] args) {
        int arr[] = {5, 3, 2, 1, 4};
        nextPermutation(arr);
        System.out.println(Arrays.toString(arr));
    }
}
