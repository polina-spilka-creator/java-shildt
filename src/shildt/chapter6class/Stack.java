package shildt.chapter6class;

import java.sql.SQLOutput;

public class Stack {
    int [] stack = new int [10];
    int pointer = -1;

    public void push(int i) {
        if (pointer == 9) {
            System.out.println("Stack is full");
            return;
        }
        pointer += 1;
        stack[pointer] = i;

    }

    public int pull() {
        if (stack[pointer] == -1) {
            System.out.println("Stack is empty");
            return 0;
        }
        return stack[pointer--];
    }
}
