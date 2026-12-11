package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static com.solairerove.dsa.problems.P0098_ValidateBinarySearchTree.isValidBST;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SuppressWarnings("NewClassNamingConvention")
class P0098_ValidateBinarySearchTreeTest {

    @Test
    void emptyTree() {
        assertTrue(isValidBST(null));
    }

    @Test
    void singleNode() {
        assertTrue(isValidBST(new TreeNode(1)));
    }

    @Test
    void validTree() {
        assertTrue(isValidBST(new TreeNode(2, new TreeNode(1), new TreeNode(3))));
    }

    @Test
    void rightChildLessThanRoot() {
        TreeNode root = new TreeNode(5,
                new TreeNode(1),
                new TreeNode(4, new TreeNode(3), new TreeNode(6)));

        assertFalse(isValidBST(root));
    }

    @Test
    void deepNodeViolatesAncestor() {
        TreeNode root = new TreeNode(5,
                new TreeNode(4),
                new TreeNode(6, new TreeNode(3), new TreeNode(7)));

        assertFalse(isValidBST(root));
    }

    @Test
    void duplicateValues() {
        assertFalse(isValidBST(new TreeNode(1, new TreeNode(1), null)));
    }

    @Test
    void extremeValues() {
        assertTrue(isValidBST(new TreeNode(Integer.MIN_VALUE, null, new TreeNode(Integer.MAX_VALUE))));
        assertTrue(isValidBST(new TreeNode(Integer.MAX_VALUE)));
    }
}
