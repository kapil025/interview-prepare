package com.learning.Neetcode150.LinkedList;

import java.util.List;

public class RemoveNodeFromEndofLinkedList {

    public static void main(String[] args) {
        RemoveNodeFromEndofLinkedList r = new RemoveNodeFromEndofLinkedList();

        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(3);
        l1.next.next.next = new ListNode(4);
        r.removeNthFromEnd(l1, 2);
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next == null)
            return head;
//1,2,3,4,5
        int size = 1;
        ListNode temp = head;
        while (temp.next != null){
            size++;
            temp = temp.next;
        }

        if(n == size){
            return head.next;
        }
        int indexToReach = size - n;
        int i=1;
        ListNode curr = head;
        while (i < indexToReach){
            curr = curr.next;
            i++;
        }
        curr.next = curr.next.next;

        // reverse
        return head;
    }

    public ListNode reverse(ListNode head){
        ListNode prev= null;
        ListNode curr = head;
        ListNode next = null;

        while (curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
