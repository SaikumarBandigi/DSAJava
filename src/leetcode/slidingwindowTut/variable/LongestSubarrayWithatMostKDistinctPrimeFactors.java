package leetcode.slidingwindowTut.variable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LongestSubarrayWithatMostKDistinctPrimeFactors {

    public static void main(String[] args) {

        int[] nums = {6, 12, 10};
        // 2,3     2,3   2,5
        int k = 2;

        int result = new LongestSubarrayWithatMostKDistinctPrimeFactors().longestSubarray(nums, k);

        System.out.println(result);
    }

    public int longestSubarray(int[] nums, int k) {

        Map<Integer, Integer> primeFreq = new HashMap<>();
        // 2 -> 3
        // 3-> 2
       // 5 -> 1

        int left = 0;
        int distinctPrimes = 0; // 2
        int maxLength = 0; //  1

        for (int right = 0; right < nums.length; right++) {

            // Add prime factors of nums[right]
            int[] primeFactors = getDistinctPrimeFactors(nums[right]); // 2,3
            for (int prime : primeFactors) {
                if (!primeFreq.containsKey(prime)) {
                    distinctPrimes++;
                }
                primeFreq.put(prime, primeFreq.getOrDefault(prime, 0) + 1);
            }

            // Shrink window if more than k distinct primes
            while (distinctPrimes > k) {
                int[] primeFactorss = getDistinctPrimeFactors(nums[left]);

                for (int prime : primeFactorss) {
                    int freq = primeFreq.get(prime);
                    if (freq == 1) {
                        primeFreq.remove(prime);
                        distinctPrimes--;
                    } else {
                        primeFreq.put(prime, freq - 1);
                    }
                }

                left++;
            }

            // Current window is valid
            int currentWindow = right - left + 1;
            if (currentWindow > maxLength) {
                maxLength = currentWindow;
            }
        }

        return maxLength;
    }

    // Returns DISTINCT prime factors of a number
    private int[] getDistinctPrimeFactors(int num) {
        List<Integer> factors = new ArrayList<>();

        for (int i = 2; i <= num; i++) {
            if (num % i == 0) {
                factors.add(i);
                while (num % i == 0) {
                    num = num / i;
                }
            }
        }

        return factors.stream().mapToInt(Integer::intValue).toArray();
    }


    // Separate method to find prime factors
    public static List<Integer> findPrimeFactors(int n) { // 6
        List<Integer> factors = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                factors.add(i);
                n = n / i;
            }
        }
        return factors;
    }

    int[] getDistinctPrimeFactorsOpti(int num) {
        List<Integer> factors = new ArrayList<>();
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                factors.add(i);
                while (num % i == 0) {
                    num = num / i;
                }
            }
        }
        // If num > 1, the remaining num itself is prime
        if (num > 1) {
            factors.add(num);
        }
        return factors.stream().mapToInt(Integer::intValue).toArray();
    }


}
