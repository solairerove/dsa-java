package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.TreeNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("NewClassNamingConvention")
class P0337_HouseRobberIIITest {

    @Test
    void example1() {
        TreeNode root = new TreeNode(3,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(3, null, new TreeNode(1)));

        assertEquals(7, P0337_HouseRobberIII.rob(root));
    }

    @Test
    void example2() {
        TreeNode root = new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(3)),
                new TreeNode(5, null, new TreeNode(1)));

        assertEquals(9, P0337_HouseRobberIII.rob(root));
    }

    @Test
    void singleNode() {
        assertEquals(5, P0337_HouseRobberIII.rob(new TreeNode(5)));
    }

    @Test
    void emptyTree() {
        assertEquals(0, P0337_HouseRobberIII.rob(null));
    }

    @Test
    void pairExample1() {
        TreeNode root = new TreeNode(3,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(3, null, new TreeNode(1)));

        assertEquals(7, P0337_HouseRobberIII.robPair(root));
    }

    @Test
    void pairExample2() {
        TreeNode root = new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(3)),
                new TreeNode(5, null, new TreeNode(1)));

        assertEquals(9, P0337_HouseRobberIII.robPair(root));
    }

    @Test
    void pairSingleNode() {
        assertEquals(5, P0337_HouseRobberIII.robPair(new TreeNode(5)));
    }

    @Test
    void pairEmptyTree() {
        assertEquals(0, P0337_HouseRobberIII.robPair(null));
    }
}
