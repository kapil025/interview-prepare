package com.learning.Neetcode150.StackNdQueue;

import java.util.Stack;

public class LargestRectangleOfHistogram {

    public static void main(String[] args) {
        int[] heights = {7, 1, 7, 2, 2, 4};

        largestRectangleArea(heights);
    }
    public static int largestRectangleArea(int[] heights) {

        int n = heights.length;
        int ans = 0;

        int[] right = new int[n];
        int[] left = new int[n];

        Stack<Integer> s = new Stack<>();
        // need to calculate right

        for(int i=n-1;i>=0;i--){
            while (!s.empty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }
            right[i] = s.empty() ? n : s.peek();
            s.push(i);
        }

        while (!s.empty()){
            s.pop();
        }

        for(int i=0;i<n;i++){
            while (!s.empty() &&heights[s.peek()] >= heights[i]){
                s.pop();
            }
            left[i] = s.empty() ? -1 : s.peek();
            s.push(i);
        }
        //need to calculate left


        for(int i=0;i< n; i++){
            int currentArea = heights[i] * (right[i] - left[i] - 1);
            ans = Math.max(ans, currentArea);
        }
        return ans;
    }

}
