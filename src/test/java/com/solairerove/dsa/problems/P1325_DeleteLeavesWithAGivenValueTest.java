package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

@SuppressWarnings("NewClassNamingConvention")
class P1325_DeleteLeavesWithAGivenValueTest {

    @Test
    void emptyTree() {
        assertNull(P1325_DeleteLeavesWithAGivenValue.removeLeafNodes(null, 1));
    }

    @Test
    void singleNodeRemoved() {
        assertNull(P1325_DeleteLeavesWithAGivenValue.removeLeafNodes(new TreeNode(2), 2));
    }

    @Test
    void singleNodeKept() {
        TreeNode root = new TreeNode(1);

        assertSame(root, P1325_DeleteLeavesWithAGivenValue.removeLeafNodes(root, 2));
    }

    @Test
    void cascadingRemoval() {
        // [1,2,3,2,null,2,4], target 2 -> [1,null,3,null,4]
        TreeNode four = new TreeNode(4);
        TreeNode three = new TreeNode(3, new TreeNode(2), four);
        TreeNode root = new TreeNode(1, new TreeNode(2, new TreeNode(2), null), three);

        assertSame(root, P1325_DeleteLeavesWithAGivenValue.removeLeafNodes(root, 2));
        assertNull(root.left);
        assertSame(three, root.right);
        assertNull(three.left);
        assertSame(four, three.right);
    }

    @Test
    void wholeTreeRemoved() {
        // [1,1,1] target 1 -> []
        TreeNode root = new TreeNode(1, new TreeNode(1), new TreeNode(1));

        assertNull(P1325_DeleteLeavesWithAGivenValue.removeLeafNodes(root, 1));
    }
}
