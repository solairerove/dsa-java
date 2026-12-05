package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;

public class P0226_InvertBinaryTree {

    // time O(n), space O(w), where w is the maximum width
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        Deque<TreeNode> dq = new ArrayDeque<>();
        dq.offerLast(root);
        while (!dq.isEmpty()) {
            TreeNode node = dq.pollFirst();
            swap(node);

            if (node.left != null) {
                dq.offerLast(node.left);
            }

            if (node.right != null) {
                dq.offerLast(node.right);
            }
        }

        return root;
    }

    private static void swap(TreeNode node) {
        TreeNode left = node.left;
        node.left = node.right;
        node.right = left;
    }

    // time O(n), space O(h), where h is the height
    public static TreeNode invertTreeRecursive(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode left = invertTreeRecursive(root.left);
        root.left = invertTreeRecursive(root.right);
        root.right = left;

        return root;
    }
}
