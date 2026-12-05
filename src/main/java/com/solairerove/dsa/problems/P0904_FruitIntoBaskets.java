package com.solairerove.dsa.problems;

import java.util.HashMap;
import java.util.Map;

public class P0904_FruitIntoBaskets {

    // time O(n), space O(1)
    public static int totalFruit(int[] fruits) {
        Map<Integer, Integer> freqs = new HashMap<>();
        int l = 0;
        int res = 0;
        for (int r = 0; r < fruits.length; r++) {
            freqs.merge(fruits[r], 1, Integer::sum);
            while (freqs.size() > 2) {
                freqs.merge(fruits[l++], -1, (a, b) -> a + b == 0 ? null : a + b);
            }
            res = Math.max(res, r - l + 1);
        }

        return res;
    }
}
