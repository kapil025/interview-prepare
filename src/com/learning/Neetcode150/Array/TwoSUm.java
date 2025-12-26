package com.learning.Neetcode150.Array;

public class TwoSUm {

    public static void main(String[] args) {
        /*
         *   Input:
                nums = [3,4,5,6], target = 7
               Output: [0,1]
         *  */

       int[] nums={5,5};
        int target=10;
        twoSum(nums,target);

    }

    public static int[] twoSum(int[] nums, int target) {
        int num1 = 0;
        int num2 = 0;
        boolean isMatchFOund = false;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j] == target){
                    num1 = i;
                    num2 = j;
                    isMatchFOund = true;
                    break;
                }
            }
            if(isMatchFOund)
                break;
        }

        return new int[]{num1,num2};
    }
}
