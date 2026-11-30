public class TicTacSpellogik {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
<<<<<<< HEAD
    
=======
    Player player = new Player();
>>>>>>> f640c02e9b3602a68bb4157cf20625a007f0c7db
    Tictacboard ticBoard = new Tictacboard();
    AiOpponent opponent = new AiOpponent();

        public void welcomeToTicTac(Player name){
            print.welcomeMessage();
            System.out.println("Who is playing today?");
            name = input.readName();
        }

        /**
         * The holder of all Logic
         */
        public void gameMenu(input){
            print.personalWelcome(); //A personal welcome to the player using the given name in welcomeToTicTac
            print.menuOptions(); //Tells the choices
            int menuChoice = input.readInt();
            switch(menuChoice){ //import int reader from PlayerInput, import before?
                case 1:
                    print.gameRules();
                case 2:
                    gameStart();
                case 3:
                    //(start other game) ((demo in progress easter egg)) CEWL!
                case 4:
                    print.creatorinfo();
                case 5:
                    print.exitMessage();
                    break;
            }
        }
        
       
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

    //Enumsnamn namnFörReferensen = Enumesnamn.valueOf()
    TicTacPlayerSymbols playerSymbol = TicTacPlayerSymbols.valueOf();
        public String chooseSymbol(){ //Import enum? @_@ samt readChar från playerInput
            System.out.println("Would you like to play as 'X' or 'O'?");
            char playerSymbol = PlayerInput.readChar();
            if(playerSymbol == X){
                System.out.println("You have chosen X!");
                return playerSymbol;
            } else if (playerSymbol == O){
                System.out.println("You have chosen O!");
                return playerSymbol;
            } else {
                System.out.println("Invalid input, please try again");

            }
        }


        public void playAgain(){
                System.out.println("Do you want to play again?" + 
                \n "Y or N")
                String answer = input.readString();
                if(answer == "y" || "yes"){

                } else if (answer == "n" || "no"){

                } else {
                    System.out.println("Invalid input, please try again")
                    playAgain();
                }

        }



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
                //if(playerSymbol == true) ?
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
                return PrintOut.drawMessage(); // Return a draw message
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
                ticBoard.placePiece();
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
