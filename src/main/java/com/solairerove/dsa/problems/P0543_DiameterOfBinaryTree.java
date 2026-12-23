package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

public class P0543_DiameterOfBinaryTree {

    record Info(int height, int diameter) {

    }

    // time O(n), space O(h)
    public static int diameterOfBinaryTree(TreeNode root) {
        return dfs(root).diameter;
    }

    private static Info dfs(TreeNode node) {
        if (node == null) {
            return new Info(0, 0);
        }

        Info l = dfs(node.left);
        Info r = dfs(node.right);

        int height = 1 + Math.max(l.height, r.height);
        int diameter = Math.max(l.height + r.height, Math.max(l.diameter, r.diameter));

        return new Info(height, diameter);
    }
}
