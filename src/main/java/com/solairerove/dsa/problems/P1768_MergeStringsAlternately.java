package com.solairerove.dsa.problems;

public class P1768_MergeStringsAlternately {

    // time O(n + m), space O(n + m)
    public static String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int l = 0, r = 0;
        while (l < word1.length() && r < word2.length()) {
            sb.append(word1.charAt(l++));
            sb.append(word2.charAt(r++));
        }

        sb.append(word1.substring(l));
        sb.append(word2.substring(r));

        return sb.toString();
    }

    // time O(n + m), space O(n + m)
    public static String mergeAlternatelyArray(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        char[] arr = new char[m + n];
        int idx = 0;
        for (int i = 0; i < Math.max(m, n); i++) {
            if (i < m) {
                arr[idx++] = word1.charAt(i);
            }

            if (i < n) {
                arr[idx++] = word2.charAt(i);
            }
        }

        return String.valueOf(arr);
    }
}
