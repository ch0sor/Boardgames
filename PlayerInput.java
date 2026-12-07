import java.util.Scanner;

public class PlayerInput{
    public static String name;


    //PrintOut print = new PrintOut();

    private final Scanner scanner = new Scanner(System.in);

    public String readString() {
        return scanner.nextLine();
    }

    public int readInt() {
        while (true) {
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                PrintOut.invalidInput("an integer.");
            }
        }
    }

    public char readChar() {
        while (true) {
            String input = scanner.nextLine();
            if (input.length() == 1) {
                return input.charAt(0);
            } else {
                PrintOut.invalidInput("X or O.");
            }
        }
    }

    public String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            name = readString();

            //This regex matches a string made of letters, spaces, and hyphens, as long as it contains at least one letter.
            if (name.matches("(?=.*\\p{L})[\\p{L} -]+")) {
                return name;
            }
            PrintOut.invalidInput("a proper pirate name, matey! Letters, spaces, and hyphens only.");
        }
    }

    public static TicTacSymbol fromInt(int index) {
        while (true) {
            PrintOut.chooseSymbolMessage();
            switch (index) {
                case 1:
                    return TicTacSymbol.X;
                case 2:
                    return TicTacSymbol.O;
                default:
                    PrintOut.invalidInput("1 or 2.");
                    index = new PlayerInput().readInt(); // Prompt for input again
                    break;
                    //throw new IllegalArgumentException();
            }
        } 
    }

    public void waitForContinue(String prompt) {
        System.out.print(prompt);
        scanner.nextLine();
    }


    public void closeScanner() {
            scanner.close();
        }

}
