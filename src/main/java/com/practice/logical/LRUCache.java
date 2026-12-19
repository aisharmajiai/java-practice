package com.practice.logical;


import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    // Doubly Linked List Node
    static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;

    private final Map<Integer, Node> map;

    private final Node head;
    private final Node tail;

    // Constructor
    public LRUCache(int capacity) {

        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // Remove an existing node from linked list
    private void removeNode(Node node) {

        Node prevNode = node.prev;
        Node nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    // Add node immediately after HEAD
    private void addNode(Node node) {

        Node nextNode = head.next;

        node.next = nextNode;
        node.prev = head;

        head.next = node;
        nextNode.prev = node;
    }

    // Move node to MRU position
    private void moveToHead(Node node) {

        removeNode(node);
        addNode(node);
    }

    // Get value by key
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        moveToHead(node);

        return node.value;
    }

    // Insert or update value
    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            moveToHead(node);

        } else {

            Node newNode = new Node(key, value);

            map.put(key, newNode);

            addNode(newNode);

            if (map.size() > capacity) {

                Node lruNode = tail.prev;

                removeNode(lruNode);

                map.remove(lruNode.key);
            }
        }
    }

    // Display cache from MRU to LRU
    public void display() {

        Node current = head.next;

        while (current != tail) {

            System.out.print(
                "[" + current.key + ":" + current.value + "] "
            );

            current = current.next;
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        LRUCache cache = new LRUCache(3);

        cache.put(1, 100);
        cache.put(2, 200);
        cache.put(3, 300);

        System.out.println("Initial Cache (MRU to LRU):");
        cache.display();

        System.out.println("\nGet Key 1: " + cache.get(1));

        System.out.println("After get(1):");
        cache.display();

        cache.put(4, 400);

        System.out.println("\nAfter put(4, 400):");
        cache.display();

        System.out.println("\nGet Key 2: " + cache.get(2));

        System.out.println("Get Key 3: " + cache.get(3));
    }
}
