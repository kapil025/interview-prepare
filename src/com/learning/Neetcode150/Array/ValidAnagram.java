package com.learning.Neetcode150.Array;

import java.util.Arrays;

public class ValidAnagram {

    public static void main(String[] args) {

        String s = "racecar";
        String t = "carrace";
        boolean result = isAnagram(s,t);
        System.out.print(result);
    }

    public static boolean isAnagram(String s, String t) {

        char[] sCHar = s.toCharArray();
        char[] tChar = t.toCharArray();
        if(sCHar.length != tChar.length){
            return false;
        }
        Arrays.sort(sCHar);
        Arrays.sort(tChar);
        boolean isAnagram = true;
        for(int i =0;i<sCHar.length;i++){
                if(sCHar[i] != tChar[i]){
                    isAnagram = false;
                    break;
            }
        }
        return isAnagram;
    }
}
