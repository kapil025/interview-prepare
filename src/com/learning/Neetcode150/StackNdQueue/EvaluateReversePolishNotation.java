package com.learning.Neetcode150.StackNdQueue;

import java.util.Stack;

public class EvaluateReversePolishNotation {

    public static int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack();

        for(String token : tokens){
            Integer number = isNumber(token);
            if(number != null){
                stack.push(number);
            }else {
                if("+".equals(token)){
                    int ans = addStackNumbers(stack);
                    stack.push(ans);
                }else if("-".equals(token)){
                    int ans = subtractStackNumbers(stack);
                    stack.push(ans);
                }else if("*". equals(token)){
                    int ans =  multiplyStackNumber(stack);
                    stack.push(ans);
                }else{
                    // token is /if()
                    int ans =  devideStackNumber(stack);
                    stack.push(ans);
                }
            }
        }

        return  stack.peek();
    }

    private static int addStackNumbers(Stack<Integer> stack){
        int right = 0;
        int left = stack.pop();
        if(!stack.empty()){
            right = stack.pop();
        }

        return left + right;
    }

    private static int subtractStackNumbers(Stack<Integer> stack){
        int right = 0;
        int left = stack.pop();
        if(!stack.empty()){
            right = stack.pop();
        }

        return right - left;
    }

    private static int multiplyStackNumber(Stack<Integer> stack){
        int left = stack.pop();
        int right = 1;
        if(!stack.empty()){
            right = stack.pop();
        }
        return left*right;
    }

    private static int devideStackNumber(Stack<Integer> stack){
        int left = stack.pop();
        int right = 1;
        if(!stack.empty()){
            right = stack.pop();
        }
        return right/left;
    }




    public static Integer isNumber(String token){
        try{
            return Integer.valueOf(token);
        }catch (Exception exception){
            return null;
        }
    }

    public static void main(String[] args) {

        String[] tokens = {"1","2","+","3","*","4","-"};
        System.out.print(evalRPN(tokens));
    }
}
