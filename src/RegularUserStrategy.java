public class RegularUserStrategy implements BorrowingStrategy {
    @Override
    public int getBorrowingDays() {
        return 14; // Regular users can borrow for 14 days
    }

    @Override
    public String getStrategyName() {
        return "Regular User Policy";
    }
}
