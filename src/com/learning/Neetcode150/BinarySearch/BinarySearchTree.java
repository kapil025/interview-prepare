package com.learning.Neetcode150.BinarySearch;

import java.util.Arrays;
import java.util.List;

public class BinarySearchTree {


    public BstNode insert(BstNode root,int val){
        if(root == null){
            root = new BstNode(val);
            return root;
        }
        if(root.val > val){
            root.left = insert(root.left,val);
        }else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    public BstNode build_BST(List<Integer> arr){
        return arr.stream().reduce(null,(root, val) -> insert(root, val), (a,b)->a);
    }

    public void in_order(BstNode bstNode){
        if (bstNode == null)
            return;

        in_order(bstNode.left);
        System.out.print(bstNode.val + " ");
        in_order(bstNode.right);
    }

    public boolean search(BstNode bstNode, int key){
        if(bstNode == null)
            return false;
        if(bstNode.val == key)
            return true;

        if(bstNode.val > key){
            return search(bstNode.left, key);
        }else {
            return search(bstNode.right, key);
        }

    }

    public BstNode delete(BstNode root, int key){
        if (root == null){
            return null;
        }

        if (root.val > key){
            root.left = delete(root.left, key);
        }else if (root.val < key){
            root.right = delete(root.right, key);
        }else{
            // this case means is root.key is equal to key
            // Step needs to follow
            // 1. find the in order successor (IS)
            // 2. root will be replace with IS
            // 3. delete the IS node
            // logically IS allways left most smallest value to right node

            if(root.left == null && root.right == null){
                return null;
            }else if(root.left == null){
             return root.right;
            }else if(root.right == null) {
                return root.left;
            }else{
                BstNode is =  getInorderSuccessor(root.right);
                root.val = is.val;
                root.right = delete(root.right, is.val);
            }

        }
        return root;
    }

    private BstNode getInorderSuccessor(BstNode bstNode) {
        while (bstNode != null && bstNode.left != null){
            bstNode = bstNode.left;
        }
        return bstNode;
    }


    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        List<Integer> list = Arrays.asList(3,2,1,5,6,4);
        BstNode bstNode = bst.build_BST(list);

        bst.in_order(bstNode);

        System.out.println("search : 6 : "+ bst.search(bstNode, 6));
        System.out.println("search : 8 : "+ bst.search(bstNode, 8));

        bst.delete(bstNode, 5);

        System.out.println("search : 5 : "+ bst.search(bstNode, 5));


    }
}
