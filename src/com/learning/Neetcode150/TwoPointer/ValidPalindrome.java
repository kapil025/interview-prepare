package com.learning.Neetcode150.TwoPointer;

public class ValidPalindrome {

    public static void main(String[] args) {
        String s = "Was it a car or a cat I saw?";
        isPalindrome(s);
    }

    public static boolean isPalindrome(String s) {
        char[] charArr= s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(char c : charArr){
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }
        }
        return sb.toString().equals(sb.reverse().toString());
    }
}
