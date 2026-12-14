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
}
