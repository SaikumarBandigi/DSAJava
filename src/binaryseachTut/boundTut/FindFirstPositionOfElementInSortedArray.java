package binaryseachTut.boundTut;

public class FindFirstPositionOfElementInSortedArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3, 4, 5};
        int target = 3;
        int firstPosition = new FindFirstPositionOfElementInSortedArray().findFirstPosition(arr, target);
        System.out.println(firstPosition);
    }

    int findFirstPosition(int[] arr, int target) {
        int left = 0;
        int right = arr.length;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                ans = mid;
                right = mid - 1;
            } else if (target > arr[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

}
