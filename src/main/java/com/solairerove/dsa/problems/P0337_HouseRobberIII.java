package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class P0337_HouseRobberIII {

    // time O(n), space O(n)
    public static int rob(TreeNode root) {
        Map<TreeNode, Integer> cache = new HashMap<>();
        cache.put(null, 0);

        return dfs(root, cache);
    }

    private static int dfs(TreeNode node, Map<TreeNode, Integer> cache) {
        if (cache.containsKey(node)) {
            return cache.get(node);
        }

        int res = node.val;
        if (node.left != null) {
            res += dfs(node.left.left, cache) + dfs(node.left.right, cache);
        }

        if (node.right != null) {
            res += dfs(node.right.left, cache) + dfs(node.right.right, cache);
        }

        res = Math.max(res, dfs(node.left, cache) + dfs(node.right, cache));
        cache.put(node, res);

        return res;
    }

    // time O(n), space O(h)
    public static int robPair(TreeNode root) {
        int[] res = dfsPair(root);

        return Math.max(res[0], res[1]);
    }

    private static int[] dfsPair(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }

        int[] left = dfsPair(node.left);
        int[] right = dfsPair(node.right);

        int rob = node.val + left[1] + right[1];
        int notRob = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);

        return new int[]{rob, notRob};
    }
}
