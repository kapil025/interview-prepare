package com.learning.Neetcode150.Array;

import java.util.HashMap;
import java.util.Map;

public class DUplicate {

    public static void main(String[] args){
        int[] nums = {1,2,3,3};
            System.out.println("kapil : "+hasDuplication(nums));
    }

    public static boolean hasDuplication(int[] nums){
        boolean hasDuplicate = false;
        Map<Integer, Boolean> numMap = new HashMap<Integer, Boolean>();
        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            if(numMap.containsKey(num)){
                hasDuplicate = true;
                break;
            }else{
                numMap.put(num,true);
            }
        }
        return hasDuplicate;
    }
}
