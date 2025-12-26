package com.learning.Neetcode150.BinaryTree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class KthSmallestElement {

    List<Integer> list = new ArrayList<>();
    public int kthSmallest(TreeNode root, int k) {
        if (root == null)
            return -1;

        Collections.sort(list);
        return list.get(k-1);

    }

    public void convertNodeToArray(TreeNode root){
        if (root == null)
            return;

        list.add(root.val);
        convertNodeToArray(root.left);
        convertNodeToArray(root.right);

    }
}
