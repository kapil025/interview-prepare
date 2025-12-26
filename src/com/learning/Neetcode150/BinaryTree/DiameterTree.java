package com.learning.Neetcode150.BinaryTree;

public class DiameterTree {

    public int diameter(TreeNode root){

        if (root == null)
            return 0;
        int leftDia = diameter(root.left);
        int rightDia = diameter(root.right);
        int rootDia = height(root.left)+height(root.right);
        return Math.max(Math.max(leftDia, rightDia), rootDia);
    }

    public int height(TreeNode node){
        if (node == null)
            return 0;
        int left = height(node.left);
        int right = height(node.right);
        return Math.max(left, right)+1;
    }


}
