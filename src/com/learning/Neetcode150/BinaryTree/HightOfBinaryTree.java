package com.learning.Neetcode150.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class HightOfBinaryTree {

    public int height(TreeNode root){
        if (root == null)
            return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return Math.max(leftHeight, rightHeight)+1;
    }

    public int heightOfTree(TreeNode root){
        Queue<TreeNode> queue = new LinkedList();
        queue.add(root);
        queue.add(null);

        int height = 1;

        while (queue.size() > 0){
            TreeNode treeNode = queue.poll();
            if(treeNode == null){
                if (!queue.isEmpty()){
                    height++;
                    queue.add(null);
                    continue;
                }else{
                    break;
                }
            }


            if (treeNode.left != null){
                queue.add(treeNode.left);
            }
            if(treeNode.right != null){
                queue.add(treeNode.right);
            }
        }

        return height;
    }

    public int countOfNode(TreeNode root){
        if (root == null)
            return 0;
        int leftCount = countOfNode(root.left);
        int rightCount = countOfNode(root.right);
        return leftCount + rightCount + 1;
    }

    public int sumOfNodes(TreeNode root){
        if (root == null)
            return 0;
        int sumLeft = sumOfNodes(root.left);
        int sumOfRight = sumOfNodes(root.right);
        return sumLeft+sumOfRight+ root.val;
    }

    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root = buildTree.buildTree(arr);

        HightOfBinaryTree hightOfBinaryTree = new
                HightOfBinaryTree();
        System.out.println(hightOfBinaryTree.heightOfTree(root));

        System.out.println(hightOfBinaryTree.countOfNode(root));

        System.out.println(hightOfBinaryTree.sumOfNodes(root));
    }
}
