package org.ticTacToe;

import java.util.Scanner;

public class TicTacToe {
	public static void main(String[] args) {
		char[][] board = new char[3][3];
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				board[i][j] = ' ';
			}
		}
		char player = 'X';
		boolean gameOver = false;
		Scanner scanner = new Scanner(System.in);
		while (!gameOver) {
			printBoard(board);
			System.out.println("Player " + player + " Enter: ");
			int row = scanner.nextInt();
			int col = scanner.nextInt();
			System.out.println();

			if (board[row][col] ==' ') {
				board[row][col] = player;
				gameOver = hasWon(board, player);
				if (gameOver) {
					System.out.println("Player " + player + " Won...");
				} else {
					player = player == 'X' ? 'O' : 'X';
				}

			}
			else {
				System.out.println("Invaild move. Try Again...");
			}
		}
		scanner.close();

	}

	private static boolean hasWon(char[][] board, char player) {
		for (int i = 0; i < board.length; i++) {

			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}

		}
		for (int i = 0; i < board.length; i++) {
			if(board[0][i]==player && board[1][i]==player && board[2][i]==player) {
				return true;
			}

		}
		if(board[0][0]==player && board[1][1]==player && board[2][2]==player) {
			return true;
		}
		if(board[0][2]==player && board[1][1]==player && board[2][0]==player) {
			return true;
		}
		return false;

	}

	private static void printBoard(char[][] board) {
		System.out.println();
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				System.out.print(board[i][j] + " | ");

			}
			System.out.println();
			System.out.println();
		}

	
	}

}
