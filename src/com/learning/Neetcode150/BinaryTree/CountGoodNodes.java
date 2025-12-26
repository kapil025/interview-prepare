package com.learning.Neetcode150.BinaryTree;

public class CountGoodNodes {

    public int goodNodes(TreeNode root) {
        return helper(root,0,Integer.MIN_VALUE);
    }

    public int helper(TreeNode node, int ans, int prevValue){
        if (node == null)
            return 0;

        int rootAnswer = 0;
        if (node.val >= prevValue){
            rootAnswer = 1;
            prevValue = node.val;
        }
        ans = ans + rootAnswer;
        int leftAns = helper(node.left, ans, prevValue);
        int rightAns = helper(node.right, ans, prevValue);
        return leftAns+rightAns+rootAnswer;
    }
}
