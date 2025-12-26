package com.learning.Neetcode150.LinkedList;

public class AddTwoNumbers {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        String s1 = "";
        while (l1 != null){
            s1 = s1 + l1.val;
            l1 = l1.next;
        }

        String s2 = "";
        while(l2 != null){
            s2 = s2+l2.val;
            l2 = l2.next;
        }

        s1 = new StringBuilder().append(s1).reverse().toString();

        s2 = new StringBuilder().append(s2).reverse().toString();

        Integer ans = Integer.parseInt(s1)+Integer.parseInt(s2);

        String ansStr = String.valueOf(ans);
        ansStr = new StringBuilder().append(ansStr).reverse().toString();
        char[] charArr = ansStr.toCharArray();
        ListNode head = new ListNode(Integer.parseInt(String.valueOf(charArr[0])));
        ListNode curr = head;
        for ( int i=1;i<charArr.length;i++) {
            curr.next = new ListNode(Integer.parseInt(String.valueOf(charArr[i])));
            curr = curr.next;

        }
        return head;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(3);

        ListNode l2 = new ListNode(4);
        l2.next = new ListNode(5);
        l2.next.next = new ListNode(6);

        AddTwoNumbers addTwoNumbers = new AddTwoNumbers();
        addTwoNumbers.addTwoNumbers(l1,l2);
    }
}
