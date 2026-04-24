public class User {
    private String name;
    private boolean isPremium;
    private BorrowingStrategy borrowingStrategy;

    public User(String name) {
        this.name = name;
        setPremium(false); // Default to regular
    }

    public User(String name, boolean isPremium) {
        this.name = name;
        setPremium(isPremium);
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
        if (isPremium) {
            this.borrowingStrategy = new PremiumUserStrategy();
        } else {
            this.borrowingStrategy = new RegularUserStrategy();
        }
    }

    public BorrowingStrategy getBorrowingStrategy() {
        return borrowingStrategy;
    }
}
