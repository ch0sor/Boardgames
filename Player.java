public class Player{

    private String name;
    private TicTacSymbol symbol;
    private int round;
    private int score;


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

    public int getScore() {
        return score;
    }

    public void increaseRound() {
        this.round++;
    }

    public void increaseScore() {
        this.score++;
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

    public int setScore(int score) {
        this.score = score;
        return score;
    }

}
