public class GameMenu {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O);
    TicTacBoard ticBoard = new TicTacBoard();
    Opponent opponent = new Opponent("Test", TicTacSymbol.X);
    TicTacGameLogic ticLogic = new TicTacGameLogic(ticBoard); // Ser till att dennna kopplas till TTGameLogic
        

        /**
         * The holder of all Logic
         */
        public void gameMenu(){
            print.menuOptions();
            int menuChoice = input.readInt();
            switch(menuChoice){ //import int reader from PlayerInput, import before?
                case 1:
                    print.gameRules();
                    backToMenu();
                    break;
                case 2:
                    do {
                        gameStart();
                    } while (playAgain());
                    break;
                case 3:
                    print.menuChoiceThree();
                    backToMenu();
                    break;
                case 4:
                    print.creatorInfo();
                    backToMenu();
                    break;
                case 5:
                    print.exitMessage();
                    break;
            }

        }

        
        public TicTacSymbol gameStart(){ 

            ticBoard.startingBoardState();
            TicTacSymbol result;
            ticLogic.chosenSymbol(); // Call to set player and opponent symbols based on player's choice

            do {
                result = ticLogic.playSingleRound();
            } while (result == null); 

            if (result == TicTacSymbol.X || result == TicTacSymbol.O) {
                System.out.println("Player " + result + " wins!");
            } else {
                print.drawMessage();
            }

            return result;
        }
        
        public boolean playAgain(){
            print.playAgainMessage();
            String answer = input.readString();
                
            if(answer.equals("y") || answer.equals("yes")){
                return true;
            } else if (answer.equals("n") || answer.equals("no")){
                backToMenu();
                return false;
            } else {
                print.invalidInput();
                playAgain();
            } 

            return false;
        }


        public void backToMenu(){
            System.out.println("Do you wish to return to the main menu? Y or N"); // break out
            String answer = input.readString();
            if(answer.equals("y")|| answer.equals("Y")){
                print.clearTerminal();
                gameMenu();
            } else if (answer.equals("n") || answer.equals("N")){
                print.exitMessage();
            } else {
                print.invalidInput();
            }
        }


}