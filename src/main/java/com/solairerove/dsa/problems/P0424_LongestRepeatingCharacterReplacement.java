package com.solairerove.dsa.problems;

import java.util.HashMap;
import java.util.Map;

public class P0424_LongestRepeatingCharacterReplacement {

    // time O(n), space O(1)
    public static int characterReplacement(String s, int k) {
        int[] cnt = new int[26];
        int l = 0;
        int maxF = 0;
        for (int r = 0; r < s.length(); r++) {
            maxF = Math.max(maxF, ++cnt[s.charAt(r) - 'A']);

            while ((r - l + 1) - maxF > k) {
                cnt[s.charAt(l++) - 'A']--;
            }
        }

        return s.length() - l;
    }

    // time O(n), space O(n)
    public static int characterReplacementMap(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        int l = 0, r = 0;
        int res = 0, maxFreq = 0;
        while (r < s.length()) {
            freq.merge(s.charAt(r), 1, Integer::sum);
            maxFreq = Math.max(maxFreq, freq.get(s.charAt(r)));

            while ((r - l + 1) - maxFreq > k) {
                freq.put(s.charAt(l), freq.get(s.charAt(l)) - 1);
                l++;
            }
            res = Math.max(res, r - l + 1);
            r++;
        }

        return res;
    }
}
