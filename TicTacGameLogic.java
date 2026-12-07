import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

public class TicTacGameLogic {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    TicTacBoard ticBoard;
    TicTacSymbol symbol;
    Player player = new Player(input.name, symbol);
    Opponent opponent = new Opponent("Davy Jones", symbol);

        // Setter för spelare och motståndares symboler baserat på spelarens val
        public int chosenSymbol() {
        print.clearTerminal();
        print.menuChoiceTwo();
        player.setName(input.name); // Set the player's name from input
        opponent.setName("Matt"); // Set the opponent's name to "Matt"
        PrintOut.chooseSymbolMessage();
        symbol = PlayerInput.fromInt(input.readInt());
        if (symbol == TicTacSymbol.X) {
            player.setTicTacSymbol(TicTacSymbol.X);
            opponent.setTicTacSymbol(TicTacSymbol.O);
        } else if (symbol == TicTacSymbol.O) {
            opponent.setTicTacSymbol(TicTacSymbol.X);
            player.setTicTacSymbol(TicTacSymbol.O);
        } else {
            PrintOut.invalidInput("an integer between 1 and 2.");
            return chosenSymbol(); // Recursive call to prompt for a valid symbol again
        }
        print.theChosenSymbol(symbol);
        input.waitForContinue("Press Enter to continue...");
        print.clearTerminal();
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
        
            if  (checkWinnerX()) {
                return 'X';
            } else if (checkWinnerO()) {
                return 'O';
            } else {
                return ' '; // No winner yet
            }
        }
            
            public boolean checkWinnerX(){
                for (int i = 0; i < 3; i++) {
                    // Check rows
                    if (ticBoard.boardSize[i][0] == TicTacSymbol.X && ticBoard.boardSize[i][1] == TicTacSymbol.X && ticBoard.boardSize[i][2] == TicTacSymbol.X) {
                        return true;
                    }
                    // Check columns
                    if (ticBoard.boardSize[0][i] == TicTacSymbol.X && ticBoard.boardSize[1][i] == TicTacSymbol.X && ticBoard.boardSize[2][i] == TicTacSymbol.X) {
                        return true;
                    }
                    // Check diagonals
                    if (ticBoard.boardSize[0][0] == TicTacSymbol.X && ticBoard.boardSize[1][1] == TicTacSymbol.X && ticBoard.boardSize[2][2] == TicTacSymbol.X) {
                        return true;
                    }
                    // Check the other diagonal
                    if (ticBoard.boardSize[0][2] == TicTacSymbol.X && ticBoard.boardSize[1][1] == TicTacSymbol.X && ticBoard.boardSize[2][0] == TicTacSymbol.X) {
                        return true;
                    }
                }
                return false;
            }

            public boolean checkWinnerO(){
                for (int i = 0; i < 3; i++) {
                    // Check rows
                    if (ticBoard.boardSize[i][0] == TicTacSymbol.O && ticBoard.boardSize[i][1] == TicTacSymbol.O && ticBoard.boardSize[i][2] == TicTacSymbol.O) {
                        return true;
                    }
                    // Check columns
                    if (ticBoard.boardSize[0][i] == TicTacSymbol.O && ticBoard.boardSize[1][i] == TicTacSymbol.O && ticBoard.boardSize[2][i] == TicTacSymbol.O) {
                        return true;
                    }
                    // Check diagonals
                    if (ticBoard.boardSize[0][0] == TicTacSymbol.O && ticBoard.boardSize[1][1] == TicTacSymbol.O && ticBoard.boardSize[2][2] == TicTacSymbol.O) {
                        return true;
                    }
                    // Check the other diagonal
                    if (ticBoard.boardSize[0][2] == TicTacSymbol.O && ticBoard.boardSize[1][1] == TicTacSymbol.O && ticBoard.boardSize[2][0] == TicTacSymbol.O) {
                        return true;
                    }
                }
                return false;
            }
    

        // Method to play the game by looping through a queue of player and opponent turns that is a takes a shuffled list of players and opponents, and returns the winning symbol or null if no winner yet
        public void playSingleRound() {
            ticBoard.getBoardSize();
            List<Player> contestens = new ArrayList<>();
            contestens.add(player);
            contestens.add(opponent);
            print.placementGuide();
            input.waitForContinue("Press Enter to start the game...");
            print.clearTerminal();
            // Shuffle the turn queue to randomize the order of turns
            java.util.Collections.shuffle(contestens);
            System.out.println("\n\nTurn order: " + contestens.get(0).getName() + " goes first.");

            Queue<Player> turnQueue = new LinkedList<>(); // Use a queue to manage turns
            // Loop through the turn queue until a winner is found or the board is full
            while (checkWinner() == ' ' && !isFull()) {
                // use a queue to make each take turns in order, and check if the player or opponent is first in the queue, and then remove them from the queue after their turn
                turnQueue.offer(contestens.get(0));
                turnQueue.offer(contestens.get(1));

                input.waitForContinue("Press Enter to continue");
                print.clearTerminal();

                System.out.println("\nThis is the updated board now ");
                print.printBoard(ticBoard);

                //Inpiut to start game and then use print.clearTerminal(); in the loop to clear before every turn.

                if (turnQueue.peek() == player) {// Get the current player from the queue
                    do {
                        System.out.println(player.getName() + " it's yeerr turn. Where on the board de ye want to place ye symbol? Choose a row and a column (1-3):");
                        System.out.print("Choose row (1-3): ");
                        int row = input.readInt() - 1; // Convert to 0-based index
                        System.out.print("Choose column (1-3): ");
                        int col = input.readInt() - 1; // Convert to 0-based index
                        if (row < 0 || row > 2 || col < 0 || col > 2) {
                            System.out.println("Invalid input. Please choose a row and column between 1 and 3.");
                            continue; // Prompt for input again
                        }
                        if (ticBoard.boardSize[row][col] != TicTacSymbol.E) {
                            System.out.println("That cell is already occupied. Please choose another cell.");
                            continue; // Prompt for input again
                        }
                        ticBoard.placePiece(row, col, player.getTicTacSymbol());
                        System.out.println("This is where ye placed ye symbol: ");
                        print.printBoard(ticBoard);

                        break; // Exit the loop after a valid move
                    } while (true);
                    turnQueue.poll(); // Remove the current player from the queue
                } 
                checkWinner();
                if (turnQueue.peek() == opponent) {
                    System.out.println("\n\nIs yeer opponent's " + opponent.getName() + " turn.");
                    opponent.chooseMove(ticBoard);
                    turnQueue.poll(); // Remove the current player from the queue
                }
            }

            char winner = checkWinner();
            if (isFull() && winner == ' ') {
                print.drawMessage();
            } else {
                awardWinnerScore(winner);
                printWinner();
            }
                
        }

        void awardWinnerScore(char winningSymbol) {
            if (winningSymbol == ' ') {
                return;
            }

            if (player.getTicTacSymbol() != null
                    && winningSymbol == player.getTicTacSymbol().getSymbol()) {
                player.increaseScore();
                print.printScoreBoard(player, opponent);
            } else if (opponent.getTicTacSymbol() != null
                    && winningSymbol == opponent.getTicTacSymbol().getSymbol()) {
                opponent.increaseScore();
                print.printScoreBoard(player, opponent);
            } else {
                throw new IllegalStateException("Winning symbol is not assigned to a player.");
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

        public void printWinner() { 
                if (checkWinner() == 'X') {
                    print.winnerX();
                } else if (checkWinner() == 'O') {
                    print.winnerO();
                }
            }

        public boolean isFull(){
            for (int i = 0; i < 3; i++){
                    if (ticBoard.boardSize[i][0] == TicTacSymbol.E || 
                        ticBoard.boardSize[i][1] == TicTacSymbol.E || 
                        ticBoard.boardSize[i][2] == TicTacSymbol.E) {
                        return false; 
                    }
                    if (ticBoard.boardSize[0][i] == TicTacSymbol.E || 
                        ticBoard.boardSize[1][i] == TicTacSymbol.E || 
                        ticBoard.boardSize[2][i] == TicTacSymbol.E) {
                        return false; 
                    }
                }

            return true; // All cells are filled
        }

        public TicTacGameLogic(TicTacBoard ticBoard) { // Constructor to initialize the TicTacBoard
            this.ticBoard = ticBoard;
        }



}



