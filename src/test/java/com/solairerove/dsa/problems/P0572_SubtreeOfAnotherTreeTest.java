package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SuppressWarnings("NewClassNamingConvention")
class P0572_SubtreeOfAnotherTreeTest {

    private static TreeNode example1Root() {
        return new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(2)),
                new TreeNode(5));
    }

    private static TreeNode example2Root() {
        return new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(2, new TreeNode(0), null)),
                new TreeNode(5));
    }

    private static TreeNode sub() {
        return new TreeNode(4, new TreeNode(1), new TreeNode(2));
    }

    @Test
    void example1() {
        assertTrue(P0572_SubtreeOfAnotherTree.isSubtree(example1Root(), sub()));
    }

    @Test
    void example2() {
        assertFalse(P0572_SubtreeOfAnotherTree.isSubtree(example2Root(), sub()));
    }

    @Test
    void sameTree() {
        assertTrue(P0572_SubtreeOfAnotherTree.isSubtree(sub(), sub()));
    }

    @Test
    void singleNodeMismatch() {
        assertFalse(P0572_SubtreeOfAnotherTree.isSubtree(new TreeNode(1), new TreeNode(2)));
    }

    @Test
    void serializeExample1() {
        assertTrue(P0572_SubtreeOfAnotherTree.isSubtreeSerialize(example1Root(), sub()));
    }

    @Test
    void serializeExample2() {
        assertFalse(P0572_SubtreeOfAnotherTree.isSubtreeSerialize(example2Root(), sub()));
    }
}
