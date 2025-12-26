package com.learning.Neetcode150.Array;

public class ProductsofArrayExceptSelf {
    public static void main(String[] args) {

    }

    public static int[] productExceptSelf(int[] nums) {
        int size = nums.length;
        int[] output = new int[size];

        for(int i=0;i<size;i++){
            int out = 1;
            for(int j=0;j<size;j++){
                if(i!=j){
                    out = out*nums[j];
                }
            }
            output[i] = out;
        }
        return output;
    }
}
