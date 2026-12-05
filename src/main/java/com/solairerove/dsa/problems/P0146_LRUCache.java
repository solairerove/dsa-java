package com.solairerove.dsa.problems;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class P0146_LRUCache {

    private static class Node {
        private int key;
        private int val;
        private Node next;
        private Node prev;

        Node() {

        }

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final Node head;
    private final Node tail;
    private final int capacity;
    private final Map<Integer, Node> cache;

    public P0146_LRUCache(int capacity) {
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;

        this.capacity = capacity;
        this.cache = new HashMap<>();
    }

    // time O(1), space O(1)
    public int get(int key) {
        Node node = cache.get(key);
        if (node == null) {
            return -1;
        }

        remove(node);
        insertAtHead(node);

        return node.val;
    }

    // time O(1), space O(capacity)
    public void put(int key, int value) {
        Node node = cache.get(key);
        if (node != null) {
            remove(node);
            insertAtHead(node);
            node.val = value;

            return;
        }

        node = new Node(key, value);
        cache.put(key, node);
        insertAtHead(node);

        if (cache.size() > capacity) {
            Node lru = removeFromTail();
            cache.remove(lru.key);
        }
    }

    private void insertAtHead(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void remove(Node node) {
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    private Node removeFromTail() {
        Node lru = tail.prev;
        remove(lru);

        return lru;
    }

    public static class LRUCacheLinkedHashMap {
        private final Map<Integer, Integer> cache;

        public LRUCacheLinkedHashMap(int capacity) {
            this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                    return size() > capacity;
                }
            };
        }

        // time O(1), space O(1)
        public int get(int key) {
            return cache.getOrDefault(key, -1);
        }

        // time O(1), space O(capacity)
        public void put(int key, int value) {
            cache.put(key, value);
        }
    }
}
