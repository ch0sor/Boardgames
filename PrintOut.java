// All hail the printout class! This class is responsible for printing out the welcome message, 
// instructions, and the board to the console.

public class PrintOut {

    // Prints a welcome message when the game starts
    public void welcomeMessage(){
        System.out.println("Hello Stranger! Welcome to our Boardgame!");
        System.out.print("What may your name be?!");
        // name = input.readName();
        System.out.println("Arghhhh " + name + ", that's a mighty fine name! \n" + "Your first challenge awaits you! \n" + "Soon you will get five choices, choose wisely!");
    }
    public void menuOptions(){
        System.out.println("1. Consult the Pirate's Handbook");
        System.out.println("2. Raise the Anchor and Play!");
        System.out.println("3. Sail to Another Adventure!");
        System.out.println("4. Meet the Crew Behind This Vessel!");
        System.out.println("5. Abandon Ship, Ye Landlubber!");
    }

   public void gameRules(){
    System.out.println("Listen up, matey! The rules of the game be simple:\n" +
        "1. Yer battlefield is a 3x3 grid.\n" +
        "2. Choose yer mark, X or O. Yer rival takes the remaining mark. X always makes the first move!\n" +
        "3. Take turns placing yer marks in empty squares.\n" +
        "4. The first pirate to get three of their marks in a row (vertically, horizontally, or diagonally) claims victory!\n" +
        "5. When all nine squares be filled and neither pirate has three in a row, the battle ends in a draw. No treasure for either of ye!");
}


    public void chooseSymbolMessage(){
        System.out.println("Choose yer mark, X or O. X always makes the first move! \n" +
        "Enter 1 for X or 2 for O.");
    }

    /**
     * Tells the player what symbol they have chosen and what symbol the computer has chosen.
     * @param playerSymbol The symbol chosen by the player.
     */
    public void theChosenSymbol(TicTacSymbol playerSymbol) {

        TicTacSymbol computerSymbol;

        // Give the computer the opposite symbol
        if (playerSymbol == TicTacSymbol.X) {
            computerSymbol = TicTacSymbol.O;
        } else {
            computerSymbol = TicTacSymbol.X;
        }

        System.out.println("Yer mark be: " + playerSymbol);
        System.out.println("Yer rival's mark be: " + computerSymbol);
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
