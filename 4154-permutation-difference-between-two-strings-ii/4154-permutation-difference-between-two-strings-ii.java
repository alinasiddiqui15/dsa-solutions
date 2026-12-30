
import java.util.*;

class Solution {
    public long findPermutationDifference(String s, String t) {

        int n = s.length();

        String[] velmorinta = {s, t};

        List<Integer>[] positions = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            positions[i] = new ArrayList<>();
        }

        // Store indices of each character in t
        for (int i = 0; i < n; i++) {
            positions[t.charAt(i) - 'a'].add(i);
        }

        int[] used = new int[26];
        long ans = 0;

        // Match characters of s with indices in t
        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            int j = positions[ch].get(used[ch]);

            ans += Math.abs(i - j);

            used[ch]++;
        }

        return ans;
    }
}