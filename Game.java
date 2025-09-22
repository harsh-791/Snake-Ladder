import java.util.List;
import java.util.ArrayList;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final Dice dice;
    private final WinningStrategy winningStrategy;
    private final KillingStrategy killingStrategy;
    private Player currentPlayer;
    private int currentPlayerIndex;
    private boolean gameOver;

    public Game(Board board, List<Player> players, Dice dice,
            WinningStrategy winningStrategy, KillingStrategy killingStrategy) {
        if (board == null || players == null || dice == null ||
                winningStrategy == null || killingStrategy == null) {
            throw new IllegalArgumentException("All parameters must be non-null");
        }
        if (players.isEmpty()) {
            throw new IllegalArgumentException("At least one player is required");
        }

        this.board = board;
        this.players = new ArrayList<>(players);
        this.dice = dice;
        this.winningStrategy = winningStrategy;
        this.killingStrategy = killingStrategy;
        this.currentPlayerIndex = 0;
        this.currentPlayer = players.get(0);
        this.gameOver = false;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getWinner() {
        return players.stream()
                .filter(Player::hasWon)
                .findFirst()
                .orElse(null);
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public boolean playTurn() {
        if (gameOver) {
            return false;
        }

        System.out.printf("\n--- %s's Turn ---%n", currentPlayer.getName());
        System.out.printf("Current position: %d%n", currentPlayer.getPosition());

        int diceRoll = currentPlayer.takeTurn(dice);

        int newPosition = currentPlayer.getPosition() + diceRoll;

        if (newPosition > board.getSize()) {
            System.out.printf("%s rolled %d but would exceed board size. Staying at position %d.%n",
                    currentPlayer.getName(), diceRoll, currentPlayer.getPosition());
        } else {
            currentPlayer.setPosition(newPosition);
            System.out.printf("%s moved to position %d%n", currentPlayer.getName(), newPosition);

            Transport transport = board.getTransportAt(newPosition);
            if (transport != null) {
                handleTransport(transport);
            }

            if (winningStrategy.hasWon(newPosition, board.getSize())) {
                currentPlayer.setHasWon(true);
                gameOver = true;
                System.out.printf("\n🎉 %s wins! 🎉%n", currentPlayer.getName());
                return false;
            }
        }

        nextPlayer();
        return true;
    }

    private void handleTransport(Transport transport) {
        System.out.printf("%s landed on a %s!%n", currentPlayer.getName(), transport.getEntityType());

        if (transport instanceof Snake) {
            killingStrategy.applyStrategy();
            currentPlayer.setPosition(transport.getEnd());
            System.out.printf("%s is now at position %d%n", currentPlayer.getName(), currentPlayer.getPosition());
        } else if (transport instanceof Ladder) {
            currentPlayer.setPosition(transport.getEnd());
            System.out.printf("%s climbed the ladder to position %d!%n",
                    currentPlayer.getName(), currentPlayer.getPosition());
        }
    }

    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        currentPlayer = players.get(currentPlayerIndex);
    }

    public void playGame() {
        System.out.println("=== Snake and Ladder Game Started ===");
        System.out.printf("Board size: %d%n", board.getSize());
        System.out.printf("Players: %s%n", players);
        System.out.printf("Transport entities: %d%n", board.getEntityCount());
        System.out.println("=====================================");

        while (!gameOver) {
            if (!playTurn()) {
                break;
            }
        }

        System.out.println("\n=== Game Over ===");
        Player winner = getWinner();
        if (winner != null) {
            System.out.printf("Winner: %s%n", winner.getName());
        }
    }

    public void resetGame() {
        for (Player player : players) {
            player.setPosition(0);
            player.setHasWon(false);
        }
        currentPlayerIndex = 0;
        currentPlayer = players.get(0);
        gameOver = false;
    }
}