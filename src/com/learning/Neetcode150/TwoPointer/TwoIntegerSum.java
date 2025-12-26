package com.learning.Neetcode150.TwoPointer;

public class TwoIntegerSum {

    public static void main(String[] args) {

    }

    public static int[] twoSum(int[] numbers, int target) {

        int first = 0;
        int second = 0;

        for (int i = 0;i< numbers.length;i++){

            for(int j=0;j<numbers.length;j++){
                if(numbers[i]+numbers[j] == target){
                    first = numbers[i];
                    second = numbers[j];
                    return new int[]{first,second};
                }
            }
        }

        return new int[]{first,second};
    }
}
