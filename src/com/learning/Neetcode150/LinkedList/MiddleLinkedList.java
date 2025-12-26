package com.learning.Neetcode150.LinkedList;

import java.util.Stack;

public class MiddleLinkedList {

    public static ListNode middleNode(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }


}
