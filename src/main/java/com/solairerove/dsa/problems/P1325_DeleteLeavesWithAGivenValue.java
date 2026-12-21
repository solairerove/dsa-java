package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

public class P1325_DeleteLeavesWithAGivenValue {

    // time O(n), space O(h)
    public static TreeNode removeLeafNodes(TreeNode root, int target) {
        return dfs(root, target);
    }

    private static TreeNode dfs(TreeNode node, int target) {
        if (node == null) {
            return null;
        }

        node.left = dfs(node.left, target);
        node.right = dfs(node.right, target);

        if (node.left == null && node.right == null && node.val == target) {
            return null;
        }

        return node;
    }
}
