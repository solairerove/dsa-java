package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("NewClassNamingConvention")
class P1448_CountGoodNodesInBinaryTreeTest {

    @Test
    void singleNode() {
        assertEquals(1, P1448_CountGoodNodesInBinaryTree.goodNodes(new TreeNode(1)));
    }

    @Test
    void mixedTree() {
        TreeNode root = new TreeNode(3,
                new TreeNode(1, new TreeNode(3), null),
                new TreeNode(4, new TreeNode(1), new TreeNode(5)));

        assertEquals(4, P1448_CountGoodNodesInBinaryTree.goodNodes(root));
    }

    @Test
    void rootIsMax() {
        TreeNode root = new TreeNode(3, new TreeNode(3, new TreeNode(4), new TreeNode(2)), null);

        assertEquals(3, P1448_CountGoodNodesInBinaryTree.goodNodes(root));
    }

    @Test
    void negativeValues() {
        TreeNode root = new TreeNode(-1, new TreeNode(-2), new TreeNode(0));

        assertEquals(2, P1448_CountGoodNodesInBinaryTree.goodNodes(root));
    }

    @Test
    void singleNodeBfs() {
        assertEquals(1, P1448_CountGoodNodesInBinaryTree.goodNodesBfs(new TreeNode(1)));
    }

    @Test
    void mixedTreeBfs() {
        TreeNode root = new TreeNode(3,
                new TreeNode(1, new TreeNode(3), null),
                new TreeNode(4, new TreeNode(1), new TreeNode(5)));

        assertEquals(4, P1448_CountGoodNodesInBinaryTree.goodNodesBfs(root));
    }

    @Test
    void rootIsMaxBfs() {
        TreeNode root = new TreeNode(3, new TreeNode(3, new TreeNode(4), new TreeNode(2)), null);

        assertEquals(3, P1448_CountGoodNodesInBinaryTree.goodNodesBfs(root));
    }

    @Test
    void negativeValuesBfs() {
        TreeNode root = new TreeNode(-1, new TreeNode(-2), new TreeNode(0));

        assertEquals(2, P1448_CountGoodNodesInBinaryTree.goodNodesBfs(root));
    }
}
