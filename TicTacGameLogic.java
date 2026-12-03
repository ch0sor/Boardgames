public class TicTacGameLogic {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O); //Temporära inputs
    TicTacBoard ticBoard = new TicTacBoard();
    Opponent opponent = new Opponent("Test", TicTacSymbol.X); //Temporära inputs
    TicTacSymbol symbol = PlayerInput.fromInt(input.readInt());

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
                if (ticBoard.boardSize[i][0] != TicTacSymbol.E && TicTacSymbol.X == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] &&
                    ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2] ||
	
                    ticBoard.boardSize[0][i] != TicTacSymbol.E && TicTacSymbol.X == ticBoard.boardSize[i][0] &&
        public char checkWinner(){
            for(int i = 0; i < 3; i++) {
                if (ticBoard.boardSize[i][0] != TicTacSymbol.E && TicTacSymbol.X == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] &&
                    ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2] ||
	
                    ticBoard.boardSize[0][i] != TicTacSymbol.E && TicTacSymbol.X == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
                    ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i] ||

                    ticBoard.boardSize[0][0] != TicTacSymbol.E && TicTacSymbol.X == ticBoard.boardSize[0][0] &&
                    ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2] ||

                    ticBoard.boardSize[0][2] != TicTacSymbol.E && TicTacSymbol.X == ticBoard.boardSize[0][2] &&
                    ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]) {
                     
                    return 'X';
                }

                if (ticBoard.boardSize[i][0] != TicTacSymbol.E && TicTacSymbol.O == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] &&
                    ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2] ||
	
                    ticBoard.boardSize[0][i] != TicTacSymbol.E && TicTacSymbol.O == ticBoard.boardSize[i][0] &&
                    ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
                    ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i] ||

                    ticBoard.boardSize[0][0] != TicTacSymbol.E && TicTacSymbol.O == ticBoard.boardSize[0][0] &&
                    ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2] ||

                    ticBoard.boardSize[0][2] != TicTacSymbol.E && TicTacSymbol.O == ticBoard.boardSize[0][2] &&
                    ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]){

                    return 'O';
                }

                //PrintWinner??
                
            }
            
            return 'E'; // No winner yet

            // }
            // for(int i = 0; i < 9;) {
            
            //     if (ticBoard.boardSize[i][0] != TicTacSymbol.E && 
            //         ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] && 
            //         ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2]) {
                    
            //         return TicTacSymbol.WinningSymbol; // Return the winning symbol (X or O)
            //     }

            //     // Check columns
            //     if (ticBoard.boardSize[0][i] != TicTacSymbol.E && 
            //         ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
            //         ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i]) {
                    
            //         return result = ticBoard.boardSize[0][i]; 
            //     }

            //     // Check diagonals
            //     if (ticBoard.boardSize[0][0] != TicTacSymbol.E && 
            //         ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
            //         ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2]) {
                    
            //         return result = ticBoard.boardSize[0][0];
            //     }
            //     if (ticBoard.boardSize[0][2] != TicTacSymbol.E &&
            //         ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
            //         ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]) {
                    
            //         return result = ticBoard.boardSize[0][2]; 
            //     }


            //     // Check for draw
            //     boolean isDraw = true;

            //     for (int l = 0; l < 3; l++) {
            //         for (int j = 0; j < 3; j++) {
            //             if (ticBoard.boardSize[l][j] == TicTacSymbol.E) {
            //                 isDraw = false;
            //                 break;
            //             }
            //         }
            //     }
            //     for (int l = 0; l < 3; l++) {
            //         for (int j = 0; j < 3; j++) {
            //             if (ticBoard.boardSize[l][j] == TicTacSymbol.E) {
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
            // return TicTacSymbol.E; Return a default value if no winner or draw is found
            //     return null; // No winner or draw yet
            // return TicTacSymbol.E; Return a default value if no winner or draw is found
        }
    
        public TicTacSymbol playSingleRound(){ 
            print.printBoard(ticBoard);
            // X places piece
         
            print.printBoard(ticBoard);
            checkWinner();
            // O places piece
          
            print.printBoard(ticBoard);

            checkWinner();
            return null;
        }

    

        public boolean isFull(){
            for (int i = 0; i < 9; i++){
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

        public void printWinner() { 
            
            if (checkWinner() == 'X') {
                System.out.println("Player " + TicTacSymbol.X + " wins!");
            } else if (checkWinner() == 'O') {
                System.out.println("Player " + TicTacSymbol.O + " wins!");
            
        }
    }

}



