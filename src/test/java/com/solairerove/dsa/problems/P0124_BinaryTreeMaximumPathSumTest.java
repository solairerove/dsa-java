package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("NewClassNamingConvention")
class P0124_BinaryTreeMaximumPathSumTest {

    @Test
    void example1() {
        TreeNode root = new TreeNode(1, new TreeNode(2), new TreeNode(3));

        assertEquals(6, P0124_BinaryTreeMaximumPathSum.maxPathSum(root));
    }

    @Test
    void example2() {
        TreeNode root = new TreeNode(-10,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        assertEquals(42, P0124_BinaryTreeMaximumPathSum.maxPathSum(root));
    }

    @Test
    void singleNegativeNode() {
        assertEquals(-3, P0124_BinaryTreeMaximumPathSum.maxPathSum(new TreeNode(-3)));
    }

    @Test
    void allNegativeNodes() {
        TreeNode root = new TreeNode(-5, new TreeNode(-2), new TreeNode(-8));

        assertEquals(-2, P0124_BinaryTreeMaximumPathSum.maxPathSum(root));
    }

    @Test
    void negativeChildrenSkipped() {
        TreeNode root = new TreeNode(5, new TreeNode(-4), new TreeNode(-1));

        assertEquals(5, P0124_BinaryTreeMaximumPathSum.maxPathSum(root));
    }

    @Test
    void pathNotThroughRoot() {
        TreeNode root = new TreeNode(-25,
                new TreeNode(10, new TreeNode(4), new TreeNode(6)),
                new TreeNode(3));

        assertEquals(20, P0124_BinaryTreeMaximumPathSum.maxPathSum(root));
    }

    @Test
    void skewedTree() {
        TreeNode root = new TreeNode(1, null,
                new TreeNode(2, null,
                        new TreeNode(3, null, new TreeNode(4))));

        assertEquals(10, P0124_BinaryTreeMaximumPathSum.maxPathSum(root));
    }
}
