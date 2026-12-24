package com.solairerove.dsa.problems;

import com.solairerove.dsa.common.ListNode;

public class P0061_RotateList {

    // time O(n), space O(1)
    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null) {
            return null;
        }

        int n = 0;
        for (ListNode curr = head; curr != null; curr = curr.next) {
            n++;
        }
        k %= n;
        if (k == 0) {
            return head;
        }
        head = reverse(head);

        ListNode tail = head;
        head = reverse(head, k);
        tail.next = reverse(tail.next);

        return head;
    }

    private static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private static ListNode reverse(ListNode head, int k) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            if (k-- == 0) {
                break;
            }
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head.next = curr;

        return prev;
    }

    // time O(n), space O(1)
    public static ListNode rotateRightRing(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k %= length;
        if (k == 0) {
            return head;
        }

        tail.next = head;
        ListNode newTail = head;
        for (int i = 1; i < length - k; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}
