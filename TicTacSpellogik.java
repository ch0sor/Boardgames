public class TicTacSpellogik {
    PlayerInput input = PlayerInput();
    PrintOut print = PrintOut();
    
    Tictacboard ticBoard = new Tictacboard();

        public void gameMenu(PlayerInput){
            //Import menu string choices from the class PrintOut
            int menuChoice = PlayerInput.readInt();
            switch(menuChoice){ //import int reader from PlayerInput, import before?
                case 1:
                    //Game rules, imported from PrintOut, valmöjlighet att återgå till menyn efteråt (ELLER valmöjlighet att se instruktionerna INNAN spelet startas)
                case 2:
                    //Game choices(?)/start tic-tac-toe
                    gameStart();
                case 3:
                    //(start other game)
                case 4:
                    //Learn about the creators
                case 5:
                    //close game
            }
        }
        
       
        public void gameStart(){
            chooseSymbol();
            ticBoard.startingBoardState();
            //String import print.board (Show the board)
            //String import: Ask where player wants to put their symbol (from the visual board with numbers on each spot,
            //the a scanner to get the Int input)
            ticBoard.placePiece();
            //String import print.currentBoard(?) print out an updated version of the board with the latest play
            checkWinner(); 
            //Kanske en metod för spelaren och en för motståndaren. Får se hur vi bygger upp det.
        }
    //Enumesnamn namnFörReferensen = Enumesnamn.valueOf()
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

        /**
         * Method to check if the player has three in row
         * (or if the bot has 3 in row or it's a draw)
         */
        public void checkWinner(){
            if(/*spelaren tre på rad*/){

            }else if(/*Motståndare 3 på rad*/){

            }else if(/*Kollar om det har blivit oavgjort */){
            
            }else {
                continue;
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


        public checkWinner(){

    for(int i = 0; i < 3; i++) {
        // Check rows
        if (ticBoard.boardSize[i][0] != ' ' && ticBoard.boardSize[i][0] == ticBoard.boardSize[i][1] && ticBoard.boardSize[i][1] == ticBoard.boardSize[i][2]) {
            System.out.println("Player " + ticBoard.boardSize[i][0] + " wins!");
            return;
        }
        // Check columns
        if (ticBoard.boardSize[0][i] != ' ' && ticBoard.boardSize[0][i] == ticBoard.boardSize[1][i] && ticBoard.boardSize[1][i] == ticBoard.boardSize[2][i]) {
            System.out.println("Player " + ticBoard.boardSize[0][i] + " wins!");
            return;
        }
    }
}



}
