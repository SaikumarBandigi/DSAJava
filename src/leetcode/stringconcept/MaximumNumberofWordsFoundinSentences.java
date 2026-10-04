package leetcode.stringconcept;

public class MaximumNumberofWordsFoundinSentences {

    public static void main(String[] args) {
        String[] sentences = {"alice and bob love leetcode", "i think so too", "this is great thanks very much"};
        System.out.println(new MaximumNumberofWordsFoundinSentences().mostWordsFound(sentences));
    }

    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        int n = sentences.length;

        for (String sentence : sentences) {
            String[] arr = sentence.split(" ");
            int currentWords = arr.length;
            if (currentWords > maxWords) {
                maxWords = currentWords;
            }
        }
        return maxWords;
    }

}
