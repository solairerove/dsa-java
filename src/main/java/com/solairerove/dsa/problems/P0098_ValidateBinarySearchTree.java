package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

public class P0098_ValidateBinarySearchTree {

    // time O(n), space O(h)
    public static boolean isValidBST(TreeNode root) {
        return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean dfs(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }

        if (node.val <= min || node.val >= max) {
            return false;
        }

        return dfs(node.left, min, node.val) && dfs(node.right, node.val, max);
    }

    private record Info(TreeNode node, Long left, Long right) {

    }

    // time O(n), space O(w)
    public static boolean isValidBSTBfs(TreeNode root) {
        if (root == null) {
            return true;
        }

        Deque<Info> dq = new ArrayDeque<>();
        dq.offer(new Info(root, Long.MIN_VALUE, Long.MAX_VALUE));
        while (!dq.isEmpty()) {
            Info curr = dq.poll();
            TreeNode node = curr.node();
            long left = curr.left();
            long right = curr.right();

            if (!(node.val > left && node.val < right)) {
                return false;
            }

            if (node.left != null) {
                dq.offer(new Info(node.left, left, (long) node.val));
            }

            if (node.right != null) {
                dq.offer(new Info(node.right, (long) node.val, right));
            }
        }

        return true;
    }
}
