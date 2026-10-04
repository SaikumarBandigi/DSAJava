package leetcode.binarySearchTut;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindTargetIndicesAfterSortingArray {

    public static void main(String[] args) {

        int[] nums = {1, 2, 5, 2, 3};
        int target = 2;

        FindTargetIndicesAfterSortingArray obj =
                new FindTargetIndicesAfterSortingArray();

        // Linear Search
        List<Integer> linearResult =
                obj.targetIndicesLinearSearch(nums, target);

        System.out.println("Linear Search:");
        for (int index : linearResult) {
            System.out.println(index);
        }

        // Binary Search
        List<Integer> binaryResult =
                obj.targetIndicesBinarySearch(nums, target);

        System.out.println("Binary Search:");
        for (int index : binaryResult) {
            System.out.println(index);
        }
    }

    // --------------------------------------------------
    // Approach 1: Sorting + Linear Search
    // --------------------------------------------------

    public List<Integer> targetIndicesLinearSearch(int[] nums, int target) {

        Arrays.sort(nums);

        // Example:
        // Original: 1 2 5 2 3
        // Sorted:   1 2 2 3 5

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                list.add(i);
            }
        }

        return list;
    }

    // --------------------------------------------------
    // Approach 2: Sorting + Binary Search
    // --------------------------------------------------

    public List<Integer> targetIndicesBinarySearch(int[] nums, int target) {

        Arrays.sort(nums);

        // Example:
        // 1 2 2 3 5

        List<Integer> list = new ArrayList<>();

        // Find first occurrence
        int first = findFirst(nums, target);

        // Find last occurrence
        int last = findLast(nums, target);

        // Target does not exist
        if (first == -1) {
            return list;
        }

        // Add all indices from first to last
        for (int i = first; i <= last; i++) {
            list.add(i);
        }

        return list;
    }

    // --------------------------------------------------
    // Find First Occurrence
    // --------------------------------------------------

    private int findFirst(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        int answer = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {

                // Target found
                answer = mid;

                // But there may be another target
                // on the left side
                right = mid - 1;

            } else if (nums[mid] < target) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return answer;
    }

    // --------------------------------------------------
    // Find Last Occurrence
    // --------------------------------------------------

    private int findLast(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        int answer = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {

                // Target found
                answer = mid;

                // But there may be another target
                // on the right side
                left = mid + 1;

            } else if (nums[mid] < target) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return answer;
    }
}