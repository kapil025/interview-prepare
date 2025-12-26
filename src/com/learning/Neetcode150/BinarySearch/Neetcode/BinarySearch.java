package com.learning.Neetcode150.BinarySearch.Neetcode;

public class BinarySearch {

    class Node{
        public int val;
        public int index;
        public Node left;
        public Node right;
    }

    public Node insert(Node root, int val, int index){
        if(root == null){
            root = new Node();
            root.val = val;
            root.index = index;
            return root;
        }

        if(root.val > val){
           root.left =  insert(root.left, val, index);
        }else{
            root.right = insert(root.right, val, index);
        }
        return root;
    }

    public int search_val(Node node, int key){
        if(node == null)
            return -1;
        if(node.val == key)
            return node.index;

        if(node.val > key)
            return search_val(node.left,key);
        else
            return search_val(node.right, key);
    }

    public int search(int[] nums, int target) {

        Node node = null;

        for(int i = 0; i< nums.length;i++){
            node = insert(node,nums[i], i);
        }

        return search_val(node, target);

    }
}
