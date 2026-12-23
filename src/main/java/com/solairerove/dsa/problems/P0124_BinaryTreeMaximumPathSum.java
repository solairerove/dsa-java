package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

public class P0124_BinaryTreeMaximumPathSum {

    private static int best;

    // time O(n), space O(h)
    public static int maxPathSum(TreeNode root) {
        best = root.val;
        dfs(root);

        return best;
    }

    private static int dfs(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int l = Math.max(0, dfs(node.left));
        int r = Math.max(0, dfs(node.right));
        best = Math.max(best, node.val + l + r);

        return node.val + Math.max(l, r);
    }
}
