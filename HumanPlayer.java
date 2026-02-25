import java.util.Scanner;

public class HumanPlayer implements Player {

    private final char symbol;
    private final Scanner scanner;

    public HumanPlayer(char symbol, Scanner scanner) {
        this.symbol = symbol;
        this.scanner = scanner;
    }

    @Override
    public int getMove(Board board) {
        while (true) {
            System.out.print("Choose column (0-6): ");
            try {
                int col = Integer.parseInt(scanner.nextLine());
                if (board.isValidMove(col)) {
                    return col;
                }
                System.out.println("Invalid move. Try again.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    @Override
    public char getSymbol() {
        return symbol;
    }
}