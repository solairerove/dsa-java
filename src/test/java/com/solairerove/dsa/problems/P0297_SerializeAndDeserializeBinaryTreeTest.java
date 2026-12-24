package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@SuppressWarnings("NewClassNamingConvention")
class P0297_SerializeAndDeserializeBinaryTreeTest {

    private final P0297_SerializeAndDeserializeBinaryTree ser = new P0297_SerializeAndDeserializeBinaryTree();
    private final P0297_SerializeAndDeserializeBinaryTree deser = new P0297_SerializeAndDeserializeBinaryTree();

    private static String shape(TreeNode node) {
        if (node == null) {
            return "#";
        }

        return "(" + node.val + " " + shape(node.left) + " " + shape(node.right) + ")";
    }

    private void assertRoundTrip(TreeNode root) {
        assertEquals(shape(root), shape(deser.deserialize(ser.serialize(root))));
    }

    @Test
    void serialize_example1() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3, new TreeNode(4), new TreeNode(5)));

        assertEquals("1,2,#,#,3,4,#,#,5,#,#,", ser.serialize(root));
    }

    @Test
    void serialize_emptyTree() {
        assertEquals("#,", ser.serialize(null));
    }

    @Test
    void deserialize_example1() {
        TreeNode expected = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3, new TreeNode(4), new TreeNode(5)));

        assertEquals(shape(expected), shape(deser.deserialize("1,2,#,#,3,4,#,#,5,#,#,")));
    }

    @Test
    void deserialize_emptyTree() {
        assertNull(deser.deserialize("#,"));
    }

    @Test
    void roundTrip_singleNode() {
        assertRoundTrip(new TreeNode(1));
    }

    @Test
    void roundTrip_negativeAndMultiDigitValues() {
        assertRoundTrip(new TreeNode(-1000, new TreeNode(1000), new TreeNode(0, new TreeNode(-7), null)));
    }

    @Test
    void roundTrip_duplicateValues() {
        assertRoundTrip(new TreeNode(2, new TreeNode(2, null, new TreeNode(2)), new TreeNode(2)));
    }

    @Test
    void roundTrip_leftSkewed() {
        assertRoundTrip(new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null));
    }

    @Test
    void roundTrip_rightSkewed() {
        assertRoundTrip(new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3))));
    }

    @Test
    void roundTrip_deepTree() {
        TreeNode root = null;
        for (int i = 0; i < 1000; i++) {
            root = new TreeNode(i, root, null);
        }

        assertRoundTrip(root);
    }

    @Test
    void repeatedCallsDoNotShareState() {
        ser.serialize(new TreeNode(1, new TreeNode(2), new TreeNode(3)));

        assertEquals("4,#,#,", ser.serialize(new TreeNode(4)));
    }
}
