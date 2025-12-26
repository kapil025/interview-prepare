package com.learning.Neetcode150.Array;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    public static void main(String[] args) {
        int[] nums = {2,20,4,10,3,4,5};
        System.out.print(longestConsecutive(nums));
    }

    public static int longestConsecutive(int[] nums) {

        int longest = 1;
        Set<Integer> numSet = new HashSet<>();
        for(int num : nums){
            numSet.add(num);
        }

        for(int n : nums){
            if(!numSet.contains(n - 1)){
                int length = 0;
                while (numSet.contains(n + length)){
                    length += 1;
                }
                longest = Math.max(length, longest);
            }
        }


        return longest;
    }
}
