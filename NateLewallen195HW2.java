// completed in Fall 2024
// creates a 2d array with randomly generated number
// 2d array is used as a game board
// user plays a matching game with the 2d array
package natelewallen195hw2;

import java.util.Scanner;

public class NateLewallen195HW2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean evenBoard;
        int userNum;
        int matches = 0;

        System.out.println("Board creation: enter an even number to create a square.");
        System.out.println("Maximum board size: 14 x 14");

        // create board loop with input val
        do {
            System.out.println("Enter length:");
            userNum = input.nextInt();
            while ((userNum < 2 || userNum > 14) || userNum % 2 != 0) {
                System.out.println("Please enter an even number between 2 and 14.");
                userNum = input.nextInt();
            }

            // check if board is even
            if ((userNum * userNum) % 2 == 0) {
                evenBoard = true;
            } else {
                evenBoard = false;
                System.out.println("Please enter an even number.");
            }
        } while (evenBoard == false);
        Game game = new Game(userNum, userNum);
        game.createDisplay();
        game.createValues();
        game.printDisplay();

        boolean gameOver = false;

        while (!gameOver) {
            System.out.println("Enter a row:");
            int rowChoice = input.nextInt() - 1;
            int tempRow = rowChoice;
            while (rowChoice + 1 > userNum || rowChoice + 1 < 1) {
                System.out.println("Enter a valid row from 1 to " + userNum + ".");
                rowChoice = input.nextInt() - 1;
                tempRow = rowChoice;
            }
            System.out.println("Enter a column:");
            int columnChoice = input.nextInt() - 1;
            int tempCol = columnChoice;
            while (columnChoice + 1 > userNum || columnChoice + 1 < 1) {
                System.out.println("Enter a valid column from 1 to " + userNum + ".");
                columnChoice = input.nextInt() - 1;
                tempCol = columnChoice;
            }

            // if spot is taken
            while (game.isTaken(rowChoice, columnChoice)) {
                System.out.println("Spot taken. Please choose a new spot.");
                System.out.println("Enter a row:");
                rowChoice = input.nextInt() - 1;
                tempRow = rowChoice;
                System.out.println("Enter a column:");
                columnChoice = input.nextInt() - 1;
                tempCol = columnChoice;
            }
            game.setDB(rowChoice, columnChoice);
            game.printDisplay();

            System.out.println("Enter a row:");
            rowChoice = input.nextInt() - 1;
            while (rowChoice + 1 > userNum || rowChoice + 1 < 1) {
                System.out.println("Enter a valid row from 1 to " + userNum + ".");
                rowChoice = input.nextInt() - 1;
            }

            System.out.println("Enter a column:");
            columnChoice = input.nextInt() - 1;
            while (columnChoice + 1 > userNum || columnChoice + 1 < 1) {
                System.out.println("Enter a valid column from 1 to " + userNum + ".");
                columnChoice = input.nextInt() - 1;
            }

            // if spot is taken
            while (game.isTaken(rowChoice, columnChoice)) {
                System.out.println("Spot taken. Please choose a new spot.");
                System.out.println("Enter a row:");
                rowChoice = input.nextInt() - 1;
                System.out.println("Enter a column:");
                columnChoice = input.nextInt() - 1;
            }

            game.setDB(rowChoice, columnChoice);

            game.printDisplay();

            if (game.compareGB(tempRow, tempCol, rowChoice, columnChoice) == true) {
                System.out.println("Match!");
                matches++;
            } else {
                System.out.println("No match.");
                game.resetDB(tempRow, tempCol, rowChoice, columnChoice);
            }

            if (matches == (userNum * userNum) / 2) {
                System.out.println("You win!");
                System.out.println("Play again?");
                System.out.println("1. Yes");
                System.out.println("2. No");
                int userChoice = input.nextInt();
                while (userChoice < 1 || userChoice > 2) {
                    System.out.println("Enter 1 or 2.");
                    userChoice = input.nextInt();
                }
                if (userChoice == 1) {
                    game.createDisplay();
                    game.createValues();
                    game.printDisplay();
                    matches = 0;
                }
                else {
                    gameOver = true;
                }
            }

        }
    }

}

class Game {

    // Display char array starting with all *
    // hidden value array with underlying numbers
    // when spot selected, gameboard[r][c] == hiddenboard[r][c]
    // In other words, display board only for display, all calculations using game board
    private String[][] gb; // GAME BOARD - used for calcuations
    private String[][] db; // DISPLAY BOARD - used for display only
    private int numRows;
    private int numColumns;

    // constructor
    public Game(int numRows, int numColumns) {
        // create boards with proper size
        gb = new String[numRows][numColumns];
        db = new String[numRows][numColumns];
        this.numRows = numRows;
        this.numColumns = numColumns;
    }

    public void createDisplay() {
        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numColumns; c++) {
                db[r][c] = "*";
                gb[r][c] = "*";
            }
        }
    }

    public void setDB(int r, int c) {
        db[r][c] = gb[r][c];
    }

    // compare user choices
    public boolean compareGB(int tr, int tc, int rc, int cc) {
        if (gb[tr][tc].equals(gb[rc][cc])) { // if selected spots are equal
            return true;
        } else {
            return false;
        }
    }

    // reset choices if not matching
    public void resetDB(int tr, int tc, int rc, int cc) {
        db[tr][tc] = "*";
        db[rc][cc] = "*";
    }

    // check if a spot has already been uncovered
    public boolean isTaken(int r, int c) {
        if (!(db[r][c]).equals("*")) {
            return true;
        }
        return false;
    }

    public void printDisplay() {
        int rCount = 1;
        int format = 1;
        int lineCount = numColumns * 4 + 4;

        // print top row
        System.out.print("  ");
        if (numRows > 9) { // format
            System.out.print(" ");
        }

        if (numColumns > 9) { // if formatting needed
            for (int r = 1; r < 10; r++) {
                System.out.print("   " + r);
                format++;
            }
            if (format > 9) { // if more 10 or more cols
                for (int r = 10; r <= numColumns; r++) {
                    System.out.print("  " + r);
                }
            }
        } else { // no format
            for (int r = 1; r <= numColumns; r++) {
                System.out.print("   " + r);
            }
        }
        System.out.println();
        format = 1; // reset format

        // print - row
        for (int i = 0; i < lineCount; i++) {
            System.out.print("_");
        }
        System.out.println();

        // print rows
        if (numRows > 9) {
            for (int r = 0; r < 9; r++) {
                System.out.print(rCount + "  |  ");
                for (int c = 0; c < numColumns; c++) {
                    if (db[r][c].length() > 1) {
                        System.out.print(db[r][c] + "  ");
                    } else {
                        System.out.print(db[r][c] + "   ");
                    }
                }
                System.out.println();
                rCount++;
                format++;
            }
            if (format > 9) { // if 10 or more
                for (int r = 9; r < numRows; r++) {
                    System.out.print(rCount + " |  ");
                    for (int c = 0; c < numColumns; c++) {
                        if (db[r][c].length() > 1) {
                            System.out.print(db[r][c] + "  ");
                        } else {
                            System.out.print(db[r][c] + "   ");
                        }
                    }
                    System.out.println();
                    rCount++;
                }
            }
        } else {
            for (int r = 0; r < numRows; r++) {
                System.out.print(rCount + " |  ");
                for (int c = 0; c < numColumns; c++) {
                    if (db[r][c].length() > 1) {
                        System.out.print(db[r][c] + "  ");
                    } else {
                        System.out.print(db[r][c] + "   ");
                    }
                }
                System.out.println();
                rCount++;
            }
        }
    }

    public void createValues() {

        // i variable: 1, 2, ... 8
        for (int i = 1; i <= (numRows * numColumns) / 2; i++) {
            for (int j = 0; j < 2; j++) { // run twice for every count
                int randR = (int) (Math.random() * numRows);
                int randC = (int) (Math.random() * numColumns);
                // variable for final num
                int fCount = 0;
                if (gb[randR][randC].equals("*")) {
                    gb[randR][randC] = Integer.toString(i);
                    if (i == (numRows * numColumns) / 2) {
                        fCount++;
                    }
                } else { // if a[x][x] != '*' assign again
                    if (i == (numRows * numColumns) / 2 && fCount == 2) { // break if on final number
                        break;
                    }
                    j -= 1;
                }
            }
        }
    }
}