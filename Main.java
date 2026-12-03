public class Main {
    public static void main(String[] args) {
        GameMenu gameMenu = new GameMenu();
        PrintOut print = new PrintOut();
        PlayerInput input = new PlayerInput();

        print.welcomeMessage();
        gameMenu.gameMenu();
        
        

        input.closeScanner();

    }
}