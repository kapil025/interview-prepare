package com.learning.Neetcode150.LinkedList;

public class LinkedList {
    ListNode head;
    ListNode tail;

    public LinkedList(){
        head = tail = null;
    }

    public void push_front(int val){
        ListNode node = new ListNode(val);
        if(head == null){
            head = node;
            tail = node;
            return ;
        }else {
            node.next = head;
            head = node;
        }
    }

    public void push_back(int val){
        ListNode node = new ListNode(val);
        if(tail == null){
            head = node;
            tail = node;
            return;
        }else{
            tail.next = node;
            tail = node;
        }
    }

    public void pop_front(){
        if(head != null){
            ListNode temp = head;
            head = head.next;
            temp = null;
        }
    }

    public void pop_back(){
        ListNode temp = head;
        if(temp.next.val != tail.val){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }
}
