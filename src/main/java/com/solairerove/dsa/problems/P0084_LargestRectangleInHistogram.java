package com.solairerove.dsa.problems;

import java.util.ArrayDeque;
import java.util.Deque;

public class P0084_LargestRectangleInHistogram {

    // time O(n), space O(n)
    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<int[]> dq = new ArrayDeque<>();
        dq.push(new int[] {-1, -1});
        int res = 0;
        for (int i = 0; i <= n; i++) {
            int h = i == n ? 0 : heights[i];
            while (h < dq.peek()[0]) {
                int height = dq.pop()[0];
                int width = i - dq.peek()[1] - 1;
                res = Math.max(res, height * width);
            }
            dq.push(new int[] {h, i});
        }

        return res;
    }

    // time O(n), space O(n)
    public static int largestRectangleAreaArray(int[] heights) {
        int n = heights.length;
        int[] stack = new int[n + 2];
        int top = 0;
        stack[0] = -1;

        int res = 0;
        for (int i = 0; i <= n; i++) {
            int h = i == n ? 0 : heights[i];
            while (top > 0 && heights[stack[top]] >= h) {
                int height = heights[stack[top--]];
                int width = i - stack[top] - 1;
                res = Math.max(res, height * width);
            }
            stack[++top] = i;
        }

        return res;
    }
}
