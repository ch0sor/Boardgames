public class TicTacBoard extends Board{

    TicTacBoard() {
        super(3,3);
    }

    TicTacSymbol[][] getBoardSize() {
        return boardSize;
    }

    /**
     * Method to initialize the Tic Tac Toe board with empty spaces
    */
    @Override 
    void startingBoardState() {
        for(int i = 0; i < boardRows; i++) {
            for(int j = 0; j < boardColumns; j++) {
                boardSize[i][j] = null; // Symbols.EMPTY
            }
        }
    }

    /** 
    *Method to place a piece on the board if the move is valid
    */
    @Override
    void placePiece(int row, int col, TicTacSymbol symbol) { //Något här stämmer ej MVH Cajsa; Ogiltiga drag ignoreras här MVH Damian;
        if (isPiecePlacedValid(row, col)) {
            boardSize[row][col] = symbol;
        } else {
            System.out.println("Invalid move. Please try again."); // break out
        }
    }

    // Method to check if a piece can be placed at a given position (within bounds and on an empty cell)
    boolean isPiecePlacedValid(int row, int col) {
        // Check if the piece can be placed within the bounds of the board and if the cell is empty
        return row >= 0 && row < boardRows && col >= 0 && col < boardColumns && boardSize[row][col] == null; // Symbols.EMPTY
    }
}
    