public class DefaultKillingStrategy implements KillingStrategy {

    @Override
    public void applyStrategy() {
        System.out.println("Player hit by snake! Sending back to start position.");
    }
}
