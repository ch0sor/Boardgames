abstract class Board {
    // Rows and columns of the board
    int boardRows;
    int boardColumns;

    // 2D / Multi-dimensional array to represent the board
    char[][] boardSize = new char[boardRows][boardColumns];

    Board(int boardRows, int boardColumns) {
        this.boardRows = boardRows;
        this.boardColumns = boardColumns;
    }

    // Abstract method to be implemented by subclasses for initializing the board state
    abstract void startingBoardState();
}