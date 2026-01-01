//package com.javaproject;
//
//import java.util.Scanner;
//
//public class TicTacToe {
//
//    static char[][] arr = {
//            { ' ', ' ', ' ' },
//            { ' ', ' ', ' ' },
//            { ' ', ' ', ' ' }
//    };
//
//    static char currentPlayer = 'X';
//
//    // Display the board
//    static void board() {
//        System.out.println("\nCurrent Board:");
//        for (int i = 0; i < 3; i++) {
//            System.out.println("-------------");
//            for (int j = 0; j < 3; j++) {
//                System.out.print("| " + arr[i][j] + " ");
//            }
//            System.out.println("|");
//        }
//        System.out.println("-------------");
//    }
//
//    // Validate move (check if position is empty and valid)
//    static boolean isValid(int row, int col) {
//        if (row < 0 || row > 2 || col < 0 || col > 2) {
//            System.out.println("Invalid position! Choose row and column between 0 and 2.");
//            return false;
//        }
//        if (arr[row][col] != ' ') {
//            System.out.println("That spot is already taken! Try another position.");
//            return false;
//        }
//        return true;
//    }
//
//    // Check if current player wins
//    static boolean isWinner(char player) {
//        // Check rows and columns
//        for (int i = 0; i < 3; i++) {
//            if ((arr[i][0] == player && arr[i][1] == player && arr[i][2] == player) || 
//                (arr[0][i] == player && arr[1][i] == player && arr[2][i] == player)) {
//                return true;
//            }
//        }
//
//        // Check diagonals
//        if ((arr[0][0] == player && arr[1][1] == player && arr[2][2] == player) ||
//            (arr[0][2] == player && arr[1][1] == player && arr[2][0] == player)) {
//            return true;
//        }
//
//        return false;
//    }
//
//    // Check if the board is full
//    static boolean isBoardFull() {
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                if (arr[i][j] == ' ') {
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        boolean gameOver = false;
//
//        System.out.println("🎮 Welcome to Tic Tac Toe!");
//        board();
//
//        while (!gameOver) {
//            System.out.println("\nPlayer " + currentPlayer + ", enter your move (row and column): ");
//            int row = sc.nextInt();
//            int col = sc.nextInt();
//
//            if (!isValid(row, col)) {
//                continue; // if invalid, ask again
//            }
//
//            // Place the move
//            arr[row][col] = currentPlayer;
//            board();
//
//            // Check for win
//            if (isWinner(currentPlayer)) {
//                System.out.println("\n🎉 Player " + currentPlayer + " wins!");
//                gameOver = true;
//            } 
//            // Check for draw
//            else if (isBoardFull()) {
//                System.out.println("\nIt's a draw!");
//                gameOver = true;
//            } 
//            // Switch player
//            else {
//                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
//            }
//        }
//
//        sc.close();
//    }
//}
