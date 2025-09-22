import java.util.Random;

public class SixSidedDice implements Dice {
    private final Random random;
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 6;

    public SixSidedDice() {
        this.random = new Random();
    }

    @Override
    public int roll() {
        return random.nextInt(MAX_VALUE - MIN_VALUE + 1) + MIN_VALUE;
    }
}
