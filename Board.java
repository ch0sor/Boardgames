abstract class Board {
    // Rows and columns of the board
    int boardRows;
    int boardColumns;

    // 2D / Multi-dimensional array to represent the board
    TicTacSymbol[][] boardSize = new TicTacSymbol[boardRows][boardColumns];

    // Constructor to initialize the board after assigning the number of rows and columns
    Board(int boardRows, int boardColumns) {
        this.boardRows = boardRows;
        this.boardColumns = boardColumns;
        boardSize = new TicTacSymbol[boardRows][boardColumns];
    }

    //Get the current state of the board
    public TicTacSymbol[][] getBoardState() {
        return boardSize;
    }

    // Abstract method to be implemented by subclasses for initializing the board state
    abstract void startingBoardState();

    // Need a method to make it able to place a piece on the board
    abstract void placePiece(int row, int col, TicTacSymbol symbol);
}