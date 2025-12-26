package com.learning.Neetcode150.TwoPointer;

public class TrappingRainWater {


    public static void main(String[] args) {

        int[] h = {0,2,0,3,1,0,1,3,2,1};
        System.out.print(trap(h));
    }

    public static int trap(int[] height) {

        int ans = 0;
        int[] lefMax = new int[height.length];

        int lMax = height[0];
        lefMax[0] = lMax;
        for(int i = 1; i<height.length;i++){
            lefMax[i] = Math.max(lefMax[i-1],height[i]);
        }

        int[] rightMax = new int[height.length];

        int rMax = height[height.length-1];
        rightMax[rightMax.length-1] = rMax;
        for(int i= height.length-2;i>=0;i--){
            rightMax[i] = Math.max(rightMax[i+1], height[i]);
        }

        for(int i=0;i<height.length;i++){
            ans = ans + Math.min(lefMax[i], rightMax[i]) - height[i];
        }

        return ans;
    }
}
