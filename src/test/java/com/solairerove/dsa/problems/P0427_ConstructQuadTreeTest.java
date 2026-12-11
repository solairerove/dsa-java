package com.solairerove.dsa.problems;

import org.junit.jupiter.api.Test;

import static com.solairerove.dsa.problems.P0427_ConstructQuadTree.construct;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SuppressWarnings("NewClassNamingConvention")
class P0427_ConstructQuadTreeTest {

    @Test
    void shouldConstructExampleOne() {
        int[][] grid = {
                {0, 1},
                {1, 0}
        };

        P0427_ConstructQuadTree.Node root = construct(grid);

        assertFalse(root.isLeaf);
        assertFalse(root.val);
        assertLeaf(root.topLeft, false);
        assertLeaf(root.topRight, true);
        assertLeaf(root.bottomLeft, true);
        assertLeaf(root.bottomRight, false);
        assertRepresentsGrid(root, grid, 0, 0, grid.length);
    }

    @Test
    void shouldReturnOneLeafForUniformGrid() {
        int[][] grid = {
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1}
        };

        P0427_ConstructQuadTree.Node root = construct(grid);

        assertLeaf(root, true);
        assertRepresentsGrid(root, grid, 0, 0, grid.length);
    }

    @Test
    void shouldConstructAndCollapseNestedRegions() {
        int[][] grid = {
                {1, 1, 0, 0},
                {1, 1, 0, 0},
                {1, 0, 1, 1},
                {0, 0, 1, 1}
        };

        P0427_ConstructQuadTree.Node root = construct(grid);

        assertFalse(root.isLeaf);
        assertLeaf(root.topLeft, true);
        assertLeaf(root.topRight, false);
        assertFalse(root.bottomLeft.isLeaf);
        assertLeaf(root.bottomRight, true);
        assertRepresentsGrid(root, grid, 0, 0, grid.length);
    }

    private static void assertLeaf(P0427_ConstructQuadTree.Node node, boolean value) {
        assertNotNull(node);
        assertTrue(node.isLeaf);
        assertEquals(value, node.val);
        assertNull(node.topLeft);
        assertNull(node.topRight);
        assertNull(node.bottomLeft);
        assertNull(node.bottomRight);
    }

    private static void assertRepresentsGrid(P0427_ConstructQuadTree.Node node, int[][] grid, int r, int c, int n) {
        assertNotNull(node);
        if (node.isLeaf) {
            for (int row = r; row < r + n; row++) {
                for (int col = c; col < c + n; col++) {
                    assertEquals(node.val ? 1 : 0, grid[row][col]);
                }
            }
            return;
        }

        int half = n / 2;
        assertRepresentsGrid(node.topLeft, grid, r, c, half);
        assertRepresentsGrid(node.topRight, grid, r, c + half, half);
        assertRepresentsGrid(node.bottomLeft, grid, r + half, c, half);
        assertRepresentsGrid(node.bottomRight, grid, r + half, c + half, half);
    }
}