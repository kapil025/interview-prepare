package com.learning.Neetcode150.BinarySearch.Neetcode;

import java.util.Arrays;

public class MinimumRotatedArray {

    public static void main(String[] args) {

        /*
        Input: nums = [3,4,5,6,1,2]

        Output: 1
         */
        int[] nums = {3,4,5,6,1,2};
        int output = findMin(nums);
        System.out.println(output);
    }


    public static  int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while(left < right){
            int mid = left + (right - left)/2;

            if(nums[mid] < nums[right]){
                right = mid;
            }else{
                left = mid + 1;
            }
        }

        return nums[left];
    }
}
