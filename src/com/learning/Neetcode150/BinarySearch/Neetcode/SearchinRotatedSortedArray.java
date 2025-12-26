package com.learning.Neetcode150.BinarySearch.Neetcode;

public class SearchinRotatedSortedArray {

    //BruteForce

    public int searchBF(int[] nums, int target) {

        int index = -1;
        for (int i=0;i<nums.length;i++){

            int val = nums[i];
            if(target == val){
                index = i;
                break;
            }


        }
        return index;
    }

    public static int search(int[] arr, int target) {
        // 3,4,5,6,1,2
        int left = 0;
        int right = arr.length - 1;

        while (left <= right){
            int mid = left + (right-left)/2;

            if(arr[mid] == target){
                return mid;
            }

            if(arr[mid] >= arr[left]){// apply in left
                if(target >= arr[left] && target <= arr[mid]){
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }
            }else{
                if(target >= arr[mid] && target <= arr[right]){
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }

            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] input = {3,4,5,6,0,1,2};
        int target = 1;

        int ans = search(input, target);
        System.out.println(ans);
    }
}
