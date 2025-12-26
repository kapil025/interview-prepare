package com.learning.Neetcode150.BinaryTree;

public class BuildTree {


    int index = -1;
    public TreeNode buildTree(int[] arr){
        index++;
        if (arr[index] == -1){
            return null;
        }
        TreeNode root = new TreeNode(arr[index]);
        root.left = buildTree(arr);
        root.right = buildTree(arr);
        return root;
    }

    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root = buildTree.buildTree(arr);
        System.out.println(root);
    }
}
