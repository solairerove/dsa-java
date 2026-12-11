package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

public class P1448_CountGoodNodesInBinaryTree {

    // time O(n), space O(h)
    public static int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }

    private static int dfs(TreeNode node, int maxVal) {
        if (node == null) {
            return 0;
        }

        int res = (node.val >= maxVal) ? 1 : 0;
        maxVal = Math.max(maxVal, node.val);
        res += dfs(node.left, maxVal);
        res += dfs(node.right, maxVal);

        return res;
    }

    record Pair(TreeNode node, Integer val) {

    }

    // time O(n), space O(n)
    public static int goodNodesBfs(TreeNode root) {
        int res = 0;
        Deque<Pair> dq = new ArrayDeque<>();
        dq.offer(new Pair(root, Integer.MIN_VALUE));
        while (!dq.isEmpty()) {
            Pair pair = dq.poll();
            TreeNode node = pair.node();
            int maxVal = pair.val();
            if (node.val >= maxVal) {
                res++;
            }

            if (node.left != null) {
                dq.offer(new Pair(node.left, Math.max(maxVal, node.val)));
            }

            if (node.right != null) {
                dq.offer(new Pair(node.right, Math.max(maxVal, node.val)));
            }
        }

        return res;
    }
}
