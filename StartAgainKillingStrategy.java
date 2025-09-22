public class StartAgainKillingStrategy implements KillingStrategy {

    @Override
    public void applyStrategy() {
        System.out.println("Player hit by snake! Starting again from the beginning!");
    }
}
