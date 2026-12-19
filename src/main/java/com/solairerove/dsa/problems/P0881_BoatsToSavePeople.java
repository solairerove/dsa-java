package com.solairerove.dsa.problems;

import java.util.Arrays;

public class P0881_BoatsToSavePeople {

    // time O(n*log(n)), space O(log(n))
    public static int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int l = 0, r = people.length - 1;
        int res = 0;
        while (l <= r) {
            if (people[l] + people[r] <= limit) l++;
            r--;
            res++;
        }

        return res;
    }

    // time O(n + limit), space O(limit)
    public static int numRescueBoatsCountingSort(int[] people, int limit) {
        int[] cnt = new int[limit + 1];
        for (int p : people) {
            cnt[p]++;
        }

        int i = 0;
        for (int j = 0; j < cnt.length; j++) {
            while (cnt[j]-- > 0) {
                people[i++] = j;
            }
        }

        int res = 0, l = 0, r = people.length - 1;
        while (l <= r) {
            if (people[l] + people[r] <= limit) l++;
            r--;
            res++;
        }

        return res;
    }
}
