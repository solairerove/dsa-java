package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.ListNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.solairerove.dsa.common.ListNode.fromList;
import static com.solairerove.dsa.common.ListNode.toList;
import static com.solairerove.dsa.problems.P0061_RotateList.rotateRight;
import static com.solairerove.dsa.problems.P0061_RotateList.rotateRightRing;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@SuppressWarnings("NewClassNamingConvention")
class P0061_RotateListTest {

    @Test
    void shouldRotateByTwoExampleOne() {
        ListNode result = rotateRight(fromList(List.of(1, 2, 3, 4, 5)), 2);

        assertEquals(List.of(4, 5, 1, 2, 3), toList(result));
    }

    @Test
    void shouldRotateWhenKExceedsLengthExampleTwo() {
        ListNode result = rotateRight(fromList(List.of(0, 1, 2)), 4);

        assertEquals(List.of(2, 0, 1), toList(result));
    }

    @Test
    void shouldReturnNullForEmptyList() {
        assertNull(rotateRight(null, 3));
    }

    @Test
    void shouldHandleSingleNode() {
        ListNode result = rotateRight(fromList(List.of(1)), 99);

        assertEquals(List.of(1), toList(result));
    }

    @Test
    void shouldLeaveListUnchangedWhenKIsZero() {
        ListNode result = rotateRight(fromList(List.of(1, 2, 3)), 0);

        assertEquals(List.of(1, 2, 3), toList(result));
    }

    @Test
    void shouldLeaveListUnchangedWhenKIsMultipleOfLength() {
        ListNode result = rotateRight(fromList(List.of(1, 2, 3)), 6);

        assertEquals(List.of(1, 2, 3), toList(result));
    }

    @Test
    void shouldRotateByOne() {
        ListNode result = rotateRight(fromList(List.of(1, 2, 3, 4, 5)), 1);

        assertEquals(List.of(5, 1, 2, 3, 4), toList(result));
    }

    @Test
    void shouldRotateByLengthMinusOne() {
        ListNode result = rotateRight(fromList(List.of(1, 2, 3, 4, 5)), 4);

        assertEquals(List.of(2, 3, 4, 5, 1), toList(result));
    }

    @Test
    void shouldRotateTwoNodeList() {
        ListNode result = rotateRight(fromList(List.of(1, 2)), 1);

        assertEquals(List.of(2, 1), toList(result));
    }

    @Test
    void shouldHandleMaximumK() {
        ListNode result = rotateRight(fromList(List.of(1, 2, 3)), 2_000_000_000);

        assertEquals(List.of(2, 3, 1), toList(result));
    }

    @Test
    void shouldRotateByTwoExampleOneRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2, 3, 4, 5)), 2);

        assertEquals(List.of(4, 5, 1, 2, 3), toList(result));
    }

    @Test
    void shouldRotateWhenKExceedsLengthExampleTwoRing() {
        ListNode result = rotateRightRing(fromList(List.of(0, 1, 2)), 4);

        assertEquals(List.of(2, 0, 1), toList(result));
    }

    @Test
    void shouldReturnNullForEmptyListRing() {
        assertNull(rotateRightRing(null, 3));
    }

    @Test
    void shouldHandleSingleNodeRing() {
        ListNode result = rotateRightRing(fromList(List.of(1)), 99);

        assertEquals(List.of(1), toList(result));
    }

    @Test
    void shouldLeaveListUnchangedWhenKIsZeroRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2, 3)), 0);

        assertEquals(List.of(1, 2, 3), toList(result));
    }

    @Test
    void shouldLeaveListUnchangedWhenKIsMultipleOfLengthRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2, 3)), 6);

        assertEquals(List.of(1, 2, 3), toList(result));
    }

    @Test
    void shouldRotateByOneRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2, 3, 4, 5)), 1);

        assertEquals(List.of(5, 1, 2, 3, 4), toList(result));
    }

    @Test
    void shouldRotateByLengthMinusOneRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2, 3, 4, 5)), 4);

        assertEquals(List.of(2, 3, 4, 5, 1), toList(result));
    }

    @Test
    void shouldRotateTwoNodeListRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2)), 1);

        assertEquals(List.of(2, 1), toList(result));
    }

    @Test
    void shouldHandleMaximumKRing() {
        ListNode result = rotateRightRing(fromList(List.of(1, 2, 3)), 2_000_000_000);

        assertEquals(List.of(2, 3, 1), toList(result));
    }
}
