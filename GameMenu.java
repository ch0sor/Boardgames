public class GameMenu {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    TicTacBoard ticBoard = new TicTacBoard();
    TicTacGameLogic ticLogic = new TicTacGameLogic(ticBoard);
    Player player = new Player(PlayerInput.name, ticLogic.symbol);
    Opponent opponent = new Opponent("Matt", ticLogic.symbol);
        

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
                case 4:
                    print.creatorInfo();
                    backToMenu();
                case 5:
                    print.exitMessage();
                    break;
                default:
                    PrintOut.invalidInput("1, 2, 3, 4, or 5.");
                    gameMenu();
            }

        }

        public void gameStart() {
            ticBoard.startingBoardState();
            ticLogic.chosenSymbol();
            ticLogic.playSingleRound();
        }

        
        /*public TicTacSymbol gameStart(){ 

            ticBoard.startingBoardState();
            TicTacSymbol result;
            ticLogic.chosenSymbol();
            do {
                result = ticLogic.playSingleRound();
            } while (result == null); 

            if (result == TicTacSymbol.X || result == TicTacSymbol.O) {
                System.out.println("Player " + result + " wins!");
            } else {
                print.drawMessage();
                playAgain();
            }

            return result;
        } */
        
        public boolean playAgain(){
            while (true) {
                print.playAgainMessage();
                String answer = input.readString();

                if (answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes")) {
                    return true;
                } else if (answer.equalsIgnoreCase("n") || answer.equalsIgnoreCase("no")) {
                    backToMenu();
                    return false;
                } else {
                    PrintOut.invalidInput("Y or N.");
                }
            }
        }


        public void backToMenu(){
            while (true) {
                System.out.println("Do you wish to return to the main menu? Y or N");
                String answer = input.readString();
                if (answer.equalsIgnoreCase("y")) {
                    print.clearTerminal();
                    gameMenu();
                    return;
                } else if (answer.equalsIgnoreCase("n")) {
                    print.exitMessage();
                    return;
                } else {
                    PrintOut.invalidInput("Y or N.");
                }
            }
        }


}