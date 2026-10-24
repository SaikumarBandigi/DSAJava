package sortingtTutorial.bubbleSort;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] arr = {3, 8, 5, 1, 2};
        new Main().bubbleSortTech(arr);
        System.out.println(Arrays.toString(arr));

    }

    void bubbleSortTech(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

}
