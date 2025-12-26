package com.learning.Neetcode150.BinaryTree;

import groovyjarjarantlr4.runtime.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class KthLevelBinaryTree {

    public static void kThLevelOfTree(TreeNode root, int k){
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        int i =1;
        while (queue.size() > 0){
            TreeNode curr  = queue.poll();
            if(curr == null){
                if (queue.isEmpty()){
                    break;
                }else{
                    i++;
                    if (i == k){
                        printValue(queue);
                        break;
                    }else{
                        queue.add(null);
                        continue;
                    }
                }
            }

            if (curr.left != null){
                queue.add(curr.left);
            }
            if (curr.right != null){
                queue.add(curr.right);
            }
        }
    }

    public static void printValue(Queue<TreeNode> queue){

        while (queue.size() > 0){
            TreeNode node = queue.poll();
            System.out.println(node.val);
        }
    }

    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root = buildTree.buildTree(arr);
        kThLevelOfTree(root,2);
    }
}
