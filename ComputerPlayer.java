public class ComputerPlayer implements Player {

    private final char symbol;
    private final char opponentSymbol;
    private final AIHeuristic ai;

    public ComputerPlayer(char symbol, char opponentSymbol, long seed) {
        this.symbol = symbol;
        this.opponentSymbol = opponentSymbol;
        this.ai = new AIHeuristic(seed);
    }

    @Override
    public int getMove(Board board) {
        return ai.chooseMove(board, symbol, opponentSymbol);
    }

    @Override
    public char getSymbol() {
        return symbol;
    }
}