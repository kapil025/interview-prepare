package com.learning.Neetcode150.TwoPointer;

public class ContainerWithMostWater {

    public static void main(String[] args) {

        int[] nums = {2,2,2};
        System.out.print(maxArea(nums));

    }

    public static int maxArea(int[] heights) {

        int highest = 0;

        for(int i=0;i< heights.length;i++){
            int left = heights[i];
            int k = 0;
            int max = 1;
            for (int j=i+1;j<heights.length;j++){
                int right = heights[j];
                if(left < right){
                    max = left*k;
                }else {
                    max = right * k;
                }
                k = k+1;
            }
            highest = Math.max(max, highest);
        }

        return highest;
    }



    public static int maxArea1(int[] heights) {

        int highest = 0;

        for(int i=0;i< heights.length;i++){
            int left = heights[i];

            for (int j=i+1;j<heights.length;j++){
                int right = heights[j];
                int weidgt = j - i;
                int area = right < left ? right * weidgt : left * weidgt;
                highest = Math.max(area, highest);
            }

        }

        return highest;
    }


}
