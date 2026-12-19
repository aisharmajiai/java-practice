package com.practice.logical;


public class LinkedListCycleDetection {
/*
    We use Floyd's Cycle Detection Algorithm. 
    We maintain two pointers, slow and fast. 
    The slow pointer moves one step at a time, while the fast pointer moves two steps. 
    If both pointers meet, it means a cycle exists. If the fast pointer reaches null, there is no cycle.
*/

    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Create cycle: Node 5 points back to Node 2
        head.next.next.next.next.next = head.next;

        System.out.println(hasCycle(head));
    }
}
