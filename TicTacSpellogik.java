public class TicTacSpellogik {
    PlayerInput input = PlayerInput();
    PrintOut print = PrintOut();
    

        playAgain()
     */

        public void gameMenu(PlayerInput){
            //Import menu string choices from the class PrintOut
            int menuChoice = PlayerInput.readInt();
            switch(menuChoice){ //import int reader from PlayerInput, import before?
                case 1:
                    //Game rules, imported from PrintOut
                case 2:
                    //Game choices(?)/start tic-tac-toe
                    //gameStart();
                case 3:
                    //(start other game)
                case 4:
                    //Learn about the creators
                case 5:
                    //close game-method from this class
            }
        }

        public void gameStart(){
            //???
            checkWinner(); //Kanske en metod för spelaren och en för motståndaren. Får se hur vi bygger upp det.
        }

        public char chooseSymbol(TicTacPlayerSymbols){ //Import enum? @_@ samt readChar från playerInput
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
            if(/*tre på rad*/){

            }else if(/*Motståndare 3 på rad*/){

            }else if(/*Kollar om det har blivit oavgjort */){
            
            }else {
                continue;
            }
        }
}
