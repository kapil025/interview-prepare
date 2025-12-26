package com.learning.Neetcode150.BinaryTree;

public class IdenticalTree {

    public boolean isIdenticalTrees(TreeNode node1, TreeNode node2){
        if(node1 == null || node2 == null){
            return node1 == node2;
        }

        return node1.val == node2.val && isIdenticalTrees(node1.left, node2.left)
                && isIdenticalTrees(node1.right, node2.right);
    }

    public boolean isSubtreeAvailable(TreeNode tree1, TreeNode tree2){
        if (tree1 == null)
            return tree2 == null;
        if (isIdenticalTrees(tree1, tree2))
            return true;

        return isSubtreeAvailable(tree1.left, tree2) || isSubtreeAvailable(tree1.right, tree2);

    }


    public static void main(String[] args) {
        BuildTree buildTree = new BuildTree();
        int[] arr1 = {1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        TreeNode root1 = buildTree.buildTree(arr1);

        //BuildTree.index = -1;
        int[] arr2 = {3,4,-1,-1,5,-1,-1};

        TreeNode root2 = buildTree.buildTree(arr2);

        IdenticalTree identicalTree = new IdenticalTree();
       // System.out.println(identicalTree.isIdenticalTrees(root1, root2));

        System.out.println(identicalTree.isSubtreeAvailable(root1, root2));

    }
}
