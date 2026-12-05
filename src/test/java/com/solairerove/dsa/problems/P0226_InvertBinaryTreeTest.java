package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.function.UnaryOperator;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

@SuppressWarnings("NewClassNamingConvention")
class P0226_InvertBinaryTreeTest {

    static Stream<UnaryOperator<TreeNode>> implementations() {
        return Stream.of(P0226_InvertBinaryTree::invertTree, P0226_InvertBinaryTree::invertTreeRecursive);
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void emptyTree(UnaryOperator<TreeNode> invertTree) {
        assertNull(invertTree.apply(null));
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void singleNode(UnaryOperator<TreeNode> invertTree) {
        TreeNode root = new TreeNode(1);

        assertSame(root, invertTree.apply(root));
        assertNull(root.left);
        assertNull(root.right);
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void asymmetricTree(UnaryOperator<TreeNode> invertTree) {
        TreeNode leftLeaf = new TreeNode(4);
        TreeNode rightLeaf = new TreeNode(5);
        TreeNode left = new TreeNode(2, leftLeaf, null);
        TreeNode right = new TreeNode(3, null, rightLeaf);
        TreeNode root = new TreeNode(1, left, right);

        assertSame(root, invertTree.apply(root));
        assertSame(right, root.left);
        assertSame(left, root.right);
        assertSame(rightLeaf, right.left);
        assertNull(right.right);
        assertNull(left.left);
        assertSame(leftLeaf, left.right);
    }
}
