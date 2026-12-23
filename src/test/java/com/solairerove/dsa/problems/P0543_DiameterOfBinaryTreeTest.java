package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("NewClassNamingConvention")
class P0543_DiameterOfBinaryTreeTest {

    @Test
    void example1() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3));

        assertEquals(3, P0543_DiameterOfBinaryTree.diameterOfBinaryTree(root));
    }

    @Test
    void example2() {
        TreeNode root = new TreeNode(1, new TreeNode(2), null);

        assertEquals(1, P0543_DiameterOfBinaryTree.diameterOfBinaryTree(root));
    }

    @Test
    void emptyTree() {
        assertEquals(0, P0543_DiameterOfBinaryTree.diameterOfBinaryTree(null));
    }

    @Test
    void singleNode() {
        assertEquals(0, P0543_DiameterOfBinaryTree.diameterOfBinaryTree(new TreeNode(1)));
    }

    @Test
    void skewedTree() {
        TreeNode root = new TreeNode(1, null,
                new TreeNode(2, null,
                        new TreeNode(3, null, new TreeNode(4))));

        assertEquals(3, P0543_DiameterOfBinaryTree.diameterOfBinaryTree(root));
    }

    @Test
    void diameterNotThroughRoot() {
        TreeNode left = new TreeNode(2,
                new TreeNode(3, new TreeNode(4, new TreeNode(5), null), null),
                new TreeNode(6, null, new TreeNode(7, null, new TreeNode(8))));
        TreeNode root = new TreeNode(1, left, null);

        assertEquals(6, P0543_DiameterOfBinaryTree.diameterOfBinaryTree(root));
    }
}
