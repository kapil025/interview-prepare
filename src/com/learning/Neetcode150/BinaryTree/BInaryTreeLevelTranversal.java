package com.learning.Neetcode150.BinaryTree;

import java.util.*;

public class BInaryTreeLevelTranversal {

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if (root == null)
            return list;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()){
            List<Integer> list1 = new ArrayList<>();
            for (int i = queue.size();i>0;i--){
                TreeNode node = queue.poll();
                if (node != null){
                    list1.add(node.val);
                    if (node.left != null)
                        queue.add(node.left);
                    if (node.right != null)
                        queue.add(node.right);
                }
            }

            if(!list1.isEmpty())
                list.add(list1);
        }
        return list;
    }

    public static void main(String[] args) {
      BInaryTreeLevelTranversal b = new BInaryTreeLevelTranversal();


        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right = new TreeNode(3);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        List<List<Integer>> l = b.levelOrder(root);
        System.out.println(l);
    }
}
