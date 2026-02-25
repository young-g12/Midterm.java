import java.util.Scanner;

public class GameEngine {

    private final ConsoleRenderer renderer;
    private final Scanner scanner;

    public GameEngine() {
        this.renderer = new ConsoleRenderer();
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        System.out.print("Enter seed for AI: ");
        long seed = Long.parseLong(scanner.nextLine());

        boolean playAgain;

        do {
            playGame(seed);

            System.out.print("Play again? (y/n): ");
            playAgain = scanner.nextLine().equalsIgnoreCase("y");

        } while (playAgain);
    }

    private void playGame(long seed) {

        Board board = new Board();

        Player human = new HumanPlayer('R', scanner);
        Player computer = new ComputerPlayer('Y', 'R', seed);

        Player current = human;
        GameState state = GameState.ONGOING;

        while (state == GameState.ONGOING) {

            renderer.render(board);

            int move = current.getMove(board);
            board.dropPiece(move, current.getSymbol());

            state = board.checkGameState(current.getSymbol());

            current = (current == human) ? computer : human;
        }

        renderer.render(board);
        renderer.printResult(state);
    }
}