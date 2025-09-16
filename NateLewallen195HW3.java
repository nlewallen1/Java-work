// completed in Fall 2024
// creates a random 2d array based off of user input
// checks for 4 matching numbers in a row, column, or diagonally

package natelewallen195hw3;

import java.util.Scanner;

public class NateLewallen195HW3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter number of rows:");
        int nr = input.nextInt();
        while (nr < 1) {
            System.out.println("Please enter a positive number.");
            nr = input.nextInt();
        }

        System.out.println("Enter number of columns");
        int nc = input.nextInt();
        while (nc < 1) {
            System.out.println("Please enter a positive number.");
            nc = input.nextInt();
        }

        NewArray newarray = new NewArray(nr, nc);
        newarray.printA();

        System.out.println();
        if (newarray.colMatch() || newarray.rowMatch() || newarray.diag1Match() || newarray.diag2Match()) {
            System.out.println("4 consecutive numbers found.");
        } else {
            System.out.println("4 consecutive numbers not found.");
        }
    }

}

class NewArray {

    int[][] a;

    // constructor
    NewArray(int nr, int nc) {
        a = new int[nr][nc];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = (int) (Math.random() * 10);
            }
        }
    }

    public void printA() {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean colMatch() {
        // outer loop controls which col
        // inner loop tests row down
        int count = 1;
        int r = 0;
        for (int c = 0; c < a[r].length; c++) {
            for (r = 0; r < a.length - 1; r++) {
                // if same col row down is the same
                if (a[r][c] == a[r + 1][c]) {
                    count++;
                } else {
                    // reset count if not consecutive
                    count = 1;
                }
                if (count == 4) {
                    return true;
                }
            }

        }

        return false;
    }

    public boolean rowMatch() {
        // outer loop controls row
        // inner loop controls one over in row
        int count = 1;

        for (int r = 0; r < a.length; r++) {
            for (int c = 0; c < a[r].length - 1; c++) {
                if (a[r][c] == a[r][c + 1]) {
                    count++;
                } else {
                    count = 1;
                }
                if (count == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean diag1Match() {
        int count = 1;
        int icount = 1;
        for (int r = 0; r <= a.length - 4; r++) {
            for (int c = 0; c <= a[r].length - 4; c++) {
                // run 3 times for each
                for (int i = 0; i < 3; i++) {
                    if (a[r][c] == a[r + icount][c + icount]) { // negative slop diag
                        count++;
                    } else {
                        count = 1; // reset if not consecutive4
                    }
                    if (count == 4) {
                        return true;
                    }
                    icount++; // cycle 3
                }
                count = 1;
                icount = 1;

            }
        }
        return false;
    }

    public boolean diag2Match() {
        int count = 1;
        int icount = 1;
        for (int r = a.length - 1; r >= 3; r--) {
            for (int c = 0; c <= a[r].length - 4; c++) {
                // run 3 times for each
                for (int i = 0; i < 3; i++) {
                    if (a[r][c] == a[r - icount][c + icount]) { // positive slop diag
                        count++;
                    } else {
                        count = 1; // reset if not consecutive
                    }
                    if (count == 4) {
                        return true;
                    }
                    icount++; // cycle 3
                }
                count = 1;
                icount = 1;

            }
        }
        return false;
    }
}
