import java.util.*;

public class Main {
    static void reverse_array(int arr[], int start, int d) {
        int right = start;
        int left = d;

        while (right < left) {
            int temp = arr[right];
            arr[right] = arr[left];
            arr[left] = temp;
            right++;
            left--;
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int d = 8;

        if (d > arr.length) {
            d = d % arr.length - 1;
        }

        reverse_array(arr, 0, d);
        reverse_array(arr, d + 1, arr.length - 1);
        reverse_array(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
}
