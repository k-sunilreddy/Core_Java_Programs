
package com.collections.stack;

import java.util.Stack;

public class TestStack2 {

    public static void main(String[] args) {

        String str = "{[()]}";

        Stack<Character> stack = new Stack<>();

        boolean isValid = true;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Step 1: Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {

                stack.push(ch);
            }

            // Step 2: Check closing brackets
            else {

                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                // Step 3: Check matching brackets
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {

                    isValid = false;
                    break;
                }
            }
        }

        // Step 4: Check remaining brackets
        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }
}
