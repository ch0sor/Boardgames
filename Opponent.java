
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
    

    private Random random;

    // Constructor
    public Opponent(String name, TicTacSymbol symbol) {
        super(name, symbol);
        random = new Random();
    }

    /*
     * Finds an empty position and chooses one randomly.
     *
     * board = the current game board
     *
     * Returns the position the computer wants to play.
     * Returns -1 if the board is full.
     */
    public int chooseMove(char[] board) {

        // Create a list to store empty positions
        ArrayList<Integer> emptyPositions = new ArrayList<>();

        // Go through all positions on the board
        for (int i = 0; i < board.length; i++) {

            // Check if the position is empty
            if (board[i] == ' ') {
                emptyPositions.add(i);
            }
        }

        // Check if there are no empty positions left
        if (emptyPositions.isEmpty()) {
            return -1;
        }

        // Pick a random position from the list
        int randomPosition = random.nextInt(emptyPositions.size());

        // Return the chosen board position
        return emptyPositions.get(randomPosition);
    }
}
