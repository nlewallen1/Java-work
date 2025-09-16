// completed Fall 2024
// test recursive methods on an array
// rotate left, determine if the array is in ascending order, determine if the array elements are equal
package natelewallenlab8;

import java.util.Scanner;

public class NateLewallenLab8 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int l = 0;
        boolean run = true;

        // gather array length
        while (run) {
            try {
                System.out.println("How many values are in the array?");
                l = input.nextInt();
                // positive nums only
                while (l <= 1) {
                    System.out.println("Please enter a positive integer.");
                    l = input.nextInt();
                }
                break;
            } catch (Exception e) {
                System.out.println("Please enter a valid positive integer.");
                input.next();
            }
        }

        // create array with user length
        int[] a = new int[l];

        // fill array
        for (int i = 0; i < l; i++) {
            while (run) {
                try {
                    System.out.println("Enter value " + (i + 1) + ":");
                    a[i] = input.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Please enter a valid integer.");
                    input.next();
                }
            }
        }

        Recursive r1 = new Recursive(a);

        // control loop
        boolean prompt = true;
        while (prompt) {
            int userChoice = 0;
            // menu
            System.out.println("1. Rotate elements to the left");
            System.out.println("2. Determine ascending order");
            System.out.println("3. Determine if elements are equal");
            System.out.println("4. Exit");

            // gather user input
            while (run) {
                try {
                    userChoice = input.nextInt();
                    while (userChoice < 1 || userChoice > 4) {
                        System.out.println("Please enter a number 1-4");
                        System.out.println("1. Rotate elements to the left");
                        System.out.println("2. Determine ascending order");
                        System.out.println("3. Determine if elements are equal");
                        System.out.println("4. Exit");
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Please enter a valid integer");
                    input.next();
                }
            }

            // switch choice
            switch (userChoice) {
                // rotate elements
                case 1:
                    int n = 0;
                    while (run) {
                        try {
                            System.out.println("How many elements should be rotated?");
                            n = input.nextInt();
                            while (n > a.length || n < 2) {
                                System.out.println("Please enter a valid integer.");
                                n = input.nextInt();
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Please enter a valid integer.");
                            input.next();
                        }
                    }
                    r1.shiftL(n, 0);
                    r1.print();
                    System.out.println();
                    break;

                // check for ascending order
                case 2:
                    n = 0;
                    while (run) {
                        try {
                            System.out.println("How many elements should be checked?");
                            n = input.nextInt();
                            while (n < 2 || n > a.length) {
                                System.out.println("Please enter a valid integer.");
                                n = input.nextInt();
                            }
                            break;
                        } catch (Exception E) {
                            System.out.println("Please enter a valid integer");
                            input.next();
                        }
                    }
                    if (r1.isSorted(n-1)) {
                        System.out.println("The first " + n + " elements are sorted.");
                    } else {
                        System.out.println("The first " + n + " elements are not sorted.");
                    }
                    break;
                    
                // check if all elements are equal
                case 3:
                    n = a.length;
                    if (r1.equalElements(n-1)) {
                        System.out.println("All elements in the array are equal.");
                    }
                    else
                        System.out.println("Not all array elements are equal.");
                    break;
                    
                case 4:
                    prompt = false;

            }

        }

    }

}

class Recursive {

    int[] a;

    Recursive(int[] a) {
        this.a = a;
    }

    public void print() {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }

    public boolean equalElements(int n) {
        if (n == 0) {
            return true;
        }
        // if further element is equal, continue recursion
        if (a[n] == a[n - 1]) {
            return equalElements(n - 1);

        } // if not, not equal
        else {
            return false;
        }
    }

    public boolean isSorted(int n) {
        // if beginning of array has been reached
        if (n == 0) {
            return true;
        }
        // if further element is higher, continue recursion
        if (a[n] >= a[n - 1]) {
            return isSorted(n - 1);

        } // if not, not sorted
        else {
            return false;
        }

    }

    public void shiftL(int n, int c) {
        // 1 2 3 4 5
        // 2 1 3 4 5
        // 2 3 1 4 5
        // 2 3 4 1 5
        // 2 3 4 5 1

        // n is how many must be rotated
        // c is index
        // swap c and next element
        // if index has reached final n 
        if (c == n - 1) {
            return;
        }
        // swap c and next
        int t = a[c];
        a[c] = a[c + 1];
        a[c + 1] = t;

        // recursion with next element
        shiftL(n, c + 1);
    }

}
