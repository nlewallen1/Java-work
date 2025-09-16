// completed in Fall 2024
// prints all substrings of a string using recursion

package natelewallen195hw4;

import java.util.Scanner;

public class NateLewallen195HW4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean run = true;
        String s = "";

        // get string
        System.out.println("Please enter string.");
        while (run) {
            try {
                s = input.nextLine();
                break;

            } catch (Exception e) {
                System.out.println("Please enter a string.");
                input.next();
            }
        }
        // menu
        while (run) {
            System.out.println("1. printSub1");
            System.out.println("2. printSub2");
            System.out.println("3. printSub3");
            System.out.println("4. printSub4");
            System.out.println("5. exit");

            // get choice
            int userChoice = 0;
            System.out.println("Please choose an option.");

            while (run) {
                try {
                    userChoice = input.nextInt();
                    while (userChoice < 1 || userChoice > 5) {
                        System.out.println("Please enter 1-5.");
                        userChoice = input.nextInt();
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Please enter a valid integer.");
                    input.next();

                }
            }

            // use choice
            switch (userChoice) {
                // printSub1
                case 1:
                    printSub1(s, 1, 0);
                    break;
                case 2:
                    printSub2(s, s.length() - 1);
                    break;
                case 3:
                    printSub3(s, 0, 1);
                    break;
                case 4:
                    printSub4(s, 0, s.length(), 0);
                    break;
                case 5:
                    run = false;

            }
        }
    }

    public static void printSub1(String s, int i, int z) {
        // substring(0,1), substring(0,2), ... substrings(0,.length), same but cut off first letter
        // i starts as 1, controls end of substring
        // z starts as 0, controls start of substring

        // base case: if no string left
        if (s.length() == 0) {
            return;
        }
        // base case: if reached end of current string
        if (i > s.length()) {
            z++; // start of substring increased
            // recursion
            printSub1((s.substring(z, s.length())), z, z - 1);
            return;
        }

        // print
        if (s.length() > 1) {
            System.out.print(s.substring(0, i) + ", ");
        } // no comma after final term (length is 1)
        else {
            System.out.print(s.substring(0, i) + "\n");
        }
        // recursion
        printSub1(s, ++i, z);
    }

    public static void printSub2(String s, int i) {
        // substring(3, .length), substring(2, .length)... substring(0,.length)
        // cut off end of string
        // substring(2, .length), substring(1, .length), substring(0, .length)
        // i = length - 1

        // base case: if no string left
        if (s.length() == 0) {
            return;
        }
        // base case: if reached beginning of current string
        if (i < 0) {
            // cut off end of substring
            s = s.substring(0, s.length() - 1);
            // i starts at index of end of new string
            i = s.length() - 1;
            printSub2(s, i);
            return;
        }
        // print
        if (s.length() > 1) {
            System.out.print(s.substring(i, s.length()) + ", ");
        } else {
            System.out.print(s.substring(i, s.length()) + "\n");
        }

        // recursion
        printSub2(s, --i);
    }

    public static void printSub3(String s, int index1, int index2) {
        // will print "a", "b", "c", "d", "ab", "bc", "cd", "abc", "bcd", "abcd"
        // increases beginning and end of substring each time
        // difference increases once end of string has been reached       
        // example: for length 4, 4 printed, 3 printed, 2 printed, 1 printed

        // if substring is as long as original string
        if (index2 - index1 > s.length()) {
            return;
        }
        // if end of string s is reached
        if (index2 > s.length()) {
            // to increase difference, add 1 more to difference between indeces
            printSub3(s, 0, (index2 - index1 + 1));
            return;
        }

        if (index2 - index1 < s.length()) {
            System.out.print(s.substring(index1, index2) + ", ");

        } else {
            System.out.print(s.substring(index1, index2) + "\n");

        }
        // recursion
        printSub3(s, ++index1, ++index2);

    }

    public static void printSub4(String s, int index1, int index2, int cnt) {
        // will print "abcd", "bcd", "abc", "cd", "bc", "ab", "d", "c", "b", "a"
        //             0,4    1,4    0,3    2,4   1,3   0,2  3,4   2,3  1,2  0,1
        // index1 starts at 0
        // index2 starts at .length()
        // both indices decrease
        // cnt tracks for first index every recursion

        // if first char only reached
        if (index2 < 1) {
            return;
        }
        // 
        if (index1 < 0) {
            // if index2 is 2, print final one char each
            if (index2 < 2 && index1 < 0) {
                printSub4(s, s.length() - 1, s.length(), 3);
                return;
            }
            // decrease difference by 1 each time
            printSub4(s, cnt, s.length(), 0);
            return;
        }

        // print
        if (index2 != 1) {
            System.out.print(s.substring(index1, index2) + ", ");

        } else {
            System.out.print(s.substring(index1, index2) + "\n");

        }
        // recursion
        printSub4(s, --index1, --index2, ++cnt);

    }

}
