package com.learning.Neetcode150.LinkedList;

public class ReorderLinkedList {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(6);
        l1.next.next.next = new ListNode(8);
        l1.next.next.next.next = new ListNode(10);
        reorderList(l1);
    }

    public static void reorderList(ListNode head) {

        if(head == null || head.next == null){
            return;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = null;
        ListNode l1 = head;
        ListNode l2 = reverse(slow);
        merge(l1,l2);
    }

    public static ListNode reverse(ListNode node){
        ListNode prev = null;
        ListNode curr = node;
        ListNode next = null;

        while (curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public static void merge(ListNode l1, ListNode l2){

        ListNode prev = null;
        ListNode curr = null;

        while (l2 != null){
          ListNode next = l1.next;
          l1.next = l2;
          l1 = l2;
          l2 = next;
        }
    }
}
