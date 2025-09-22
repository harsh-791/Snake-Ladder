import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(String name) {
        super(name);
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int takeTurn(Dice dice) {
        System.out.printf("%s, press Enter to roll the dice...", name);
        scanner.nextLine();

        int rollResult = dice.roll();
        System.out.printf("%s rolled: %d%n", name, rollResult);

        return rollResult;
    }
}
