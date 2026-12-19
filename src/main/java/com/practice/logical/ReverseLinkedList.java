package com.practice.logical;

class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class ReverseLinkedList {
    
    public static Node reverse(Node head) {
        Node prev = null;
        Node current = head;
        while(current != null) {
            Node nextNode = current.next; // 1. Save next node
            current.next = prev; // 2. Reverse the link
            prev = current; // 3. Move prev forwad
            current = nextNode; // 4. Move current forward
        }

        return prev;
    }

    public static Node reverseRecursive(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node newHead = reverseRecursive(head.next);

        head.next.next = head;
        head.next = null;

        return newHead;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);

        Node orginalList =  head ;

        System.out.println( "Orignial Linked List ");
        while (orginalList != null) {
            System.out.print(orginalList.data + " -> ");
            orginalList = orginalList.next;
        }

        System.out.println("null");

        head =  reverse(head);

        Node temp = head;
        System.out.println( "Reversed Linked List");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
