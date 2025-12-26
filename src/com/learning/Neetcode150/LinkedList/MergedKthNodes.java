package com.learning.Neetcode150.LinkedList;

import java.util.List;

public class MergedKthNodes {

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0)
            return null;

        for(int i =1;i<lists.length;i++){
            lists[i] = merged(lists[i],lists[i-1]);
        }
        return lists[lists.length-1];

    }

    public ListNode merged(ListNode l1, ListNode l2){
        if(l1 == null)
            return l2;
        if(l2 == null)
            return l1;

        if(l1.val <= l2.val){
            l1.next = merged(l1.next,l2);
            return l1;
        }else{
            l2.next = merged(l1,l2.next);
            return l2;
        }
    }
}
