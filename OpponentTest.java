import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OpponentTest {
    
    // Test to check if the chooseMove method returns a valid position on an empty board using TictTacBoard
    @Test
    public void testChooseMoveOnEmptyBoard() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        Opponent opponent = new Opponent("Computer", TicTacSymbol.O);

        int move = opponent.chooseMove(board);

        // The move should be between 0 and 8 (inclusive) for a 3x3 board
        assertTrue(move >= 0 && move < 9, "The chosen move should be a valid position on the board.");
        assertEquals(TicTacSymbol.O, board.getBoardState()[move / 3][move % 3]);
    }

    @Test
    public void testChooseMoveUsesOnlyEmptySpaceAndReturnsMinusOneWhenFull() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (row != 1 || col != 2) {
                    board.placePiece(row, col, TicTacSymbol.X);
                }
            }
        }
        Opponent opponent = new Opponent("Computer", TicTacSymbol.O);

        assertEquals(5, opponent.chooseMove(board));
        assertEquals(TicTacSymbol.O, board.getBoardState()[1][2]);
        assertEquals(-1, opponent.chooseMove(board));
    }

    // Test to check if the chooseMove method returns -1 when the board is full using TictTacBoard should also check if it is a draw
    @Test
    public void testChooseMoveOnFullBoard() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board.placePiece(row, col, TicTacSymbol.X);
            }
        }
        Opponent opponent = new Opponent("Computer", TicTacSymbol.O);

        int move = opponent.chooseMove(board);

        // The move should be -1 since the board is full
        assertEquals(-1, move, "The chosen move should be -1 when the board is full.");
    }
    
    // Test to check if the chooseMove method returns a valid position on a partially filled board using TictTacBoard
    @Test
    public void testChooseMoveOnPartiallyFilledBoard() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        board.placePiece(0, 0, TicTacSymbol.X);
        board.placePiece(1, 1, TicTacSymbol.O);
        Opponent opponent = new Opponent("Computer", TicTacSymbol.O);

        int move = opponent.chooseMove(board);

        // The move should be between 0 and 8 (inclusive) for a 3x3 board and not on the occupied positions
        assertTrue(move >= 0 && move < 9, "The chosen move should be a valid position on the board.");
        assertNotEquals(0, move, "The chosen move should not be on an occupied position.");
        assertNotEquals(4, move, "The chosen move should not be on an occupied position.");
    }
}
