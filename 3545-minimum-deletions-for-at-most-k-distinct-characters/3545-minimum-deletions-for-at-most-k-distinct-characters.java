import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int deletions = 0;

        for (int i = 0; i < 26 && distinct > k; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                distinct--;
            }
        }

        return deletions;
    }
}