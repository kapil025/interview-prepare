package com.learning.Neetcode150.BinarySearch.Neetcode;

public class Searcha2DMatrix {

    class Node{
        public int val;
        public Node left;
        public Node right;
    }

    public Node insert(Node root, int val){
        if (root == null){
            root = new Node();
            root.val = val;
            return root;
        }

        if(root.val > val)
            root.left = insert(root.left, val);
        else
            root.right = insert(root.right, val);

        return root;
    }

    public Boolean search(Node node, int target){
        if (node == null)
            return false;

        if(node.val == target)
            return true;

        if (node.val > target)
            return search(node.left, target);
        else
            return search(node.right, target);
    }


    public boolean searchMatrix(int[][] matrix, int target) {

        Node node = null;

        for (int i=0 ; i<matrix.length;i++){
            int[] subMatrics = matrix[i];
            for (int j = 0;j<subMatrics.length;j++){
                int val = matrix[i][j];
                node = insert(node, val);
            }
        }

        return search(node, target);
    }

    public static void main(String[] args) {
        Searcha2DMatrix searcha2DMatrix = new Searcha2DMatrix();
        
        int[][]  matrix={{1,2,4,8},{10,11,12,13},{14,20,30,40}};
        int target=10;

        System.out.println(searcha2DMatrix.searchMatrix(matrix, target));
    }
}
