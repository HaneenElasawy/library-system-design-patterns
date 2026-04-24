public class HistoricalBook extends Book {
    public HistoricalBook(String title) {
        super(title);
    }
    @Override
    protected void displayBorrowMessage(User user) {
        System.out.println("Historical Book: " + getTitle() + " has been borrowed by " + user.getName() + ".");
    }
 }
