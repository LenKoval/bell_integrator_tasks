package ru.bi.kovaleva.task03;

import java.util.Stack;

public class Task03 {

    public static void main(String[] args) {
        System.out.println(isBalanced("()"));
        System.out.println(isBalanced("({[]})"));
        System.out.println(isBalanced("(]"));
        System.out.println(isBalanced("([)]"));
    }

    public static boolean isBalanced(String str) {
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!isMatchingBrackets(top, ch)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean isMatchingBrackets(char open, char close) {
        return (open == '(' && close == ')') || (open == '{' && close == '}') || (open == '[' && close == ']');
    }
}
