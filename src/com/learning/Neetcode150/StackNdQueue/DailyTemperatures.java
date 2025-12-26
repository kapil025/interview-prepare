package com.learning.Neetcode150.StackNdQueue;

public class DailyTemperatures {

    public static void main(String[] args) {
        int[] te = {30,38,30,36,35,40,28};
        int[] resp = dailyTemperatures(te);
        System.out.print(resp);
    }

    public static int[] dailyTemperatures(int[] temperatures) {

        int[] response = new int[temperatures.length];

        for (int i=0;i<temperatures.length;i++){

            int temp = temperatures[i];
            int highWarm = 0;
            int j=i;
            while (temp >= highWarm){
                j++;
                if(j == temperatures.length){
                    j = 0;
                    break;
                }
                highWarm = temperatures[j];

            }
            response[i] = j==0 ?0: j-i;
        }

        return response;
    }
}
