package leetcode.stringconcept;

public class Example {

    public static void main(String[] args) {
        int num = 123;
        System.out.println(new Example().revNumber(num));
    }

    int revNumber(int num) {

        int rev = 0;

        while (num != 0) {
            int leftLastDigit = num % 10;
            rev = rev * 10 + leftLastDigit;
            num = num / 10;
        }
        return rev;
    }

}
