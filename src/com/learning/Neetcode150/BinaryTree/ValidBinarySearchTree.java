package com.learning.Neetcode150.BinaryTree;

public class ValidBinarySearchTree {


    public static boolean isValidBST(TreeNode root) {
        if (root == null)
            return true;

        Boolean isRoot = root.left.val <= root.val && root.right.val >= root.val;

        if (isRoot){
            return isValidBST(root.left) && isValidBST(root.right);
        }else
        {
            return false;
        }

    }

    public boolean isLeftValid(TreeNode root, int val){
        if (root.val < val){
            return isLeftValid(root.left, val);
        }else{
            return false;
        }
    }

    public boolean isRightValid(TreeNode root, int val){
        if (root.val > val){
            return isRightValid(root.right, val);
        }else{
            return false;
        }
    }

    public static void main(String[] args) {

    }

    public boolean isSubTree(TreeNode root){
        Boolean isRoot = root.left.val <= root.val && root.right.val >= root.val;
        if (!isRoot)
            return false;
        else
            return isSubTree(root);
    }
}
