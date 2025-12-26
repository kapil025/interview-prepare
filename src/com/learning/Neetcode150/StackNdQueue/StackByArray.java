package com.learning.Neetcode150.StackNdQueue;

import java.util.Stack;

public class StackByArray {

    private int maxSize;
    private int[] stack;
    private int top;

    // Constructor
    public StackByArray(int size) {
        maxSize = size;
        stack = new int[maxSize];
        top = -1;  // stack is empty
    }

    // Push operation
    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack overflow! Cannot push " + value);
            return;
        }
        stack[++top] = value;
        System.out.println(value + " pushed to stack");
    }

    // Pop operation
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow! Cannot pop");
            return -1;
        }
        return stack[top--];
    }

    // Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    // Check if empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if full
    public boolean isFull() {
        return top == maxSize - 1;
    }

    // Display stack
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

    // Main method for testing
    public static void main(String[] args) {
        StackByArray stack = new StackByArray(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.display(); // Stack elements: 10 20 30

        System.out.println("Top element: " + stack.peek()); // 30

        stack.pop();
        stack.display(); // Stack elements: 10 20
    }
}
