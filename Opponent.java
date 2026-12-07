
import java.util.ArrayList;
import java.util.Random;

/*
 * This class represents the computer opponent.
 * It extends Player because the computer is also a player.
 *
 * The computer chooses a random position from the empty
 * spaces on the game board.
 */
public class Opponent extends Player {

    PlayerInput input = new PlayerInput();
    
    private final Random random;

    // Constructor
    public Opponent(String name, TicTacSymbol symbol) {
        super(name, symbol);
        random = new Random();
    }

    /**
     * Finds an empty position and chooses one randomly.
     *
     * board = the current game board.
     *
     * Returns the position the computer wants to play.
     * Returns -1 if the board is full.
     * Method to choose a move for the opponent on the Tic Tac Toe board and place the opponent's symbol on the chosen position and make sure it is using piecePlace method from TicTacBoard to place the piece on the board
    */
     public int chooseMove(TicTacBoard board) {
        // Create a list to store empty positions
        ArrayList<Integer> emptyPositions = new ArrayList<>();
        TicTacSymbol[][] boardState = board.getBoardState();
        int columns = boardState[0].length;

        // Go through all positions on the board
        for (int i = 0; i < boardState.length; i++) {
            for (int j = 0; j < boardState[i].length; j++) {
                // Check if the position is empty
                if (board.isPiecePlacedValid(i, j)) {
                    emptyPositions.add(i * columns + j); // Convert 2D position to 1D index to make it easier for the computer to choose a random position
                }
            }
        }

        // Check if there are no empty positions left
        if (emptyPositions.isEmpty()) {
            return -1;
        }

        // Pick a random position from the list
        int randomPosition = random.nextInt(emptyPositions.size());
        int chosenPosition = emptyPositions.get(randomPosition);

        // Convert the chosen position back to row and column
        int row = chosenPosition / columns;
        int col = chosenPosition % columns;

        // Place the opponent's symbol on the chosen position using placePiece method from TicTacBoard
        board.placePiece(row, col, getTicTacSymbol());
        // Return the chosen board position
        return chosenPosition;
    }
}
