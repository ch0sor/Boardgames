public class GameMenu {
    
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

}
