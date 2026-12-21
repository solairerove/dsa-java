package com.solairerove.dsa.problems;

public class P0912_SortAnArray {

    // time O(n * log(n)), space O(n)
    public static int[] sortArray(int[] nums) {
        int n = nums.length;
        sort(nums, new int[n], 0, n);

        return nums;
    }

    private static void sort(int[] arr, int[] temp, int l, int r) {
        if (r - l < 2) {
            return;
        }

        int mid = (l + r) >>> 1;
        sort(arr, temp, l, mid);
        sort(arr, temp, mid, r);
        merge(arr, temp, l, mid, r);
    }

    private static void merge(int[] arr, int[] temp, int l, int mid, int r) {
        System.arraycopy(arr, l, temp, l, r - l);

        int i = l;
        int j = mid;
        int idx = l;
        while (i < mid && j < r) {
            if (temp[i] <= temp[j]) {
                arr[idx++] = temp[i++];
            } else {
                arr[idx++] = temp[j++];
            }
        }

        while (i < mid) {
            arr[idx++] = temp[i++];
        }

        while (j < r) {
            arr[idx++] = temp[j++];
        }
    }
}
