public class Board {

    public static final int ROWS = 6;
    public static final int COLS = 7;

    private final char[][] grid;

    public Board() {
        grid = new char[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                grid[r][c] = '.';
            }
        }
    }

    public boolean isValidMove(int col) {
        return col >= 0 && col < COLS && grid[0][col] == '.';
    }

    public void dropPiece(int col, char symbol) {
        for (int r = ROWS - 1; r >= 0; r--) {
            if (grid[r][col] == '.') {
                grid[r][col] = symbol;
                break;
            }
        }
    }

    public boolean isFull() {
        for (int c = 0; c < COLS; c++) {
            if (grid[0][c] == '.') return false;
        }
        return true;
    }

    public char[][] getGrid() {
        return grid;
    }

    public GameState checkGameState(char currentSymbol) {
        if (hasFour(currentSymbol)) {
            return currentSymbol == 'R'
                    ? GameState.RED_WINS
                    : GameState.YELLOW_WINS;
        }
        if (isFull()) return GameState.DRAW;
        return GameState.ONGOING;
    }

    private boolean hasFour(char symbol) {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                if (checkDirection(r, c, 0, 1, symbol) ||  // horizontal
                    checkDirection(r, c, 1, 0, symbol) ||  // vertical
                    checkDirection(r, c, 1, 1, symbol) ||  // diagonal \
                    checkDirection(r, c, 1, -1, symbol))   // diagonal /
                    return true;
            }
        }
        return false;
    }

    private boolean checkDirection(int r, int c, int dr, int dc, char symbol) {
        for (int i = 0; i < 4; i++) {
            int nr = r + dr * i;
            int nc = c + dc * i;
            if (nr < 0 || nr >= ROWS || nc < 0 || nc >= COLS
                    || grid[nr][nc] != symbol) {
                return false;
            }
        }
        return true;
    }

    public Board copy() {
        Board copy = new Board();
        for (int r = 0; r < ROWS; r++) {
            System.arraycopy(this.grid[r], 0, copy.grid[r], 0, COLS);
        }
        return copy;
    }
}