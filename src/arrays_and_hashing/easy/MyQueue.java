package arrays_and_hashing.easy;

import java.util.Stack;

public class MyQueue {

    private Stack<Integer> input;
    private Stack<Integer> output;
    private int front;

    public MyQueue() {
        input = new Stack<>();
        output = new Stack<>();
    }

    public void push(int x) {
        input.push(x);
    }

    public int pop() {
        int p = peek();
        output.pop();
        return p;
    }

    public int peek() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        return output.peek();
    }

    public boolean empty() {
        return input.empty() && output.empty();
    }
}
