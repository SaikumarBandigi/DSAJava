package leetcode.HeapPriorityQueue;

import java.util.*;
/*

The problem's required ordering is:
Higher frequency first
If frequency is same → alphabetically smaller first

 */
public class TopKFrequentWords {

    public static void main(String[] args) {
        String[] words = {"i", "love", "i", "love"};
        int k = 2;
        System.out.println(new TopKFrequentWords().topKFrequent(words, k));
    }

    public List<String> topKFrequent(String[] words, int k) {

        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        PriorityQueue<String> pq = new PriorityQueue<>(new WordComparator(map));

        // Step 3: Add all words to heap
        for (String word : map.keySet()) {
            pq.offer(word);
            // Keep only K elements
            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Step 4: Build result
        List<String> result = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            result.add(pq.poll());
        }

        // Heap gives smallest priority first,
        // so reverse it
        Collections.reverse(result);

        return result;
    }

}

class WordComparator implements Comparator<String> {

    private Map<String, Integer> freq;

    public WordComparator(Map<String, Integer> freq) {
        this.freq = freq;
    }

    @Override
    public int compare(String a, String b) {

        // 1. Lower frequency → higher priority
        if (!freq.get(a).equals(freq.get(b))) {
            return freq.get(a) - freq.get(b);
        }

        // 2. Same frequency:
        // Lexicographically larger word → higher priority to remove first
        return b.compareTo(a);
    }
}