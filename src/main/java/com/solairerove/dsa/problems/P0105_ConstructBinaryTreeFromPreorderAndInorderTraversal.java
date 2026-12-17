package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

public class P0105_ConstructBinaryTreeFromPreorderAndInorderTraversal {

    private static int preIdx;
    private static int inIdx;

    // time O(n), space O(n)
    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        preIdx = 0;
        inIdx = 0;

        return dfs(preorder, inorder, Integer.MAX_VALUE);
    }

    private static TreeNode dfs(int[] preorder, int[] inorder, int limit) {
        if (preIdx == preorder.length) {
            return null;
        }

        if (inorder[inIdx] == limit) {
            inIdx++;

            return null;
        }

        TreeNode root = new TreeNode(preorder[preIdx++]);
        root.left = dfs(preorder, inorder, root.val);
        root.right = dfs(preorder, inorder, limit);

        return root;
    }
}
