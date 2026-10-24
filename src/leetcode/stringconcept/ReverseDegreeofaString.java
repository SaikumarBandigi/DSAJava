    package leetcode.stringconcept;

    import java.util.HashMap;
    import java.util.Map;

    public class ReverseDegreeofaString {

        public static void main(String[] args) {

            String s = "abc";
            System.out.println(new ReverseDegreeofaString().reverseDegree(s));
        }

        public int reverseDegree(String s) {
            int sum = 0;

            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);

                int reverseAlphabetIndex = 'z' - ch + 1;
                int stringIndex = i + 1;

                sum += reverseAlphabetIndex * stringIndex;
            }

            return sum;
        }


    }
