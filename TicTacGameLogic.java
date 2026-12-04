public class TicTacGameLogic {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O); //Temporära inputs
    Opponent opponent = new Opponent("Test", TicTacSymbol.X); //Temporära inputs
    TicTacBoard ticBoard; // Detta var dubbelkodning, vi har redan en TicTacBoard i GameMenu

    // Setter för spelare och motståndares symboler baserat på spelarens val
    public int chosenSymbol() {
        print.chooseSymbolMessage();
        TicTacSymbol symbol = PlayerInput.fromInt(input.readInt());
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

        }
    
        public TicTacSymbol playSingleRound(){
            while (true){
               print.printBoard(ticBoard); 
               System.out.println("Player X enter row and column:"); // break out to PrintOut

               int row = input.readInt();
               int col = input.readInt();

                if (ticBoard.isPiecePlacedValid(row, col)) {
                    ticBoard.placePiece(row, col, TicTacSymbol.X);
                } else {
                    print.invalidInput();
                    continue; // Prompt the player to enter a valid move again
                }

                if (checkWinner() == 'X') {
                    return TicTacSymbol.X; // Player X wins
                }
                if (isFull()) {
                    return null; // Draw
                }

                print.printBoard(ticBoard);
                System.out.println("Player O enter row and column:"); // break out to PrintOut

                opponent.makeMove(ticBoard); // Opponent makes a move

                if (ticBoard.isPiecePlacedValid(row, col)) {
                    ticBoard.placePiece(row, col, TicTacSymbol.O);
                } else {
                    print.invalidInput();
                    continue; // Prompt the player to enter a valid move again
                }

                if (checkWinner() == 'O') {
                    return TicTacSymbol.O; // Player O wins
                }

                if (isFull()) {
                    return null; // Draw
                }

            } 
            
           
        }

    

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

      public TicTacGameLogic(TicTacBoard ticBoard) {
            this.ticBoard = ticBoard;
        }
}



