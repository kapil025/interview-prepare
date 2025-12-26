package com.learning.Neetcode150.Array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {

    public static void main(String[] args) {
        int[] nums={1,2,2,3,3,3};
        int k=2;
        System.out.print(topKFrequent(nums, k));
    }

    public static int[] topKFrequent(int[] nums, int k) {

        if(nums.length == 1){
            return nums;
        }
        Map<Integer,List<Integer>> map = new HashMap<>();

        for(int i=0; i< nums.length;i++){
            int num1 = nums[i];
            for (int j = i+1; j< nums.length; j++){
                int num2 = nums[j];
                if(num1 == num2){
                    List<Integer> list = map.get(num1);
                    if(list == null){
                        list = new ArrayList<>();
                        map.put(num1,list);
                    }
                    list.add(num2);

                }
            }

        }

        return map.keySet().stream().limit(k).mapToInt(Integer::intValue).toArray();
    }
}
