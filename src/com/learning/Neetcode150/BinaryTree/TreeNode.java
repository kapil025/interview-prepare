package com.learning.Neetcode150.BinaryTree;


public class TreeNode {
    TreeNode left;
    TreeNode right;
    int val;

    public TreeNode(int val){
        this.val = val;
        left = right = null;
    }


    @Override
    public String toString() {
        return "Node{" +
                "left=" + left +
                ", right=" + right +
                ", val=" + val +
                '}';
    }
}
