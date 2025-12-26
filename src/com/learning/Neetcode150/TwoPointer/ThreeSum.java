package com.learning.Neetcode150.TwoPointer;

import java.util.*;

public class ThreeSum {

    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};
        List<List<Integer>> list = threeSum(nums);
        System.out.print(list);
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();

        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){

            for (int j=i+1;j<nums.length;j++){

                for (int k=j+1;k<nums.length;k++){
                    List<Integer> list1 = new ArrayList<>();
                    if(nums[i] + nums[j] + nums[k] == 0){
                        list1.add(nums[i]);
                        list1.add(nums[j]);
                        list1.add(nums[k]);
                    }
                    if(list1.size()>0){
                        set.add(list1);
                    }
                }


            }

        }
        return new ArrayList<>(set);
    }
}
