public class PhysicalBook extends Book{

    public PhysicalBook(String title) {
        super(title);
    }

    @Override
    protected void displayBorrowMessage(User user) {
        System.out.println("Physical Book: " + getTitle() + " has been borrowed by " + user.getName() + ".");
    }
}
