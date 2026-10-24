package accelmindsTut.ppt.dp1Tut;

public class FibonacciUsingDP {

    public static void main(String[] args) {

        int[] nums = {3, 4, 2};
        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }
        int[] points = new int[max + 1];
        for (int num : nums) {
            points[num] += num;
        }
        int[] dp = new int[max + 1];
        dp[0] = 0;

        if (max >= 1) {
            dp[1] = points[1];
        }
        for (int i = 2; i <= max; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + points[i]);
        }
        System.out.println(dp[max]);

    }
}




