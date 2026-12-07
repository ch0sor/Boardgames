// All hail the printout class! This class is responsible for printing out the welcome message, 
// instructions, and the board to the console.

public class PrintOut {
    String name;

    PlayerInput input = new PlayerInput();
    Player player = new Player(name, TicTacSymbol.O);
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

            System.out.println("\nYer mark be: " + playerSymbol);
            System.out.println("Yer rival's mark be: " + computerSymbol + "\n\n");
        }

        public void printBoard(TicTacBoard board) {
            TicTacSymbol[][] boardSize = board.getBoardSize();
            System.out.println("Current Board State:");
            System.out.println("  | C1| C2| C3|");
            System.out.println("  +---+---+---+");
            for (int i = 0; i < boardSize.length; i++) {
                System.out.print("R" + (i + 1) + "| ");
                for (int j = 0; j < boardSize[i].length; j++) {
                    System.out.print(boardSize[i][j].getSymbol() + " | ");
                }
                System.out.println();
                System.out.println("  +---+---+---+");
            }
        }

        public String yourTurnMessage = " it's yer turn. Where on the board de ye want to place ye symbol?";

        public static void invalidInput(String expectedInput) {
            System.out.println("Blimey! Ye've gone off course. Please enter " + expectedInput);
        }

        // Prints a welcome message when the game starts
        public void welcomeMessage(){
            System.out.println("Ahoy, ye scallywag! Welcome to our Boardgame Tavern!");
            name = input.readName("What be yer name, matey? ");
            System.out.println("\nArrr, " + name + "! That's a mighty fine name!\n");
        }


        public void menuOptions(){
            System.out.println("\nFive choices lie ahead of ye. Choose yer course wisely, matey! \n");
            System.out.println("1. Consult the Pirate's Handbook");
            System.out.println("2. Raise the Anchor and Play!");
            System.out.println("3. Set Sail for Sinking Ships");
            System.out.println("4. Meet the Crew Behind This Vessel!");
            System.out.println("5. Abandon Ship, Ye Landlubber! \n");
        }


        public void gameRules(){
            System.out.println("\nListen up, matey! The rules of the game be simple:\n" +
                "1. Yer battlefield is a 3x3 grid.\n" +
                "2. Choose yer mark, X or O. Yer rival takes the remaining mark!\n" +
                "   The odds choose the first move, so be ready to defend yer honor!\n" +
                "3. Take turns placing yer marks in empty squares.\n" + //Lägg till lite om hur valsystemet funkar
                "4. The first pirate to get three of their marks in a row (vertically, horizontally, or diagonally) claims victory!\n" +
                "5. When all nine squares be filled and neither pirate has three in a row, the battle ends in a draw. No treasure for either of ye! \n");
        }

        public void menuChoiceTwo(){
            System.out.println("Ye choose to try yer hand at some good'ol Tic-Tac-Toe aye?!");
        }

        public void menuChoiceThree(){
            System.out.println("Blimey! The developers sank before they could finish this ship.\n" +
            "There be no game here, matey. Back to the tavern with ye!");

        }

        /**
         * A guide for the player to place a piece
         */
        public void placementGuide(){
            System.out.println("How to place yer mark! \n" +
            "First enter the row (1-3), \n" +
            "Then enter the column (1-3) for yer desired square. \n \n" +
            "For example, to place yer mark in the top-left square, enter: 1 and then 1 again \n" +
            "To place yer mark in the bottom-right square, enter: 3 and then 3 again \n");
            input.waitForContinue("Now.. press Enter to start the game!..");
        } 


        public void chooseRow(){
            System.out.println("What row do ye choose? (1-3)");
        }


        public void chooseColumn(){
            System.out.println("What column do ye choose? (1-3)");
        }


        public static void chooseSymbolMessage(){
            System.out.println("choose yer mark, X or O! \n" +
            "Enter: \n" + "1 for X \n2 for O\n\n");
        }


        public void creatorInfo() {
        System.out.println("This game was forged by a crew of four weary pirates:\n" +
                "1. Ardi the Merciless\n" +
                "2. Damian the Doomed\n" +
                "3. Cajsa the Cursed\n" +
                "4. Shipwrecked Sam\n" +
                "\nThey sailed through endless bugs, stormy deadlines,\n" +
                "and treacherous seas of Java code.\n" +
                "They gave their blood, sweat, tears, and sanity.\n" +
                "\nMay their tortured souls rest in peace...\n" +
                "At least until the next project.");
        }

        

        public void exitMessage() {
            System.out.println("Ye be abandoning ship, eh? Farewell, ye landlubber! May the winds be ever in yer favor!");
        }


        public void drawMessage() {
            System.out.println("Arrr! The battle be a draw! No treasure for either of ye! \n");
            
        }


        public void playAgainMessage() {
            System.out.println("Do ye wish to raise the anchor and play again, or be ye a coward who abandons ship? \n" +
            "Y or N");

        }


        public void clearTerminal() {
            System.out.print("\033[H\033[2J\033[3J");
            System.out.flush();
        }



        public void winnerX (){
            System.out.println("Raise the Jolly Roger!\n" +
            "X has conquered the seas and claimed the treasure!\n" +
            "O has met defeat and sunk to Davy Jones' Locker!");
        }

        public void winnerO(){
            System.out.println("Raise the Jolly Roger!\n" +
            "O has conquered the seas and claimed the treasure!\n" +
            "X has met defeat and sunk to Davy Jones' Locker!");
        }

        public void printScoreBoard(Player player, Player opponent) {
            System.out.println("Scoreboard:");
            System.out.println(player.getName() + ": " + player.getScore());
            System.out.println(opponent.getName() + ": " + opponent.getScore());
        }

}




































/*

          _..-""""-.._
      _.-'     ☠      '-._
     (____________________)
        /              \
       |   ◉       ▓▓▓  |
       |       /        |
       |      ╭─╮       |
        \_____│ │______/
         \\\\\│ │//////
          \\\\│ ╰─╮///
           \\\│   ├─╮
              │   │ │
              ╰─────╯

    Shhhh... not a word, matey!

*/



























/*
one potato
two potato
three potato
four potato
five potato
six potato
seven potato
eight potato
nine potato
ten potato
eleven potato
twelve potato
thirteen potato
fourteen potato
fifteen potato
sixteen potato
seventeen potato
eighteen potato
nineteen potato
twenty potato
twenty-one potato
twenty-two potato
twenty-three potato
twenty-four potato
twenty-five potato
twenty-six potato
twenty-seven potato
twenty-eight potato
twenty-nine potato
thirty potato
thirty-one potato
thirty-two potato
thirty-three potato
thirty-four potato
thirty-five potato
thirty-six potato
thirty-seven potato
thirty-eight potato
thirty-nine potato
forty potato
forty-one potato
forty-two potato

*/