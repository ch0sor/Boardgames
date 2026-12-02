public class Player{

    private String name;
    private TicTacSymbol symbol;
    private int round;


    public Player(String name, TicTacSymbol symbol) {
        this.name = name;
        this.symbol = symbol;
        this.round = 0;
    }

    public String getName() {
        return name;
    }

    public TicTacSymbol getTicTacSymbol() {
        return symbol;
    }

    public int getRound() {
        return round;
    }

    public void increaseRound() {
        this.round++;
    }

    public String setName(String name) {
        this.name = name;
        return name;
    }

    public TicTacSymbol setTicTacSymbol(TicTacSymbol symbol){
        this.symbol = symbol;
        return symbol;
    }

    public int setRound(int round) {
        this.round = round;
        return round;
    }

}
