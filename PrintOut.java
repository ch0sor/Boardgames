// All hail the printout class! This class is responsible for printing out the welcome message, 
// instructions, and the board to the console.


public class PrintOut {

    public static void welcomeMessage() {
        System.out.println("Welcome to Tic Tac Toe!");
    }

    public static void instructions() {
        System.out.println("Get three in a row to win!");
        System.out.println("Player 1 = X");
        System.out.println("Player 2 = O");
    }

    public static void boardPrintout() {
        System.out.println("+---+---+---+");
        System.out.println("| X | O |   |");
        System.out.println("+---+---+---+");
        System.out.println("|   | X |   |");
        System.out.println("+---+---+---+");
        System.out.println("| O |   | X |");
        System.out.println("+---+---+---+");
    }
}
