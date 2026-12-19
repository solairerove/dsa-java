package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class P0230_KthSmallestElementInABST {

    // time O(h + k), space O(h + k)
    public static int kthSmallest(TreeNode root, int k) {
        List<Integer> arr = new ArrayList<>();
        dfs(root, arr, k);

        return arr.getLast();
    }

    private static void dfs(TreeNode node, List<Integer> arr, int k) {
        if (node == null) {
            return;
        }

        dfs(node.left, arr, k);
        if (arr.size() == k) {
            return;
        }
        arr.add(node.val);
        dfs(node.right, arr, k);
    }

    // time O(n), space O(1)
    public static int kthSmallestMorris(TreeNode root, int k) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left == null) {
                if (--k == 0) {
                    return curr.val;
                }
                curr = curr.right;
            } else {
                TreeNode prev = curr.left;
                while (prev.right != null && prev.right != curr) {
                    prev = prev.right;
                }

                if (prev.right == null) {
                    prev.right = curr;
                    curr = curr.left;
                } else {
                    prev.right = null;
                    if (--k == 0) {
                        return curr.val;
                    }
                    curr = curr.right;
                }
            }
        }

        return -1;
    }
}
