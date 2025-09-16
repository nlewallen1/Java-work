// Completed in Spring 2025
// converts infix expressions to postfix expressions using stacks
package csc310hw5;

import java.util.Scanner;

public class CSC310HW5 {

    public static void main(String[] args) {
        // expression variable
        String e;
        boolean run = true;
        // main loop
        while (run) {
            Scanner input = new Scanner(System.in);
            // new char stack
            CharStack charStack = new CharStack(10);
            // new int stack
            IntStack intStack = new IntStack(10);


            System.out.println("Enter an infix expression: ");
            while (true) {
                try {
                    e = input.nextLine();


                    for (int i = 0; i < e.length(); i++) {
                        // check if a letter exists (cant do the math) AND if divide by 0
                        if (e.charAt(i) >= 'a' && e.charAt(i) <= 'z') {
                            throw new Exception("Letter found");
                        }

                        if (i > 0) {
                            // check if two operators in a row
                            if ((e.charAt(i) == '+' || e.charAt(i) == '-' || e.charAt(i) == '*' || e.charAt(i) == '/')
                                    && (e.charAt(i - 1) == '+' || e.charAt(i - 1) == '-' || e.charAt(i - 1) == '*' ||
                                    e.charAt(i - 1) == '/')) {
                                throw new Exception("Double operator");
                            }
                        }
                        if (i < e.length() - 1) {
                            // check for /0
                            if (e.charAt(i) == '/' && e.charAt(i + 1) == '0') {
                                throw new Exception("Divide by zero error ");
                            }
                        }

                    }
                    // no exceptions
                    break;
                } catch (Exception ex) {
                    System.out.println("Please enter a valid expression.");
                }
            }

            // convert to postfix
            e = charStack.convertInfix(e);
            System.out.println("Postfix: " + e);

            // display result
            System.out.println("Result: " + intStack.calcPostFix(e));

            System.out.println("\nRun again?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            int u;
            while (true) {
                try {
                    // input
                    u = input.nextInt();
                    if ((u != 1) && (u != 2)) {
                        throw new Exception("Wrong number");
                    }
                    // good input
                    break;
                } catch (Exception ex) {
                    System.out.println("Enter 1 or 2.");
                }
            }

            if (u == 2) {
                run = false;
            }

        } // end main loop
    }

}

class CharStack {
    private int maxSize;
    private char[] stackArray;
    private int top;

    // stack constructor
    public CharStack(int s) {
        maxSize = s;
        stackArray = new char[maxSize];
        top = -1; // no items yet
    }

    // put item on top of stack
    public void push(char j) {
        // increment top, insert
        stackArray[++top] = j;
    }

    // take item from top
    public char pop() {
        // access item and decrement top
        return stackArray[top--];
    }

    // peek at top

    public char peek() {
        return stackArray[top];
    }

    // true if empty
    public boolean isEmpty() {
        return (top == -1);
    }

    // true if full
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    // infix to postfix
    public String convertInfix(String s) {
        char t;
        String e = "";
        // loop through entire expression
        for (int i = 0; i < s.length(); i++) {
            t = s.charAt(i); // get character at i

            // if 0-9,
            if (t >= '0' && t <= '9') {
                e += t;
            }
            // push (
            else if (t == '(') {
                push(t);
            } else if (t == ')') {
                // until (, pop
                while (peek() != '(') {
                    e += pop();
                }
                pop(); // remove (
            } else { // t is an operator

                // add to stack if empty
                if (isEmpty()) {
                    push(t);
                }
                // if stack is not empty
                else {

                    // if t could encounter lower precedence
                    if (t == '*' || t == '/') {
                        while (!isEmpty() && peek() != '(' && peek() != '+' && peek() != '-') {
                            e += pop();
                        }
                    }
                    // already low precedence
                    else {
                        // if top of stack has high precedence operator
                        while (!isEmpty() && peek() != '(') {
                            e += pop();
                        }
                    }
                    // push new operator
                    push(t);
                }


            }
        }
        // add any final operators into the stack
        while (!isEmpty()) {
            e += pop();
        }
        return e;
    }

}

class IntStack {
    private int maxSize;
    private int[] stackArray;
    private int top;

    // stack constructor
    public IntStack(int s) {
        maxSize = s;
        stackArray = new int[maxSize];
        top = -1; // no items yet
    }

    // put item on top of stack
    public void push(int j) {
        // increment top, insert
        stackArray[++top] = j;
    }

    // take item from top
    public int pop() {
        // access item and decrement top
        return stackArray[top--];
    }

    // peek at top

    public int peek() {
        return stackArray[top];
    }

    // true if empty
    public boolean isEmpty() {
        return (top == -1);
    }

    // true if full
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    public int calcPostFix(String e) {
        char t;
        // loop through entire expression
        for (int i = 0; i < e.length(); i++) {
            t = e.charAt(i); // get character at i
            // 0-9, convert to int and push
            if (t >= '0' && t <= '9') {
                push((t - '0'));
            }
            // operator
            else {
                // get two operands
                int a = pop();
                int b = pop();
                // calc result
                int r = 0;
                // determine operator
                switch (t) {
                    case '+':
                        r = b + a;
                        break;
                    case '-':
                        r = b - a;
                        break;
                    case '*':
                        r = b * a;
                        break;
                    case '/':
                        r = b / a;
                }


                // push r
                push(r);
            }
        }
        // display num in stack when finished
        return pop();
    }
}

