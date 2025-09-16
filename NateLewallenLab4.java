// completed in Fall 2024
// tic-tac-toe simulation
package natelewallenlab4;

import java.util.Scanner;

public class NateLewallenLab4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] gameBoard = {
            {' ', ' ', ' ',},
            {' ', ' ', ' ',},
            {' ', ' ', ' ',}};

        boolean gameOver = false;
        int gamesPlayed = 0;
        int xWins = 0;
        int oWins = 0;
        int ties = 0;
        int cnt = 0;
        int count = 0;

        while (!gameOver) {
            int rowC;
            int colC;
            System.out.println("-------------");
            System.out.println("| " + gameBoard[0][0] + " | " + gameBoard[0][1] + " | " + gameBoard[0][2] + " |");
            System.out.println("-------------");
            System.out.println("| " + gameBoard[1][0] + " | " + gameBoard[1][1] + " | " + gameBoard[1][2] + " |");
            System.out.println("-------------");
            System.out.println("| " + gameBoard[2][0] + " | " + gameBoard[2][1] + " | " + gameBoard[2][2] + " |");
            System.out.println("-------------");

            System.out.println("Enter a row (1, 2, or 3) for player X: ");
            rowC = input.nextInt();
            while (rowC < 1 || rowC > 3) {
                System.out.println("Please enter 1, 2, or 3");
                rowC = input.nextInt();
            }
            System.out.println("Enter a column (1, 2, or 3) for player X: ");
            colC = input.nextInt();
            while (colC < 1 || colC > 3) {
                System.out.println("Please enter 1, 2, or 3");
                colC = input.nextInt();
            }

            while (gameBoard[rowC - 1][colC - 1] == 'O' || gameBoard[rowC - 1][colC - 1] == 'X') {
                System.out.println("Taken space. Choose another");
                System.out.println("Enter a row (1, 2, or 3) for player X: ");
                rowC = input.nextInt();
                while (rowC < 1 || rowC > 3) {
                    System.out.println("Please enter 1, 2, or 3");
                    rowC = input.nextInt();
                }
                System.out.println("Enter a column (1, 2, or 3) for player X: ");
                colC = input.nextInt();
                while (colC < 1 || colC > 3) {
                    System.out.println("Please enter 1, 2, or 3");
                    colC = input.nextInt();
                }

            }
            gameBoard[rowC - 1][colC - 1] = 'X';
            count++;

            // If all squares used and no win, tie
            if (count >= 9) {
                System.out.println("Tie!");
                ties++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            }

            System.out.println("-------------");
            System.out.println("| " + gameBoard[0][0] + " | " + gameBoard[0][1] + " | " + gameBoard[0][2] + " |");
            System.out.println("-------------");
            System.out.println("| " + gameBoard[1][0] + " | " + gameBoard[1][1] + " | " + gameBoard[1][2] + " |");
            System.out.println("-------------");
            System.out.println("| " + gameBoard[2][0] + " | " + gameBoard[2][1] + " | " + gameBoard[2][2] + " |");
            System.out.println("-------------");

            // check rows x
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (gameBoard[i][j] == 'X') {
                        cnt++;
                    }
                }
                if (cnt == 3) {
                    break;
                } else {
                    cnt = 0;
                }
            }

            if (cnt == 3) {
                System.out.println("Player x wins!");
                xWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            } else {
                cnt = 0;
            }

            // check cols x
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (gameBoard[j][i] == 'X') {
                        cnt++;
                    }
                }
                if (cnt == 3) {
                    break;
                } else {
                    cnt = 0;
                }
            }

            if (cnt == 3) {
                System.out.println("Player x wins!");
                xWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            } else {
                cnt = 0;
            }

            // Check diagonal conditions
            if (gameBoard[0][0] == 'X' && gameBoard[1][1] == 'X' && gameBoard[2][2] == 'X') {
                System.out.println("Player x wins!");
                xWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            }
            if (gameBoard[0][2] == 'X' && gameBoard[1][1] == 'X' && gameBoard[2][0] == 'X') {
                System.out.println("Player x wins!");
                xWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            }

            // player O
            System.out.println("Enter a row (1, 2, or 3) for player O: ");
            rowC = input.nextInt();
            while (rowC < 1 || rowC > 3) {
                System.out.println("Please enter 1, 2, or 3");
                rowC = input.nextInt();
            }
            System.out.println("Enter a column (1, 2, or 3) for player O: ");
            colC = input.nextInt();
            while (colC < 1 || colC > 3) {
                System.out.println("Please enter 1, 2, or 3");
                colC = input.nextInt();
            }

            while (gameBoard[rowC - 1][colC - 1] == 'X' || gameBoard[rowC - 1][colC - 1] == 'O') {
                System.out.println("Taken space. Choose another");
                System.out.println("Enter a row (1, 2, or 3) for player O: ");
                rowC = input.nextInt();
                while (rowC < 1 || rowC > 3) {
                    System.out.println("Please enter 1, 2, or 3");
                    rowC = input.nextInt();
                }
                System.out.println("Enter a column (1, 2, or 3) for player O: ");
                colC = input.nextInt();
                while (colC < 1 || colC > 3) {
                    System.out.println("Please enter 1, 2, or 3");
                    colC = input.nextInt();
                }

            }
            gameBoard[rowC - 1][colC - 1] = 'O';
            count++;

            // check rows O
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (gameBoard[i][j] == 'O') {
                        cnt++;
                    }
                }
                if (cnt == 3) {
                    break;
                } else {
                    cnt = 0;
                }
            }

            if (cnt == 3) {
                System.out.println("-------------");
                System.out.println("| " + gameBoard[0][0] + " | " + gameBoard[0][1] + " | " + gameBoard[0][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[1][0] + " | " + gameBoard[1][1] + " | " + gameBoard[1][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[2][0] + " | " + gameBoard[2][1] + " | " + gameBoard[2][2] + " |");
                System.out.println("-------------");
                System.out.println("Player O wins!");
                oWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            } else {
                cnt = 0;
            }

            // check cols O
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (gameBoard[j][i] == 'O') {
                        cnt++;
                    }
                }
                if (cnt == 3) {
                    break;
                } else {
                    cnt = 0;
                }
            }

            if (cnt == 3) {
                System.out.println("-------------");
                System.out.println("| " + gameBoard[0][0] + " | " + gameBoard[0][1] + " | " + gameBoard[0][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[1][0] + " | " + gameBoard[1][1] + " | " + gameBoard[1][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[2][0] + " | " + gameBoard[2][1] + " | " + gameBoard[2][2] + " |");
                System.out.println("-------------");
                System.out.println("Player O wins!");
                oWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            } else {
                cnt = 0;
            }

            // Check diagonals
            if (gameBoard[0][0] == 'O' && gameBoard[1][1] == 'O' && gameBoard[2][2] == 'O') {
                System.out.println("-------------");
                System.out.println("| " + gameBoard[0][0] + " | " + gameBoard[0][1] + " | " + gameBoard[0][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[1][0] + " | " + gameBoard[1][1] + " | " + gameBoard[1][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[2][0] + " | " + gameBoard[2][1] + " | " + gameBoard[2][2] + " |");
                System.out.println("-------------");
                System.out.println("Player o wins!");
                oWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            }
            if (gameBoard[0][2] == 'O' && gameBoard[1][1] == 'O' && gameBoard[2][0] == 'O') {
                System.out.println("-------------");
                System.out.println("| " + gameBoard[0][0] + " | " + gameBoard[0][1] + " | " + gameBoard[0][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[1][0] + " | " + gameBoard[1][1] + " | " + gameBoard[1][2] + " |");
                System.out.println("-------------");
                System.out.println("| " + gameBoard[2][0] + " | " + gameBoard[2][1] + " | " + gameBoard[2][2] + " |");
                System.out.println("-------------");
                System.out.println("Player o wins!");
                oWins++;
                cnt = 0;
                count = 0;
                gamesPlayed++;
                System.out.println("Games played: " + gamesPlayed);
                System.out.println("Player X wins: " + xWins);
                System.out.println("Player O wins: " + oWins);
                System.out.println("Ties: " + ties);
                System.out.println("Do you want to play again? Enter 1 for yes, 2 for no: ");
                int userChoice = input.nextInt();
                if (userChoice == 1) {
                    gameOver = false;
                } else {
                    gameOver = true;
                }
                resetBoard(gameBoard);
                continue;
            }

        }
    }

    static void resetBoard(char[][] gameBoard) {

        // reset board
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                gameBoard[i][j] = ' ';
            }
        }
    }

}
