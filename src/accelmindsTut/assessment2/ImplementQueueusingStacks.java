package accelmindsTut.assessment2;


import java.util.Arrays;
import java.util.Stack;

public class ImplementQueueusingStacks {

    public int[] queueUsingStacks(int[] operations, int[] values) {

        Stack<Integer> inputStack = new Stack<>();
        Stack<Integer> outputStack = new Stack<>();

        // Maximum possible results = operations.length
        int[] result = new int[operations.length];

        int resultIndex = 0;

        for (int i = 0; i < operations.length; i++) {

            // 0 = enqueue
            if (operations[i] == 0) {

                inputStack.push(values[i]);
            }

            // 1 = dequeue
            else if (operations[i] == 1) {

                // Move elements only when outputStack is empty
                if (outputStack.isEmpty()) {

                    while (!inputStack.isEmpty()) {
                        outputStack.push(inputStack.pop());
                    }
                }

                if (outputStack.isEmpty()) {
                    result[resultIndex++] = -1;
                } else {
                    result[resultIndex++] = outputStack.pop();
                }
            }

            // 2 = peek
            else if (operations[i] == 2) {

                // Move elements only when outputStack is empty
                // Move elements only when outputStack is empty
                if (outputStack.isEmpty()) {

                    while (!inputStack.isEmpty()) {
                        outputStack.push(inputStack.pop());
                    }
                }

                if (outputStack.isEmpty()) {
                    result[resultIndex++] = -1;
                } else {
                    result[resultIndex++] = outputStack.peek();
                }
            }
        }

        // Return only dequeue/peek results
        int[] finalResult = new int[resultIndex];

        for (int i = 0; i < resultIndex; i++) {
            finalResult[i] = result[i];
        }

        return finalResult;

    }

    public static void main(String[] args) {
        ImplementQueueusingStacks obj = new ImplementQueueusingStacks();
        // Example 1
        int[] operations = {0, 0, 2, 1, 1, 1};
        int[] values = {1, 2, 0, 0, 0, 0};

        int[] result = obj.queueUsingStacks(operations, values);
        System.out.println(Arrays.toString(result));
    }

}