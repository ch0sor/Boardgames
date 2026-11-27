public class TicTacSpellogik {
    PlayerInput input = PlayerInput();
    PrintOut print = PrintOut();
    TicTacPlayerSymbols playerSymbol = TicTacPlayerSymbols();

    /*
        gameStart()

        gameMenu()

        chooseSymbol() (Om man vill ha X el O)

        checkWinner() (metod som kollar efter varje runda om man fått tre på rad)

        if notWinner() (metod som kollar om man förlorar)

        else if draw() (metod som kollar om det blev oavgjort)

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

        }

        public char chooseSymbol(){ //Import enum? @_@
            System.out.println("Would you like to play as 'X' or 'O'?");
            char playerSymbol = PlayerInput.readChar();
            if(playerSymbol == X){
                return playerSymbol;
            } else if (playerSymbol == O){
                return playerSymbol;
            } else {
                System.out.println("Invalid input, please try again");

            }
        }



}
