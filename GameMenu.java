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
                    ticLogic.gameStart();
                case 3:
                    //(start other game) ((demo in progress easter egg)) CEWL!
                case 4:
                    // print.creatorinfo();
                case 5:
                    // print.exitMessage();
                    break;
            }
        }

        public void playAgain(){
            System.out.println("Do you want to play again?" + 
            "\n Y or N");
            String answer = input.readString();
                
            if(answer.equals("y") || answer.equals("yes")){

            } else if (answer.equals("n") || answer.equals("no")){

            } else {
                System.out.println("Invalid input, please try again");
                playAgain();
            }

        }

        public boolean gameStart(){ 

            boolean playAgain = true;
            ticBoard.startingBoardState();
            
            while(playAgain){
                ticLogic.playSingleRound();
                
                //String import print.board (Show the board)
                //String import: Ask where player wants to put their symbol (from the visual board with numbers on each spot,
                //the a scanner to get the Int input)
                //String import print.currentBoard(?) print out an updated version of the board with the latest play
                
            }

            return true;
        }
}
