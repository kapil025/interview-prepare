package com.learning.Neetcode150.BinarySearch.Neetcode;

import java.util.Arrays;

public class MedianofTwoSortedArrays {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int totalLength = nums1.length + nums2.length;

        int[] arr = new int[totalLength];
        for (int i=0;i<nums1.length;i++){
            arr[i] = nums1[i];
        }

        for (int j = 0;j<nums2.length;j++){
            arr[nums1.length + j] = nums2[j];
        }

        Arrays.sort(arr);

        if(totalLength%2 >0){
            return arr[totalLength/2];

        }else {
            int a1 = (totalLength/2)-1;
            int a2 = a1+1;

            return (arr[a1]+arr[a2])*1.0/2.0;
        }

    }

    public static void main(String[] args) {
        int[] nums1 = {1,3};
        int[] nums2 = {2,4};
        double mediun = findMedianSortedArrays(nums1, nums2);
        System.out.println(mediun);
    }
}
