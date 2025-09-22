public class BotPlayer extends Player {

    public BotPlayer(String name) {
        super(name);
    }

    @Override
    public int takeTurn(Dice dice) {
        int rollResult = dice.roll();
        System.out.printf("%s (Bot) rolled: %d%n", name, rollResult);

        return rollResult;
    }
}
