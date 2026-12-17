package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static com.solairerove.dsa.problems.P0105_ConstructBinaryTreeFromPreorderAndInorderTraversal.buildTree;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@SuppressWarnings("NewClassNamingConvention")
class P0105_ConstructBinaryTreeFromPreorderAndInorderTraversalTest {

    private static String serialize(TreeNode node) {
        if (node == null) {
            return "#";
        }

        return "(" + node.val + " " + serialize(node.left) + " " + serialize(node.right) + ")";
    }

    @Test
    void example() {
        TreeNode expected = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        assertEquals(serialize(expected),
                serialize(buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7})));
    }

    @Test
    void singleNode() {
        assertEquals(serialize(new TreeNode(-1)),
                serialize(buildTree(new int[]{-1}, new int[]{-1})));
    }

    @Test
    void emptyTree() {
        assertNull(buildTree(new int[]{}, new int[]{}));
    }

    @Test
    void leftSkewed() {
        TreeNode expected = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);

        assertEquals(serialize(expected),
                serialize(buildTree(new int[]{1, 2, 3}, new int[]{3, 2, 1})));
    }

    @Test
    void rightSkewed() {
        TreeNode expected = new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3)));

        assertEquals(serialize(expected),
                serialize(buildTree(new int[]{1, 2, 3}, new int[]{1, 2, 3})));
    }

    @Test
    void repeatedCallsDoNotShareState() {
        buildTree(new int[]{1, 2, 3}, new int[]{2, 1, 3});
        TreeNode expected = new TreeNode(4, new TreeNode(5), new TreeNode(6));

        assertEquals(serialize(expected),
                serialize(buildTree(new int[]{4, 5, 6}, new int[]{5, 4, 6})));
    }
}
