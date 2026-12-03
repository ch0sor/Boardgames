// All hail the printout class! This class is responsible for printing out the welcome message, 
// instructions, and the board to the console.

public class PrintOut {

    // Prints a welcome message when the game starts
    public static void welcomeMessage() {
        System.out.println("Welcome to Tic Tac Toe!");
    }

    // Prints the basic game instructions
    public static void instructions(TicTacSymbol playerSymbol) {

        TicTacSymbol computerSymbol;

        // Give the computer the opposite symbol
        if (playerSymbol == TicTacSymbol.X) {
            computerSymbol = TicTacSymbol.O;
        } else {
            computerSymbol = TicTacSymbol.X;
        }

        System.out.println("Get three in a row to win!");
        System.out.println("You are playing as: " + playerSymbol);
        System.out.println("Computer is playing as: " + computerSymbol);
    }

    // Prints the current game board
    public static void boardPrintout(TicTacSymbol[][] board) {

        // Prints the top border of the board
        System.out.println("+---+---+---+");

        // Loops through every row
        for (int i = 0; i < board.length; i++) {

            // Loops through every column
            for (int j = 0; j < board[i].length; j++) {

                // Prints the symbol stored at the current position
                System.out.print("| " + board[i][j] + " ");
            }

            // Ends the current row
            System.out.println("|");

            // Prints the border between rows
            System.out.println("+---+---+---+");
        }
    }
}
