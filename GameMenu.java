public class GameMenu {
    PlayerInput input = new PlayerInput();
    // PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O);
    TicTacBoard ticBoard = new TicTacBoard();
    Opponent opponent = new Opponent("Test", TicTacSymbol.X);
    TicTacGameLogic ticLogic = new TicTacGameLogic();


        public void welcomeToTicTac(Player name){
                // print.welcomeMessage();
                System.out.println("Who is playing today?");
                // name = input.readName();
        }

        /**
         * The holder of all Logic
         */
        public void gameMenu(PlayerInput input){
            // print.personalWelcome(); //A personal welcome to the player using the given name in welcomeToTicTac
            // print.menuOptions(); //Tells the choices
            int menuChoice = input.readInt();
            switch(menuChoice){ //import int reader from PlayerInput, import before?
                case 1:
                    // print.gameRules();
                case 2:
                    do {
                        gameStart();
                    } while (playAgain());
                    break;
                case 3:
                    //(start other game) ((demo in progress easter egg)) CEWL!
                case 4:
                    // print.creatorinfo();
                case 5:
                    // print.exitMessage();
                    break;
            }
        }

        public boolean playAgain(){
            System.out.println("Do you want to play again?" + 
            "\n Y or N");
            String answer = input.readString();
                
            if(answer.equals("y") || answer.equals("yes")){
                return true;
            } else if (answer.equals("n") || answer.equals("no")){
                return false;
            } else {
                System.out.println("Invalid input, please try again");
                playAgain();
            } 

            return false;

        }

        
        public void clearTerminal(){ //COpilot generated this, I think it works but not sure
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }


        
        public TicTacSymbol gameStart(){ 

            ticBoard.startingBoardState();
            TicTacSymbol result;
            do {
                result = ticLogic.playSingleRound();
            } while (result == null); 

            if (result == TicTacSymbol.X || result == TicTacSymbol.O) {
                System.out.println("Player " + result + " wins!");
            } else {
                System.out.println("It's a draw!");
            }

            return result;
        }
}
