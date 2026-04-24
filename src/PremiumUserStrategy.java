public class PremiumUserStrategy implements BorrowingStrategy {
    @Override
    public int getBorrowingDays() {
        return 30; // Premium users can borrow for 30 days
    }

    @Override
    public String getStrategyName() {
        return "Premium User Policy";
    }
}
