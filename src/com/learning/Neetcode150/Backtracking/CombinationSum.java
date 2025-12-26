package com.learning.Neetcode150.Backtracking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CombinationSum {

    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> combination = new ArrayList<>();
        helper(nums,0, combination, answer, target);
        return answer;
    }

    public void helper(int[] nums, int i, List<Integer> combination, List<List<Integer>> ans, int target){

        if(i == nums.length && target < 0){
            return;
        }

        if (target == 0){
            ans.add(combination);
            return;
        }
        //include case
        combination.add(nums[i]);

        // single time element added
        helper(nums,i+1,combination,ans,target-nums[i]);

        // multiple time element added
        helper(nums,i,combination,ans,target-nums[i]);

        // exclude case
        combination.remove(nums[i]);
        helper(nums,i+1,combination,ans,target);
    }

    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        String prefix = "";
        for (String key : map.keySet()){
            if (key.contains(prefix)){
                return;
            }
        }
        Boolean dd = map.get(prefix) != null;
    }
}
