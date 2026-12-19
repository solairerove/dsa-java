package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

public class P0572_SubtreeOfAnotherTree {

    // time O(n * m), space O(h)
    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) {
            return true;
        }

        if (root == null) {
            return false;
        }

        if (sameTree(root, subRoot)) {
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private static boolean sameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        return sameTree(p.left, q.left) && sameTree(p.right, q.right);
    }

    // time O(n + m), space O(n + m)
    public static boolean isSubtreeSerialize(TreeNode root, TreeNode subRoot) {
        String p = serialize(root, new StringBuilder()).toString();
        String q = serialize(subRoot, new StringBuilder()).toString();

        return p.contains(q);
    }

    private static StringBuilder serialize(TreeNode node, StringBuilder sb) {
        if (node == null) {
            return sb.append(",#");
        }

        sb.append(',').append(node.val);
        serialize(node.left, sb);
        serialize(node.right, sb);

        return sb;
    }
}
