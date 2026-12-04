import java.util.Scanner;

public class PlayerInput{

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
                System.out.println("Invalid input. Please enter a valid integer."); // break out
            }
        }
    }

    public char readChar() {
        while (true) {
            String input = scanner.nextLine();
            if (input.length() == 1) {
                return input.charAt(0);
            } else {
                System.out.println("Invalid input. Please enter X or O."); // break out
            }
        }
    }

    public String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = readString();

            //This regex matches a string made of letters, spaces, and hyphens, as long as it contains at least one letter.
            if (name.matches("(?=.*\\p{L})[\\p{L} -]+")) {
                return name;
            }
            System.out.println("Name must contain letters only. And/or cannot be empty. Please try again."); // Break out
        }
    }

    public static TicTacSymbol fromInt(int index) {
        switch (index) {
            case 1:
                return TicTacSymbol.X;
            case 2:
                return TicTacSymbol.O;
            default:
                throw new IllegalArgumentException("Invalid index for TicTacSymbol: " + index); // break out
        }
        
    
    }

    public void closeScanner() {
            scanner.close();
        }

}
