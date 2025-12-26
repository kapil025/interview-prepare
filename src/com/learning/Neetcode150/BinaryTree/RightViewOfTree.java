package com.learning.Neetcode150.BinaryTree;

import java.util.*;

public class RightViewOfTree {

    public List<Integer> rightSideViewRecursion(TreeNode root) {

        List<Integer> list = new ArrayList<>();
        if(root == null)
            return list;
        list.add(root.val);
        getRightTreeValue(root.right, list);
        return list;
    }

    public void getRightTreeValue(TreeNode node, List<Integer> list){
        if (node == null)
            return;
        list.add(node.val);
        getRightTreeValue(node.right, list);
    }

    public static List<Integer> rightSideView(TreeNode root) {

        List<Integer> list = new ArrayList<>();
        if (root == null)
            return list;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        list.add(root.val);
        while (queue.size() > 0){
            TreeNode curr = queue.poll();
            if (curr == null){
                if (queue.isEmpty()){
                    break;
                }else{
                    list.add(((LinkedList<TreeNode>)queue).getLast().val);
                    queue.add(null);
                    continue;
                }
            }


            if (curr.left != null){
                queue.add(curr.left);
            }
            if (curr.right != null){
                queue.add(curr.right);
            }
        }

        return list;
    }

    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root = buildTree.buildTree(arr);

        List<Integer> list = rightSideView(root);
        list.stream().forEach(x->
        {
            System.out.println(x);
        });

    }
}
