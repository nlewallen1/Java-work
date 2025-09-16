// completed in Spring 2025
// generates  100, 500, 1000, or 2000 random accounts
// sorts with bubble sort, selection sort, and insertion sort
// keeps track of copies in comparisons for each algorithm, displays results
package csc310hw3;

import java.util.Scanner;

public class CSC310HW3 {

    public static void main(String[] args) {
        // user input
        Scanner input = new Scanner(System.in);
        int userInput = 0;

        // Gather user input
        while (userInput < 1 || userInput > 4) {
            try {
                System.out.println("How many random Accounts would you like to generate?");
                System.out.println("1. 100");
                System.out.println("2. 500");
                System.out.println("3. 1000");
                System.out.println("4. 2000");

                userInput = input.nextInt();
                if (userInput < 1 || userInput > 4) {
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
        // generate initial array
        AccountArray ar = null;

        // switch statement for random generation options
        switch (userInput) {
            case 1:
                ar = new AccountArray(100);
                ar.numGenerator(100);
                System.out.println("Original data: \n");
                ar.display();
                System.out.println();
                break;
            case 2:
                ar = new AccountArray(500);
                ar.numGenerator(500);
                System.out.println("Original data: \n");
                ar.display();
                System.out.println();
                break;
            case 3:
                ar = new AccountArray(1000);
                ar.numGenerator(1000);
                System.out.println("Original data: \n");
                ar.display();
                System.out.println();
                break;
            case 4:
                ar = new AccountArray(2000);
                ar.numGenerator(2000);
                System.out.println("Original data: \n");
                ar.display();
                System.out.println();
        }

        // make copies to test each sort
        AccountArray ar1 = new AccountArray(ar);
        AccountArray ar2 = new AccountArray(ar);
        AccountArray ar3 = new AccountArray(ar);

        // print sorted data proof for each
        System.out.println("Bubble sort:");
        ar1.bubbleSort();
        ar1.display();
        System.out.println("Bubble sort comparisons: " + ar1.getCompareCount());
        System.out.println("Bubble sort copies: " + ar1.getCopyCount() + "\n");

        System.out.println("Selection sort:");
        ar2.selectionSort();
        ar2.display();
        System.out.println("Selection sort comparisons: " + ar2.getCompareCount());
        System.out.println("Selection sort copies: " + ar2.getCopyCount() + "\n");

        System.out.println("Insertion sort");
        ar3.insertionSort();
        ar3.display();
        System.out.println("Insertion sort comparisons: " + ar3.getCompareCount());
        System.out.println("Insertion sort copies: " + ar3.getCopyCount());

        // Final comparisons and copies for convenience
        System.out.println("\nFinal counts:");
        System.out.println("Bubble sort comparisons: " + ar1.getCompareCount());
        System.out.println("Bubble sort copies: " + ar1.getCopyCount());
        System.out.println("Selection sort comparisons: " + ar2.getCompareCount());
        System.out.println("Selection sort copies: " + ar2.getCopyCount());
        System.out.println("Insertion sort comparisons: " + ar3.getCompareCount());
        System.out.println("Insertion sort copies: " + ar3.getCopyCount());
    }

}


class Account {
    private int id;
    private int balance;

    // copy constructor
    public Account(Account ar) {
        this.id = ar.id;
        this.balance = ar.balance;
    }

    // constructor
    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    // get balance
    public int getBalance() {
        return balance;
    }

    // display account id and balance
    public void displayAccount() {
        System.out.print("id: " + id + ", balance: " + balance);
    }

}

class AccountArray {
    private Account[] a;
    private int nElms;
    int CopyCount = 0;
    int CompareCount = 0;


    // constructor for array copies
    public AccountArray(AccountArray ar) {
        this.nElms = ar.nElms;
        this.a = new Account[nElms];
        for (int i = 0; i < nElms; i++) {
            this.a[i] = new Account(ar.a[i]);
        }
    }

    public AccountArray(int max) {
        a = new Account[max]; // create array
        nElms = 0;
    }

    // generates (max) random Account object
    public void numGenerator(int max) {
        for (int i = 0; i < max; i++) {
            int randomInt = (int) (Math.random() * 10000 + 1); // 1-10000
            a[i] = new Account(nElms + 1, randomInt);
            nElms++;
        }
    }

    // use displayAccount
    public void display() {
        // for each element, display
        for (int i = 0; i < nElms; i++) {
            a[i].displayAccount(); // display account
            System.out.println();
        }
    }


    public void insertionSort() {
        int in, out;

        for (out = 1; out < nElms; out++) // out is dividing line
        {
            Account temp = a[out]; // remove marked item
            CopyCount++; // copy
            in = out; // starts shift at out
            while (in > 0 && a[in - 1].getBalance() > temp.getBalance()) // until one is smaller
            {
                CompareCount++; // each comparison
                a[in] = a[in - 1]; // shift item to right
                --in; // go left one position
                CopyCount++; // copy made
            }
            CompareCount++; // if condition is skipped, still compared

            a[in] = temp; // insert marked item
            CopyCount++;
        } // end for

    }


    public void selectionSort() {
        int out, in, min;
        for (out = 0; out < nElms - 1; out++) // outer loop
        {
            min = out; // minimum
            for (in = out + 1; in < nElms; in++) // inner loop
            {
                if (a[in].getBalance() < a[min].getBalance()) // if min greater,
                {
                    min = in; // new min
                }
                CompareCount++; // checks comparison each statement
            }
            Account t = a[out];
            a[out] = a[min];
            a[min] = t;
            CopyCount += 3; // 3 copies every swap
        }
    }

    public void bubbleSort() {
        int out, in;
        for (out = nElms - 1; out > 0; out--) // outer loop backward
        {
            for (in = 0; in < out; in++) // inner loop forward
            {
                if (a[in].getBalance() > a[in + 1].getBalance()) {
                    Account t = a[in];
                    a[in] = a[in + 1];
                    a[in + 1] = t;
                    CopyCount += 3; // 3 copies per swap
                }
                CompareCount++; // comparison made every if statement

            }
        }
    }

    // get copies
    public int getCopyCount() {
        return CopyCount;
    }

    // get comparisons
    public int getCompareCount() {
        return CompareCount;
    }

}
