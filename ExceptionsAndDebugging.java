
public class ExceptionsAndDebugging {

    /**
     * Handles invalid integer input.
     */
    public static void handleNumberFormatException(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    /**
     * Handles invalid player symbol choices.
     */
    public static void handleIllegalArgumentException(int choice) {
        try {
            if (choice != 1 && choice != 2) {
                throw new IllegalArgumentException("Invalid symbol choice.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid choice. Enter 1 for X or 2 for O.");
        }
    }

    /**
     * Handles invalid array indexes.
     */
    public static void handleArrayIndexOutOfBoundsException() {
        try {
            TicTacSymbol[][] board = new TicTacSymbol[3][3];
            TicTacSymbol symbol = board[3][3];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid board position.");
        }
    }

    /**
     * Handles invalid indexes in indexed structures.
     */
    public static void handleIndexOutOfBoundsException() {
        try {
            java.util.List<String> players = new java.util.ArrayList<>();
            players.get(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("The requested index does not exist.");
        }
    }

    /**
     * Handles attempts to use null objects.
     */
    public static void handleNullPointerException() {
        try {
            Player player = null;
            player.getName();
        } catch (NullPointerException e) {
            System.out.println("An object has not been initialized.");
        }
    }

    /**
     * Handles unexpected Scanner input types.
     */
    public static void handleInputMismatchException() {
        try {
            java.util.Scanner scanner = new java.util.Scanner("hello");
            scanner.nextInt();
            scanner.close();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Unexpected input type.");
        }
    }

    /**
     * Prints debugging information.
     */
    public static void debug(String message) {
        System.out.println("[DEBUG] " + message);
    }
}
