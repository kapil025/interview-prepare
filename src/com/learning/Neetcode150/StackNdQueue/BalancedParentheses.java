package com.learning.Neetcode150.StackNdQueue;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class BalancedParentheses {

    public static void main(String[] args) {
        String s = "]";
        System.out.print(isValid(s));
    }
    public static boolean isValid(String s) {

        Map<String, String> map = new HashMap<>();
        map.put(")","("); map.put("]", "["); map.put("}", "{");
        
        Stack stack = new Stack();
        char[] charArr = s.toCharArray();
        for (char c : charArr) {
            String bracket = String.valueOf(c);
            String openingBracket = getOpeningBracket(bracket);
            if(openingBracket != null){
                stack.push(openingBracket);
            }else{
                openingBracket = map.get(bracket);
                if(!stack.empty() && stack.peek().equals(openingBracket) ){
                    stack.pop();
                }else {
                    return false;
                }
            }
        }
        
        
        return stack.empty() ? true  : false;
    }

    private static String getOpeningBracket(String bracket){
        if(bracket.equals("(")){
            return "(";
        }else if(bracket.equals("[")){
            return "[";
        }else if(bracket.equals("{")){
            return "{";
        }
        return null;
    }
}
