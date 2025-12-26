package com.learning.Neetcode150.LinkedList;

public class FindtheDuplicateNumber {

    public int findDuplicate(int[] nums) {

        int slow = nums[0];
        int fast = nums[1];

        for (int i=0;i<nums.length-1;i++){
            if(slow == fast){
                return nums[i];
            }
            slow = nums[i];
            fast = nums[i+1];
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,4};
        FindtheDuplicateNumber g = new FindtheDuplicateNumber();
        System.out.println(g.findDuplicate(nums));
    }
}
