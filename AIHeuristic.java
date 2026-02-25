import java.util.Random;

public class AIHeuristic {

    private final Random random;

    public AIHeuristic(long seed) {
        this.random = new Random(seed);
    }

    public int chooseMove(Board board, char aiSymbol, char opponentSymbol) {

        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;

        for (int col = 0; col < Board.COLS; col++) {

            if (!board.isValidMove(col)) continue;

            Board copy = board.copy();
            copy.dropPiece(col, aiSymbol);

            if (copy.checkGameState(aiSymbol) == GameState.RED_WINS ||
                copy.checkGameState(aiSymbol) == GameState.YELLOW_WINS) {
                return col; // winning move
            }

            int score = scorePosition(copy, aiSymbol);

            if (score > bestScore ||
                (score == bestScore && random.nextBoolean())) {
                bestScore = score;
                bestMove = col;
            }
        }

        return bestMove;
    }

    private int scorePosition(Board board, char symbol) {

        int score = 0;

        // center preference
        for (int r = 0; r < Board.ROWS; r++) {
            if (board.getGrid()[r][Board.COLS / 2] == symbol) {
                score += 3;
            }
        }

        return score;
    }
}