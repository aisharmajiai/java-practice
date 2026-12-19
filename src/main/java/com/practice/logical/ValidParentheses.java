package com.practice.logical;

import java.util.Stack;


public class ValidParentheses {

    // Validate a string containing only parentheses, braces and brackets.
    private static Boolean isValid(String str) {
        if(str == null) {
            return false;
        }

        Stack<Character> stack = new Stack<>();

        for ( char ch : str.toCharArray()) {
            if(ch == '(' || ch == '[' || ch == '{'){
                stack.push(ch);
            } else {
                if(stack.isEmpty()){
                    System.out.println(false);
                    return false;
                }

                char top = stack.pop();

                if((ch == ')' && top != '(') || (ch == ']' && top != '[') ||(ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }


    public static void main(String[] args) {
        
        String s = "()[]{}";
        System.out.println(isValid(s));
    }

   
}
