package leetcodecontest.weekly.five30;

import java.util.HashSet;
import java.util.Set;

public class FindtheMirrorException {
    public static void main(String[] args) {
        int[] nums = new int[]{19, 18, 18, 18, 91};

        int res = new FindtheMirrorException().findMirrorException(nums);
        System.out.println(res);
    }

    public int findMirrorException(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int answer = -1;

        for (int num : set) {
            int revsered = rev(num);
            if (!set.contains(revsered)) {
                answer = num;
            }
        }
        return answer;
    }

    int rev(int num) {
        int reverse = 0; // 3

        while (num > 0) {  //
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        return reverse;
    }
}
