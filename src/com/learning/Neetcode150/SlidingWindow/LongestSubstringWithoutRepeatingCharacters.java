package com.learning.Neetcode150.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {

        String s = "pwwkew";
        System.out.print(lengthOfLongestSubstring1(s));
    }

    public static int lengthOfLongestSubstring(String s) {

        char[] chaArr = s.toCharArray();
        Set<String> set = new HashSet<>();

        for(int i = 0;i<chaArr.length;i++){
            String subStr = String.valueOf(chaArr[i]);
            for(int j = i;j<chaArr.length;j++){
                String subStr2 = String.valueOf(chaArr[j]);
                if(!subStr.contains(subStr2)){
                    set.add(subStr+subStr2);
                    subStr = subStr+subStr2;
                }
            }
        }

        int ans = 1;
        for (String str:set) {
            ans = Math.max(ans, str.length());
        }
        return ans;
    }


    public static int lengthOfLongestSubstring1(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left++)); // shrink from left
            }
            set.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
