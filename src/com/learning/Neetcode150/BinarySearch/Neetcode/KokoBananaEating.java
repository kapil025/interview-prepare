package com.learning.Neetcode150.BinarySearch.Neetcode;

import java.util.Arrays;

public class KokoBananaEating {

    public static int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = Arrays.stream(piles).max().getAsInt();
        while (left < right){
            int mid = left + (right - left)/2;
            if(canEat(piles,mid, h)){
                right = mid;
            }else{
                left = mid + 1;
            }
        }

        //Input: piles = [1,4,3,2], h = 9

        return left;
    }

    public static boolean canEat(int[] piles, int hourly, int h){
        int sum = 0;
        for (int i = 0; i< piles.length;i++) {
            int temp = piles[i]%hourly > 0 ? piles[i]/hourly +1 : piles[i]/hourly;
            sum = sum + temp;
        }
        return sum <=h;
    }

    //BruteForce

    public static int minEatingSpeedBF(int[] piles, int h) {

        //Input: piles = [1,4,3,2], h = 9
        int ans = 1;
        ans = getSUm(piles,h,ans);;
        return ans;
    }

    public static int getSUm(int[] piles, int h, int ans) {
        int sum = 0;
        for (int i = 0; i < piles.length; i++) {
            int val = piles[i];

            int temp = val % ans > 0 ? (val / ans) + 1 : (val / ans);
            sum = sum + temp;
            if (h < sum) {
                ans++;
                return getSUm(piles, h, ans);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] piles = {1,4,3,2};
        int h = 9;
        System.out.println(minEatingSpeed(piles,h));
    }
}
