public class EBook extends Book{

    public EBook(String title) {
        super(title);
    }

    @Override
    protected void displayBorrowMessage(User user) {
        System.out.println(user.getName() + " borrowed the e-book: " + getTitle());
    }
}
