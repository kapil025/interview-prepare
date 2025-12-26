package com.learning.Neetcode150.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class Traversal {
    // Algos
    // pre order
    // in order
    //post order
    // level order


    // pre order :  in this first we travel left sub tree and traval right sub tree
    public void preOrder(TreeNode root){
        if(root == null)
            return;
        System.out.print(root.val);
        preOrder(root.left);
        preOrder(root.right);
    }

    // In order : in this first we visit left sub tree
    // then root
    // then visit right sub tree
    public void inOrder(TreeNode root){
        if (root == null)
            return;
        inOrder(root.left);
        System.out.print(root.val);
        inOrder(root.right);
    }

    // Post order reversal
    // left right root
    public void postOrder(TreeNode root){
        if (root== null)
            return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val);
    }

    // level order
    // here we visit level wise
    // here we use queue
    public void levelOrder(TreeNode root){
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);


        int i=1;
        while (queue.size() > 0){
            TreeNode curr = queue.poll();
            if (curr == null){
                if(!queue.isEmpty()){
                    System.out.print("\n");
                    i++;
                    queue.add(null);
                    continue;
                }else{
                    break;
                }

            }
            System.out.print(curr.val);

            if (curr.left != null){
                queue.add(curr.left);
            }

            if(curr.right != null){
                queue.add(curr.right);
            }
        }
        System.out.println(i);
    }

    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root = buildTree.buildTree(arr);

        Traversal traversal = new Traversal();
       /* traversal.preOrder(root);
        System.out.println("\n");
        traversal.inOrder(root);
        System.out.println("\n");
        traversal.postOrder(root);*/

        System.out.println("\n");
        traversal.levelOrder(root);
    }
}
