// completed in Fall 2024
// implements multiple recursive string methods
// removeDup - removes any repeat characters after the first
// intersection - lists matching characters
// union - combines two duplicate-free strings together
// difference -displays what characters in a string are not present in a second string

package natelewallen195hw5;

import java.util.Scanner;

public class NateLewallen195HW5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean run = true;

        // main loop
        while (run) {
            System.out.println("1. removeDup");
            System.out.println("2. intersection");
            System.out.println("3. union");
            System.out.println("4. difference");
            System.out.println("5. exit");

            int userChoice = 0;
            // get choice
            while (run) {
                try {
                    userChoice = input.nextInt();
                    while (userChoice < 1 || userChoice > 5) {
                        System.out.println("Please choose 1-5");
                        userChoice = input.nextInt();
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Please enter valid integer.");
                    input.next();
                }
            }

            switch (userChoice) {
                // removeDup
                case 1:
                    String s1 = "";
                    String s2 = "";
                    System.out.println("Enter s1.");
                    s1 = input.next();

                    System.out.println(removeDup(s1));
                    break;

                // intersection
                case 2:
                    s1 = "";
                    s2 = "";
                    System.out.println("Enter s1.");
                    s1 = input.next();
                    while (!duplicateFree(s1)) {
                        System.out.println("Please enter a string without duplicates");
                        s1 = input.next();
                    }

                    System.out.println("Enter s2.");
                    s2 = input.next();
                    while (!duplicateFree(s2)) {
                        System.out.println("Please enter a string without duplicates");
                        s2 = input.next();
                    }

                    System.out.println(intersection(s1, s2));
                    break;

                // union
                case 3:
                    System.out.println("Enter s1.");
                    s1 = input.next();
                    while (!duplicateFree(s1)) {
                        System.out.println("Please enter a string without duplicates");
                        s1 = input.next();
                    }

                    System.out.println("Enter s2.");
                    s2 = input.next();
                    while (!duplicateFree(s2)) {
                        System.out.println("Please enter a string without duplicates");
                        s2 = input.next();
                    }

                    // s2 must be longer
                    if (s1.length() > s2.length()) {
                        String t = s1;
                        s1 = s2;
                        s2 = t;
                    }

                    System.out.println(union(s1, s2));
                    break;

                // difference    
                case 4:
                    System.out.println("Enter s1.");
                    s1 = input.next();
                    while (!duplicateFree(s1)) {
                        System.out.println("Please enter a string without duplicates");
                        s1 = input.next();
                    }

                    System.out.println("Enter s2.");
                    s2 = input.next();
                    while (!duplicateFree(s2)) {
                        System.out.println("Please enter a string without duplicates");
                        s2 = input.next();
                    }

                    System.out.println(difference(s1, s2));
                    break;

                // exit    
                case 5:
                    run = false;

            }
        }
    }

    public static String removeDup(String s) {

        // cut off letter each time
        // base case: if no string is left     
        if (s.length() <= 0) {
            return "";
        }
        // c is the end character
        String c = s.substring(s.length() - 1);
        // d recursively takes off the end
        String d = removeDup(s.substring(0, s.length() - 1));

        // if c is not found in the recursive d, return letter 
        if (!d.contains(c)) {
            return d + c;
        } // dont return char if not
        else {
            return d;
        }

    }

    public static String intersection(String s1, String s2) {
        // recursively take off end of String s1
        // if s2.contains(s1char), add

        // base case: if no s1 is left
        if (s1.length() <= 0) {
            return "";
        }

        // c is the end char of s1
        String c = s1.substring(s1.length() - 1);
        // d recursively takes off end of s1, s2 stays
        String d = intersection(s1.substring(0, s1.length() - 1), s2);

        // if s2 contains the s1 char, return the char to to string
        if (s2.contains(c)) {
            return d + c;
        } // dont return char if not
        else {
            return d;
        }
    }

    public static String union(String s1, String s2) {
        // recursively take off end of String s1 and s2
        // make sure s1 is larger in main 

        // base case: no s1 is left
        if (s1.length() <= 0) {
            return "";
        }
        // c1 is end char of s1
        // c2 is end char of s2
        String c1 = s1.substring(s1.length() - 1);
        String c2 = s2.substring(s2.length() - 1);
        String d = union(s1.substring(0, s1.length() - 1), s2.substring(0, s2.length() - 1));

        // if s1 char and s2 char are the same, only return one
        if (c1.equals(c2)) {
            return d + c1;
        }
        // if s1 does not contain s2 char, and s2 does not contain s1 char, add both
        if (!s1.contains(c2) && !s2.contains(c1)) {
            return d + c1 + c2;
        }
        // if s1 does not contain s2 char, add s2 char
        if (!s1.contains(c2)) {
            return d + c2;
        }
        // if s2 does not contain s1 char, add s1 char
        if (!s2.contains(c1)) {
            return d + c1;
        }

        return d;
    }

    public static String difference(String s1, String s2) {
        // recursively take off end of String s1
        // if s2.contains(s1char), add

        // base case: if no s1 is left
        if (s1.length() <= 0) {
            return "";
        }

        // c is the end char of s1
        String c = s1.substring(s1.length() - 1);
        // d recursively takes off end of s1, s2 stays
        String d = difference(s1.substring(0, s1.length() - 1), s2);

        // if s2 contains s1 char, skip printing
        if (s2.contains(c)) {
            return d;
        } // if s2 does not contain s1 char, print
        else {
            return d + c;
        }
    }

    public static boolean duplicateFree(String s) {
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    return false;
                }
            }
        }
        return true;
    }

}
