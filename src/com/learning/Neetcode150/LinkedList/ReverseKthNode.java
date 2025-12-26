package com.learning.Neetcode150.LinkedList;

public class ReverseKthNode {

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
       int count = 0;
       // check if k nodes are available
        while (count < k){
            if(temp == null){
                return head;
            }
            temp = temp.next;
            count++;
        }

       ListNode prevNode = reverseKGroup(temp, k);

        //reverse curent group
        temp = head;
        count = 0;
        while (count < k){
            ListNode next = prevNode;
            temp.next =  prevNode;
            prevNode = temp;
            temp = next;
            count++;
        }
        return prevNode;
    }

}
