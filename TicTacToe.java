import java.util.Scanner;

public class TicTacToe {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Input player names
		System.out.print("What is your name, Player 1? ");
		String p1 = scanner.nextLine();
		System.out.print("What is your name, Player 2? ");
		String p2 = scanner.nextLine();

		System.out.println();
		System.out.println(p1 + " will be X and " + p2 + " will be O");
		System.out.println();

		// Board variables
		char board1 = '1';
		char board2 = '2';
		char board3 = '3';
		char board4 = '4';
		char board5 = '5';
		char board6 = '6';
		char board7 = '7';
		char board8 = '8';
		char board9 = '9';

		// Initialize game
		boolean p1turn = true;
		int moveCount = 0;
		boolean gameWon = false;
		String winner = "";

		// Game loop
		while (moveCount < 9) {
			// Board
			System.out.println(" " + board1 + " | " + board2 + " | " + board3 + " ");
			System.out.println(" " + board4 + " | " + board5 + " | " + board6 + " ");
			System.out.println(" " + board7 + " | " + board8 + " | " + board9 + " ");

			// Current player status
			String currentPlayer;
			char currentSymbol;

			if (p1turn) {
				currentPlayer = p1;
				currentSymbol = 'X';
			} else {
				currentPlayer = p2;
				currentSymbol = 'O';
			}

			// Input player move
			System.out.println();
			System.out.print(currentPlayer + " chose your move: ");
			String playerMove = scanner.nextLine();

			// Verify move
			boolean validMove = false;
			switch(playerMove) {
				case "1":
					if (board1 == '1'){
						board1 = currentSymbol;
						validMove = true;
					}
					break;
				case "2":
					if (board2 == '2'){
						board2 = currentSymbol;
						validMove = true;
					}
					break;
				case "3":
					if (board3 == '3'){
						board3 = currentSymbol;
						validMove = true;
					}
					break;
				case "4":
					if (board4 == '4'){
						board4 = currentSymbol;
						validMove = true;
					}
					break;
				case "5":
					if (board5 == '5'){
						board5 = currentSymbol;
						validMove = true;
					}
					break;
				case "6":
					if (board6 == '6'){
						board6 = currentSymbol;
						validMove = true;
					}
					break;
				case "7":
					if (board7 == '7'){
						board7 = currentSymbol;
						validMove = true;
					}
					break;
				case "8":
					if (board8 == '8'){
						board8 = currentSymbol;
						validMove = true;
					}
					break;
				case "9":
					if (board9 == '9'){
						board9 = currentSymbol;
						validMove = true;
					}
					break;
			}

			// Validate move
			if (validMove) {
				moveCount++;

				if ((board1 == board2 && board2 == board3) || // Row1
					(board4 == board5 && board5 == board6) || // Row2
					(board7 == board8 && board8 == board9) || // Row3
					(board1 == board4 && board4 == board7) || // Collum1
					(board2 == board5 && board5 == board8) || // Collum2
					(board3 == board6 && board6 == board9) || // Collum3
					(board1 == board5 && board5 == board9) || // Diagonal1
					(board3 == board5 && board5 == board7)) { // Diagonal2
					gameWon = true;
					winner = currentPlayer;
					break;
					}

				if (p1turn){
					p1turn = false;
				} else {
					p1turn = true;
				}
			} else {
				System.out.println("Invalid move!");
			}

			System.out.println();
		}

		// New board
		System.out.println(" " + board1 + " | " + board2 + " | " + board3 + " ");
		System.out.println(" " + board4 + " | " + board5 + " | " + board6 + " ");
		System.out.println(" " + board7 + " | " + board8 + " | " + board9 + " ");

		//Game result
		if (gameWon){
			System.out.println();
			System.out.println(winner + " won!");
		} else {
			System.out.println();
			System.out.println("It's a tie!");
		}

		scanner.close();
	}
}
