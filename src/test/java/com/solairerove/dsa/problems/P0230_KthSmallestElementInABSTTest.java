package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static com.solairerove.dsa.problems.P0230_KthSmallestElementInABST.kthSmallest;
import static com.solairerove.dsa.problems.P0230_KthSmallestElementInABST.kthSmallestMorris;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("NewClassNamingConvention")
class P0230_KthSmallestElementInABSTTest {

    @Test
    void singleNode() {
        assertEquals(1, kthSmallest(new TreeNode(1), 1));
    }

    @Test
    void firstSmallest() {
        TreeNode root = new TreeNode(3,
                new TreeNode(1, null, new TreeNode(2)),
                new TreeNode(4));

        assertEquals(1, kthSmallest(root, 1));
    }

    @Test
    void thirdSmallest() {
        TreeNode root = new TreeNode(5,
                new TreeNode(3, new TreeNode(2, new TreeNode(1), null), new TreeNode(4)),
                new TreeNode(6));

        assertEquals(3, kthSmallest(root, 3));
    }

    @Test
    void rootIsKth() {
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));

        assertEquals(2, kthSmallest(root, 2));
    }

    @Test
    void largest() {
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));

        assertEquals(3, kthSmallest(root, 3));
    }

    @Test
    void rightSkewedTree() {
        TreeNode root = new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3)));

        assertEquals(2, kthSmallest(root, 2));
    }

    @Test
    void morrisSingleNode() {
        assertEquals(1, kthSmallestMorris(new TreeNode(1), 1));
    }

    @Test
    void morrisFirstSmallest() {
        TreeNode root = new TreeNode(3,
                new TreeNode(1, null, new TreeNode(2)),
                new TreeNode(4));

        assertEquals(1, kthSmallestMorris(root, 1));
    }

    @Test
    void morrisThirdSmallest() {
        TreeNode root = new TreeNode(5,
                new TreeNode(3, new TreeNode(2, new TreeNode(1), null), new TreeNode(4)),
                new TreeNode(6));

        assertEquals(3, kthSmallestMorris(root, 3));
    }

    @Test
    void morrisRootIsKth() {
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));

        assertEquals(2, kthSmallestMorris(root, 2));
    }

    @Test
    void morrisLargest() {
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));

        assertEquals(3, kthSmallestMorris(root, 3));
    }

    @Test
    void morrisRightSkewedTree() {
        TreeNode root = new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3)));

        assertEquals(2, kthSmallestMorris(root, 2));
    }
}
