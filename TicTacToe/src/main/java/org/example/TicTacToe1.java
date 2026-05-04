package org.TicTacToe1;

public class TicTacToe1 {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        // Sample values (you can change for testing)
        board[0][0] = 'X';
        board[0][1] = 'X';
        board[0][2] = 'X';

        if (hasWon('X')) {
            System.out.println("Player X has won!");
        } else {
            System.out.println("No winner yet.");
        }
    }

    // UC9: Check Winning Condition
    static boolean hasWon(char symbol) {

        // Check rows and columns using loop
        for (int i = 0; i < 3; i++) {

            // Row check
            if (board[i][0] == symbol &&
                    board[i][1] == symbol &&
                    board[i][2] == symbol) {
                return true;
            }

            // Column check
            if (board[0][i] == symbol &&
                    board[1][i] == symbol &&
                    board[2][i] == symbol) {
                return true;
            }
        }

        // Diagonal check
        if (board[0][0] == symbol &&
                board[1][1] == symbol &&
                board[2][2] == symbol) {
            return true;
        }

        // Anti-diagonal check
        if (board[0][2] == symbol &&
                board[1][1] == symbol &&
                board[2][0] == symbol) {
            return true;
        }

        return false;
    }
}