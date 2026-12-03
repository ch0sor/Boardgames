public class GameMenu {
    PlayerInput input = new PlayerInput();
    PrintOut print = new PrintOut();
    Player player = new Player("Test", TicTacSymbol.O);
    TicTacBoard ticBoard = new TicTacBoard();
    Opponent opponent = new Opponent("Test", TicTacSymbol.X);
    TicTacGameLogic ticLogic = new TicTacGameLogic();
        

        /**
         * The holder of all Logic
         */
        public void gameMenu(){
            print.welcomeMessage();
            print.menuOptions();
            menuChoice();
        }

        public void menuChoice(){
            int menuChoice = input.readInt();
            switch(menuChoice){ //import int reader from PlayerInput, import before?
                case 1:
                    print.gameRules();
                case 2:
                    do {
                        gameStart();
                    } while (playAgain());
                    break;
                    do {
                        gameStart();
                    } while (playAgain());
                    break;
                case 3:
                    print.menuChoiceThree();
                    //metod för att skicka spelaren tillbaka till menyn
                case 4:
                    print.creatorInfo();
                    //metod för att skicka spelaren tillbaka till menyn
                case 5:
                    print.exitMessage();
                    break;
            }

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
                print.drawMessage();
                playAgain();
            }

            return result;
        }
        
        public boolean playAgain(){
            print.playAgainMessage();
            String answer = input.readString();
                
            if(answer.equals("y") || answer.equals("yes")){
                return true;
            } else if (answer.equals("n") || answer.equals("no")){
                return false;
            } else {
                print.invalidInput();
                playAgain();
            } 

            return false;
        }


        public void clearTerminal(){ //COpilot generated this, I think it works but not sure /Cajsa
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }


        
        public boolean gameStart(){ 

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