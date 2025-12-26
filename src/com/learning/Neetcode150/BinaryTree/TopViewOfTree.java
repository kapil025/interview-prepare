package com.learning.Neetcode150.BinaryTree;

public class TopViewOfTree {

    public static void topViewOfTree(TreeNode root){
        if (root == null)
            return;
        System.out.println(root.val);

        printLeft(root.left);
        printRight(root.right);
    }

    public static void printLeft(TreeNode node){
        if (node == null)
            return;
        System.out.println(node.val);
        printLeft(node.left);
    }

    public static void printRight(TreeNode node){
        if (node == null)
            return;
        System.out.println(node.val);
        printRight(node.right);
    }

    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root = buildTree.buildTree(arr);

        topViewOfTree(root);

    }
}
