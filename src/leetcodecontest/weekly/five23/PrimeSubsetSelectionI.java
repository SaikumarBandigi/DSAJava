
package leetcodecontest.weekly.five23;

import java.util.ArrayList;
import java.util.List;

public class PrimeSubsetSelectionI {

    public static void main(String[] args) {
        int n = 15;
        int s = 15;

        System.out.println(new PrimeSubsetSelectionI().maxPrimes(n, s));
    }

    public List<Integer> maxPrimes(int n, int s) {

        List<Integer> res = new ArrayList<>();
        List<List<Integer>> selectedPrimes = new ArrayList<>();

        List<Integer> primes = new ArrayList<>();

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }

        int left = 0;
        int sum = 0;

        for (int right = 0; right < primes.size(); right++) {
            sum += primes.get(right);

            while (sum > s && left <= right) {
                sum -= primes.get(left);
                left++;
            }

            List<Integer> list = new ArrayList<>();

            for (int i = left; i <= right; i++) {
                list.add(primes.get(i));
            }

            if (!list.isEmpty()) {
                selectedPrimes.add(list);
            }
        }

        int maxSum = Integer.MIN_VALUE;
        List<Integer> maxList = new ArrayList<>();

        for (List<Integer> listt : selectedPrimes) {
            int csum = 0;

            for (int num : listt) {
                csum += num;
            }

            if (csum > maxSum) {
                maxSum = csum;
                maxList = listt;
            }
        }

        res = maxList;
        return res;
    }

    boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
