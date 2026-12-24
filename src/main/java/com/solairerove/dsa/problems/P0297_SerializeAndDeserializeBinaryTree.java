package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;

import java.util.Arrays;
import java.util.Iterator;

public class P0297_SerializeAndDeserializeBinaryTree {

    // Encodes a tree to a single string.
    // time O(n), space O(n)
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        write(root, sb);

        return sb.toString();
    }

    // Decodes your encoded data to tree.
    // time O(n), space O(n)
    public TreeNode deserialize(String data) {
        return read(Arrays.asList(data.split(",")).iterator());
    }

    private void write(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");

            return;
        }

        sb.append(node.val).append(",");
        write(node.left, sb);
        write(node.right, sb);
    }

    private TreeNode read(Iterator<String> it) {
        String x = it.next();
        if (x.equals("#")) {
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(x));
        node.left = read(it);
        node.right = read(it);

        return node;
    }
}
