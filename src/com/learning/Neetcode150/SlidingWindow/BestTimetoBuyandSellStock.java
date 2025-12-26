package com.learning.Neetcode150.SlidingWindow;

public class BestTimetoBuyandSellStock {

    public static void main(String[] args) {

    }

    public int maxProfit(int[] prices) {

        int ans =0;

        for(int i = 0;i< prices.length;i++){

            int profit = 0;
            int buy = prices[i];

            for(int j=i;j<prices.length;j++){
                int sell = prices[j];
                profit = Math.max((sell - buy), profit);
            }
            ans = Math.max(profit, ans);
        }

        return ans;
    }
}
