public class TicTacGameLogic {
    PlayerInput input = new PlayerInput();
    // PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O); //Temporära inputs
    TicTacBoard ticBoard = new TicTacBoard();
    Opponent opponent = new Opponent("Test", TicTacSymbol.X); //Temporära inputs
    TicTacSymbol symbol = TicTacSymbol.valueOf(input.readChar); //THIS IS PROBLEM ALSO


        public boolean gameStart(){ 
            boolean playAgain = true;   
            chooseSymbol();
            ticBoard.startingBoardState();
            
            while(playAgain){//forloop?
                playSingleRound();
                
                //String import print.board (Show the board)
                //String import: Ask where player wants to put their symbol (from the visual board with numbers on each spot,
                //the a scanner to get the Int input)
                //String import print.currentBoard(?) print out an updated version of the board with the latest play
                
            }
        }

        //Enumsnamn namnFörReferensen = Enumesnamn.valueOf()
        public char chooseSymbol(){ //Import enum? @_@ samt readChar från playerInput
            System.out.println("Would you like to play as 'X' or 'O'?");
            char symbol = input.readChar();
            if(symbol == TicTacSymbol.X){
                System.out.println("You have chosen X!");
                return symbol;
            } else if (symbol.equals(char)){
                System.out.println("You have chosen O!");
                return symbol;
            } else {
                System.out.println("Invalid input, please try again");
            }
        }//DAMIAN FIX THIS!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

___________________________________________

        /**
         * Checks if there is three in a row;
         * - Horizontally
         * - Vertically
         * - Diagonally
         * 
         * And if there is a draw
         */
        public Character checkWinner(){
            for(int i = 0; i < 3; i++) {
            // Check rows
                if (ticBoard.boardSize[i][0] != ' ' && // Symbol.EMPTY ?
                    ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] && 
                    ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2]) {
                
                    return ticBoard.boardSize[i][0]; // Return the winning symbol
                }

                // Check columns
                if (ticBoard.boardSize[0][i] != ' ' && // Symbol.EMPTY ?
                    ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && 
                    ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i]) {
                    
                    return ticBoard.boardSize[0][i]; // Return the winning symbol
                }

                // Check diagonals
                if (ticBoard.boardSize[0][0] != ' ' && // Symbol.EMPTY ?
                    ticBoard.boardSize[0][0] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][2]) {
                    
                    return ticBoard.boardSize[0][0]; // Return the winning symbol
                }
                if (ticBoard.boardSize[0][2] != ' ' && // Symbol.EMPTY ?
                    ticBoard.boardSize[0][2] == ticBoard.boardSize[1][1] && 
                    ticBoard.boardSize[1][1] == ticBoard.boardSize[2][0]) {
                    
                    return ticBoard.boardSize[0][2]; // Return the winning symbol
                    //Needs to check what the player is playing after checking the winning symbol
                    //if symbol == true) ?
                }

                // Check for draw
                boolean isDraw = true;

                for (int l = 0; l < 3; l++) {
                    for (int j = 0; j < 3; j++) {
                        if (ticBoard.boardSize[l][j] == ' ') { // Symbol.EMPTY ?
                            isDraw = false;
                            break;
                        }
                    }
                }
            
                if (isDraw){
                    // return PrintOut.drawMessage(); // Return a draw message
                }

                return null; // No winner or draw yet

            }
        }


        public void playSingleRound(){ 
            //Boarden ska skrivas ut med uppdaterade spelplaceringarna
            //readInt, läsa spelarens input och skicka det till boarden?
            //
            String winner = null;
           
            while(winner == null){
                ticBoard.placePiece(2, 3, TicTacSymbol.X);
                winner = checkWinner();

                if(winner != null){
                    break; 
                }

                opponent.PlacePiece(); // Method to handle the opponent's move
                // SEPERAT LOGIK FÖR OPPONENT? 
                checkWinner(); // Check for a winner after the opponent's move
            }

           /* DOUBLE CODE
            if (winner != null){
                if (winner.equals("X") || winner.equals("O")){
                    System.out.println(winner + " wins!");
                } else {
                    System.out.println(print.drawMessage()); // This will print the draw message
                }
            }
            */
        }

}
