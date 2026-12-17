package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class P0105_ConstructBinaryTreeFromPreorderAndInorderTraversal {

    private static int preIdx;
    private static final Map<Integer, Integer> inorderIndex = new HashMap<>();

    // time O(n), space O(n)
    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        preIdx = 0;
        inorderIndex.clear();

        int n = inorder.length;
        for (int i = 0; i < n; i++) {
            inorderIndex.put(inorder[i], i);
        }

        return dfs(preorder, 0, n - 1);
    }

    private static TreeNode dfs(int[] preorder, int l, int r) {
        if (l > r) {
            return null;
        }

        int rootVal = preorder[preIdx++];
        TreeNode root = new TreeNode(rootVal);

        int mid = inorderIndex.get(rootVal);
        root.left = dfs(preorder, l, mid - 1);
        root.right = dfs(preorder, mid + 1, r);

        return root;
    }
}
