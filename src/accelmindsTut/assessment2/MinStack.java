package accelmindsTut.assessment2;

import java.util.*;
import java.util.Stack;

class MinStack {
    public int[] evalMinStack(String[] operations, int[][] values) {
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> minStack = new Stack<>();

        int[] res = new int[operations.length];

        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("MinStack")) {
                stack.clear();
                minStack.clear();
                res[i] = 0;
            }
            else if (operations[i].equals("push")) {
                // Safely check if values[i] has elements before accessing
                if (values[i] != null && values[i].length > 0) {
                    int x = values[i][0];
                    stack.push(x);
                    if (minStack.isEmpty() || x <= minStack.peek()) {
                        minStack.push(x);
                    }
                }
                res[i] = 0;
            }
            else if (operations[i].equals("pop")) {
                if (!stack.isEmpty()) {
                    int removed = stack.pop();
                    if (!minStack.isEmpty() && removed == minStack.peek()) {
                        minStack.pop();
                    }
                }
                res[i] = 0;
            }
            else if (operations[i].equals("top")) {
                res[i] = stack.isEmpty() ? 0 : stack.peek();
            }
            else if (operations[i].equals("getMin")) {
                res[i] = minStack.isEmpty() ? 0 : minStack.peek();
            }
        }
        return res;
    }
}