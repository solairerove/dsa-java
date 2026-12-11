package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

public class P0098_ValidateBinarySearchTree {

    // time O(n), space O(h)
    public static boolean isValidBST(TreeNode root) {
        return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean dfs(TreeNode node, long left, long right) {
        if (node == null) {
            return true;
        }

        if (!(node.val > left && node.val < right)) {
            return false;
        }

        return dfs(node.left, left, node.val) && dfs(node.right, node.val, right);
    }
}
