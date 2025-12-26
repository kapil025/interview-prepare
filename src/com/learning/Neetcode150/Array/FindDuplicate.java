package com.learning.Neetcode150.Array;

import java.util.Arrays;

public class FindDuplicate {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 1;
        int i = 0;
        while(nums.length != i){
            if(nums[slow] == nums[fast]){
                return nums[slow];
            }
            i++;
            slow = slow + 1;
            fast = fast + 2;
            if(fast >= nums.length){
                fast = nums.length -1;
            }
        }

        Arrays.sort(nums);
        for(int j = 0;j<nums.length-1;j++){
            if(nums[j] == nums[j+1]){
                return nums[j];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        FindDuplicate findDuplicate = new FindDuplicate();
        int[] nums = {3,1,3,4,2};
        int ans = findDuplicate.findDuplicate(nums);
        System.out.print(ans);
    }
}
