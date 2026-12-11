package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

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
}
