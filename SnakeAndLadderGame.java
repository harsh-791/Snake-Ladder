import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SnakeAndLadderGame {
    private static final int BOARD_SIZE = 100;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Snake and Ladder Game!");
        System.out.println("=================================");

        Board board = createBoard();
        List<Player> players = createPlayers();
        Dice dice = new SixSidedDice();
        WinningStrategy winningStrategy = new DefaultWinningStrategy();
        KillingStrategy killingStrategy = new DefaultKillingStrategy();

        Game game = new Game(board, players, dice, winningStrategy, killingStrategy);

        displayGameSetup(game);

        game.playGame();

        askPlayAgain(game);

        scanner.close();
    }

    private static Board createBoard() {
        Board board = new Board(BOARD_SIZE);

        board.addTransport(16, new Snake(16, 6));
        board.addTransport(47, new Snake(47, 26));
        board.addTransport(49, new Snake(49, 11));
        board.addTransport(56, new Snake(56, 53));
        board.addTransport(62, new Snake(62, 19));
        board.addTransport(64, new Snake(64, 60));
        board.addTransport(87, new Snake(87, 24));
        board.addTransport(93, new Snake(93, 73));
        board.addTransport(95, new Snake(95, 75));
        board.addTransport(98, new Snake(98, 78));

        board.addTransport(1, new Ladder(1, 38));
        board.addTransport(4, new Ladder(4, 14));
        board.addTransport(9, new Ladder(9, 21));
        board.addTransport(21, new Ladder(21, 42));
        board.addTransport(28, new Ladder(28, 84));
        board.addTransport(36, new Ladder(36, 44));
        board.addTransport(51, new Ladder(51, 67));
        board.addTransport(71, new Ladder(71, 91));
        board.addTransport(80, new Ladder(80, 100));

        return board;
    }

    private static List<Player> createPlayers() {
        List<Player> players = new ArrayList<>();

        System.out.print("Enter number of players (1-4): ");
        int numPlayers = getValidInput(1, 4);

        for (int i = 1; i <= numPlayers; i++) {
            System.out.printf("Enter name for Player %d: ", i);
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                name = "Player" + i;
            }

            System.out.printf("Is %s a human player? (y/n): ", name);
            String isHuman = scanner.nextLine().trim().toLowerCase();

            if (isHuman.startsWith("y")) {
                players.add(new HumanPlayer(name));
            } else {
                players.add(new BotPlayer(name + " (Bot)"));
            }
        }

        return players;
    }

    private static int getValidInput(int min, int max) {
        int input;
        while (true) {
            try {
                input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.printf("Please enter a number between %d and %d: ", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.printf("Please enter a valid number between %d and %d: ", min, max);
            }
        }
    }

    private static void displayGameSetup(Game game) {
        System.out.println("\n=== Game Setup ===");
        System.out.printf("Board Size: %d%n", game.getBoard().getSize());
        System.out.printf("Transport Entities: %d%n", game.getBoard().getEntityCount());
        System.out.println("Players:");
        for (Player player : game.getPlayers()) {
            System.out.printf("  - %s%n", player.getName());
        }
        System.out.println("==================");
    }

    private static void askPlayAgain(Game game) {
        System.out.print("\nDo you want to play again? (y/n): ");
        String playAgain = scanner.nextLine().trim().toLowerCase();

        if (playAgain.startsWith("y")) {
            System.out.println("\nStarting new game...");
            game.resetGame();
            game.playGame();
            askPlayAgain(game);
        } else {
            System.out.println("Thank you for playing Snake and Ladder!");
        }
    }
}