public abstract class Book {
    private String title;
    private boolean isAvailable;

    public Book(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getTitle() {
        return title;
    }

    // Common borrowing logic
    public final void borrowBook(User user) {
        if (isAvailable) {
            isAvailable = false;
            displayBorrowMessage(user);
            System.out.println("Borrowing Policy: " + user.getBorrowingStrategy().getStrategyName());
            System.out.println("Allowed days: " + user.getBorrowingStrategy().getBorrowingDays());
        } else {
            System.out.println(title + " is already taken.");
        }
    }

    protected abstract void displayBorrowMessage(User user);

    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " has been returned.");
    }
}
