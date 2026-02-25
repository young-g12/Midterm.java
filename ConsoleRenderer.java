public class ConsoleRenderer {

    public void render(Board board) {
        char[][] grid = board.getGrid();
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println("0 1 2 3 4 5 6");
    }

    public void printResult(GameState state) {
        switch (state) {
            case RED_WINS -> System.out.println("Red wins!");
            case YELLOW_WINS -> System.out.println("Yellow wins!");
            case DRAW -> System.out.println("It's a draw!");
            default -> {}
        }
    }
}