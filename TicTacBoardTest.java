import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicTacBoardTest {
    // Test to check if the board is initialized correctly with empty spaces
    @Test
    public void testStartingBoardState() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        TicTacSymbol[][] expectedBoard = {
            {TicTacSymbol.E, TicTacSymbol.E, TicTacSymbol.E},
            {TicTacSymbol.E, TicTacSymbol.E, TicTacSymbol.E},
            {TicTacSymbol.E, TicTacSymbol.E, TicTacSymbol.E}
        };
        assertArrayEquals(expectedBoard, board.getBoardState());
    }

    // Test to print the board state for visual inspection
    @Test
    public void testPrintBoardState() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        TicTacSymbol[][] currentState = board.getBoardState();
        for (int i = 0; i < currentState.length; i++) {
            for (int j = 0; j < currentState[i].length; j++) {
                System.out.print(currentState[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Test to check if placing a piece on the board works correctly
    @Test
    public void testPlacePiece() {
        TicTacBoard board = new TicTacBoard();
        board.startingBoardState();
        board.placePiece(0, 0, TicTacSymbol.X);
        assertEquals(TicTacSymbol.X, board.getBoardState()[0][0]);
    }
}
