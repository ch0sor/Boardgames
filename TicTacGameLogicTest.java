import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicTacGameLogicTest {

    // Test to check if the board is initialized correctly with empty spaces
    @Test
    public void testStartingBoardState() {
        
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);

        board.startingBoardState();
        TicTacSymbol[][] boardState = board.getBoardSize();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(TicTacSymbol.E, boardState[i][j], "The board should be initialized with empty spaces");
            }
        }
    }

    // Test to check if the game correctly identifies a winner
    @Test
    public void testCheckWinner() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();
        // Simulate a winning condition for 'X'
        board.placePiece(0, 0, TicTacSymbol.X);
        board.placePiece(0, 1, TicTacSymbol.X);
        board.placePiece(0, 2, TicTacSymbol.X);

        assertEquals('X', gameLogic.checkWinner(), "The winner should be 'X'");

        // Reset the board and simulate a winning condition for 'O'
        board.startingBoardState();
        board.placePiece(1, 0, TicTacSymbol.O);
        board.placePiece(1, 1, TicTacSymbol.O);
        board.placePiece(1, 2, TicTacSymbol.O);

        assertEquals('O', gameLogic.checkWinner(), "The winner should be 'O'");

        // Reset the board and check for no winner
        board.startingBoardState();
        assertEquals('E', gameLogic.checkWinner(), "There should be no winner");
    }

    @Test
    public void testWinnerScoreIsAwardedToPlayerWithWinningSymbol() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        gameLogic.player.setTicTacSymbol(TicTacSymbol.O);
        gameLogic.opponent.setTicTacSymbol(TicTacSymbol.X);

        board.startingBoardState();
        board.placePiece(0, 0, TicTacSymbol.X);
        board.placePiece(0, 1, TicTacSymbol.X);
        board.placePiece(0, 2, TicTacSymbol.X);
        gameLogic.awardWinnerScore(gameLogic.checkWinner());

        assertEquals(0, gameLogic.player.getScore());
        assertEquals(1, gameLogic.opponent.getScore());

        board.startingBoardState();
        board.placePiece(1, 0, TicTacSymbol.O);
        board.placePiece(1, 1, TicTacSymbol.O);
        board.placePiece(1, 2, TicTacSymbol.O);
        gameLogic.awardWinnerScore(gameLogic.checkWinner());

        assertEquals(1, gameLogic.player.getScore());
        assertEquals(1, gameLogic.opponent.getScore());
    }

    // Test to check if the game correctly identifies a draw condition whit the isFull() method
    @Test
    public void testCheckDraw() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();

        // Simulate a draw condition
        board.placePiece(0, 0, TicTacSymbol.X);
        board.placePiece(0, 1, TicTacSymbol.O);
        board.placePiece(0, 2, TicTacSymbol.X);
        board.placePiece(1, 0, TicTacSymbol.O);
        board.placePiece(1, 1, TicTacSymbol.X);
        board.placePiece(1, 2, TicTacSymbol.O);
        board.placePiece(2, 0, TicTacSymbol.O);
        board.placePiece(2, 1, TicTacSymbol.X);
        board.placePiece(2, 2, TicTacSymbol.O);

        assertTrue(gameLogic.isFull(), "The game should be a draw");
        assertEquals('E', gameLogic.checkWinner(), "There should be no winner");
    }

    // Test to check if the game correctly identifies an ongoing game
    @Test
    public void testCheckOngoingGame() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();

        // Simulate an ongoing game
        board.placePiece(0, 0, TicTacSymbol.X);
        board.placePiece(0, 1, TicTacSymbol.O);

        assertFalse(gameLogic.isFull(), "The game should not be a draw");
        assertEquals('E', gameLogic.checkWinner(), "There should be no winner");
    }

    // Test to check if winning conditions are correctly identified for diagonal wins
    @Test
    public void testCheckDiagonalWin() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();

        // Simulate a diagonal winning condition for 'X'
        board.placePiece(0, 0, TicTacSymbol.X);
        board.placePiece(1, 1, TicTacSymbol.X);
        board.placePiece(2, 2, TicTacSymbol.X);

        assertEquals('X', gameLogic.checkWinner(), "The winner should be 'X'");
    }

    // Test to simulate if the board is being updated between moves and if the game logic correctly identifies the state of the game after each move
    @Test
    public void testBoardUpdate() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();

        // Simulate a move
        board.placePiece(0, 0, TicTacSymbol.X);
        assertEquals(TicTacSymbol.X, board.boardSize[0][0], "The piece should be placed correctly");

        // Simulate another move
        board.placePiece(0, 1, TicTacSymbol.O);
        assertEquals(TicTacSymbol.O, board.boardSize[0][1], "The piece should be placed correctly");
    }

    // Test to see if we can't place a piece on an already occupied cell
    @Test
    public void testPlacePieceOnOccupiedCell() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();

        // Place a piece
        board.placePiece(0, 0, TicTacSymbol.X);
        assertEquals(TicTacSymbol.X, board.boardSize[0][0], "The piece should be placed correctly");

        // Try to place another piece on the same cell
        board.placePiece(0, 0, TicTacSymbol.O);
        assertEquals(TicTacSymbol.X, board.boardSize[0][0], "The piece should not be replaced");
    }

    // Test to check if a symbol can be placed outside the bounds of the board
    @Test
    public void testPlacePieceOutOfBounds() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board);
        board.startingBoardState();

        // Try to place a piece outside the bounds of the board
        board.placePiece(-1, 0, TicTacSymbol.X);
        assertEquals(TicTacSymbol.E, board.boardSize[0][0], "The piece should not be placed outside the bounds of the board");

        board.placePiece(3, 3, TicTacSymbol.O);
        assertEquals(TicTacSymbol.E, board.boardSize[2][2], "The piece should not be placed outside the bounds of the board");
    }

    // Test to check if symbol have been trying to place a symbol on an already occupied cell, the game logic should not allow it and the board state should remain unchanged but give the option to try again
    @Test
    public void testPlacePieceOnOccupiedCellWithRetry() {
        TicTacBoard board = new TicTacBoard();
        TicTacGameLogic gameLogic = new TicTacGameLogic(board) ;
        board.startingBoardState();

        // Place a piece
        board.placePiece(0, 0, TicTacSymbol.X);
        assertEquals(TicTacSymbol.X, board.boardSize[0][0], "The piece should be placed correctly");

        // Try to place another piece on the same cell
        board.placePiece(0, 0, TicTacSymbol.O);
        assertEquals(TicTacSymbol.X, board.boardSize[0][0], "The piece should not be replaced");

        // The player should be prompted to try again (this would be handled in the UI layer)
    }
}
