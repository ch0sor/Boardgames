public enum TicTacSymbol {
    E('-'),
    X('X'),
    O('O');

    private final char symbol;

    //E = empty

    TicTacSymbol(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

}

