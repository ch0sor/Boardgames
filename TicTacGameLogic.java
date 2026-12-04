import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

public class TicTacGameLogic {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O); //Temporära inputs
    TicTacBoard ticBoard = new TicTacBoard();
    Opponent opponent = new Opponent("Test", TicTacSymbol.X); //Temporära inputs
    TicTacSymbol symbol;
    

    // Setter för spelare och motståndares symboler baserat på spelarens val
    public int chosenSymbol() {
        print.chooseSymbolMessage();
        symbol = PlayerInput.fromInt(input.readInt());
        if (symbol == TicTacSymbol.X) {
            player.setTicTacSymbol(TicTacSymbol.X);
            opponent.setTicTacSymbol(TicTacSymbol.O);
        } else if (symbol == TicTacSymbol.O) {
            opponent.setTicTacSymbol(TicTacSymbol.X);
            player.setTicTacSymbol(TicTacSymbol.O);
        } else {
            print.invalidInput();
            return chosenSymbol(); // Recursive call to prompt for a valid symbol again
        }
        print.theChosenSymbol(symbol);
        return 0; // Returnerar 0 för att indikera att metoden har körts klart. Kan ändras beroende på behov.
    }

        /**
         * Checks if there is three in a row;
         * @param Horizontally
         * @param Vertically
         * @param Diagonally
         * 
         * @see if there is a draw
         */
        public char checkWinner(){
            for(int i = 0; i < 3; i++) {
                if (ticBoard.boardSize[i][0] != null && TicTacSymbol.X == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] &&
                    ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2] ||
	
                    ticBoard.boardSize[0][i] != null && TicTacSymbol.X == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
                    ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i] ||

                    ticBoard.boardSize[0][0] != null && TicTacSymbol.X == ticBoard.boardSize[0][0] &&
                    ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2] ||

                    ticBoard.boardSize[0][2] != null && TicTacSymbol.X == ticBoard.boardSize[0][2] &&
                    ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]) {
                     
                    return 'X';
                }

                if (ticBoard.boardSize[i][0] != null && TicTacSymbol.O == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] &&
                    ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2] ||
	
                    ticBoard.boardSize[0][i] != null && TicTacSymbol.O == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
                    ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i] ||

                    ticBoard.boardSize[0][0] != null && TicTacSymbol.O == ticBoard.boardSize[0][0] &&
                    ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2] ||

                    ticBoard.boardSize[0][2] != null && TicTacSymbol.O == ticBoard.boardSize[0][2] &&
                    ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]){

                    return 'O';
                }

                //PrintWinner??
                
            }
            
            return ' '; // No winner yet

            // }
            // for(int i = 0; i < 9;) {
            
            //     if (ticBoard.boardSize[i][0] != null && 
            //         ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] && 
            //         ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2]) {
                    
            //         return TicTacSymbol.WinningSymbol; // Return the winning symbol (X or O)
            //     }

            //     // Check columns
            //     if (ticBoard.boardSize[0][i] != null && 
            //         ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
            //         ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i]) {
                    
            //         return result = ticBoard.boardSize[0][i]; 
            //     }

            //     // Check diagonals
            //     if (ticBoard.boardSize[0][0] != null && 
            //         ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
            //         ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2]) {
                    
            //         return result = ticBoard.boardSize[0][0];
            //     }
            //     if (ticBoard.boardSize[0][2] != null &&
            //         ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
            //         ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]) {
                    
            //         return result = ticBoard.boardSize[0][2]; 
            //     }


            //     // Check for draw
            //     boolean isDraw = true;

            //     for (int l = 0; l < 3; l++) {
            //         for (int j = 0; j < 3; j++) {
            //             if (ticBoard.boardSize[l][j] == null) {
            //                 isDraw = false;
            //                 break;
            //             }
            //         }
            //     }
            //     for (int l = 0; l < 3; l++) {
            //         for (int j = 0; j < 3; j++) {
            //             if (ticBoard.boardSize[l][j] == null) {
            //                 isDraw = false;
            //                 break;
            //             }
            //         }
            //     }
            
            //     if (isDraw){
            //         // return PrintOut.drawMessage(); // Return a draw message
            //     }
            //     if (isDraw){
            //         // return PrintOut.drawMessage(); // Return a draw message
            //     }

            //     return null; // No winner or draw yet
            // return null; Return a default value if no winner or draw is found
            //     return null; // No winner or draw yet
            // return null; Return a default value if no winner or draw is found
        }

        // Method to play the game by looping through a queue of player and opponent turns that is a takes a shuffled list of players and opponents, and returns the winning symbol or null if no winner yet
        public void playSingleRound() {
            ticBoard.getBoardSize();
            List<Player> contestens = new ArrayList<>();
            contestens.add(player);
            contestens.add(opponent);

            // Shuffle the turn queue to randomize the order of turns
            java.util.Collections.shuffle(contestens);
            System.out.println("Turn order: " + contestens.get(0).getName() + " goes first.");

            Queue<Player> turnQueue = new LinkedList<>(); // Use a queue to manage turns
            // Loop through the turn queue until a winner is found or the board is full
            while (checkWinner() == ' ' && !isFull()) {
                // use a queue to make each take turns in order, and check if the player or opponent is first in the queue, and then remove them from the queue after their turn
                turnQueue.offer(contestens.get(0));
                turnQueue.offer(contestens.get(1));

                System.out.println("This is ye board now ");
                print.printBoard(ticBoard);

                if (turnQueue.peek() == player) {// Get the current player from the queue
                    System.out.println(player.getName() + " it's yeerr turn. Where on the board de ye want to place ye symbol? Choose a row and a column (1-3):");
                    System.out.print("Choose row (1-3): ");
                    int row = input.readInt() - 1; // Convert to 0-based index
                    System.out.print("Choose column (1-3): ");
                    int col = input.readInt() - 1; // Convert to 0-based index
                    ticBoard.placePiece(row, col, player.getTicTacSymbol());
                    System.out.println("This is where ye placed ye symbol: ");
                    print.printBoard(ticBoard);
                    turnQueue.poll(); // Remove the current player from the queue
                } else if (turnQueue.peek() == opponent) {
                    System.out.println("Is yeer opponent's" + player.getName() + " turn.");
                    opponent.chooseMove(ticBoard);
                    turnQueue.poll(); // Remove the current player from the queue
                }
            }

            if (isFull() && checkWinner() == ' ') {
                print.drawMessage();
            } else {
                printWinner();
            }
                
        }
        

        /*public TicTacSymbol playSingleRound(){ 
            print.printBoard(ticBoard);
            // X places piece
         
            print.printBoard(ticBoard);
            checkWinner();
            // O places piece
          
            print.printBoard(ticBoard);

            checkWinner();
            return null;
        }  */

    

        public boolean isFull(){
            for (int i = 0; i < 9; i++){
                    if (ticBoard.boardSize[i][0] == null || 
                        ticBoard.boardSize[i][1] == null || 
                        ticBoard.boardSize[i][2] == null) {
                        return false; 
                    }
                    if (ticBoard.boardSize[0][i] == null || 
                        ticBoard.boardSize[1][i] == null || 
                        ticBoard.boardSize[2][i] == null) {
                        return false; 
                    }
                }

            return true; // All cells are filled
        }

        public void printWinner() { 
            
            if (checkWinner() == 'X') {
                System.out.println("Player " + TicTacSymbol.X + " wins!");
            } else if (checkWinner() == 'O') {
                System.out.println("Player " + TicTacSymbol.O + " wins!");
            
        }
    }

}



