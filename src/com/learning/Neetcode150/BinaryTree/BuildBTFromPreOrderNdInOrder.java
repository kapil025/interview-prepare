package com.learning.Neetcode150.BinaryTree;

public class BuildBTFromPreOrderNdInOrder {

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        int preIndex = 0;
        return helper(preorder,inorder, preIndex,0,preorder.length-1);
    }

    public TreeNode helper(int[] preOrder, int[] inOrder, int preIndex, int left, int right){

        TreeNode root = new TreeNode(preOrder[preIndex]);
        preIndex++;

        int inIndex = searchNodeIndex(inOrder,left,right,preOrder[preIndex]);

        root.left = helper(preOrder,inOrder,preIndex,left,inIndex-1);
        root.right = helper(preOrder,inOrder,preIndex,inIndex+1,right);
        return root;
    }

    public int searchNodeIndex(int[] inOrder,int left, int right, int val){
        int index =  -1;

        for (int i=left;i<=right;i++){
            int value = inOrder[i];
            if (value == val){
                index = i;
                break;
            }
        }
        return index;
    }
}
