public class Main {
    public static void main(String[] args) {
        LibraryService library = LibraryService.getInstance();

        library.addBook(BookFactory.createBook("physical", "Harry Potter"));
        library.addBook(BookFactory.createBook("ebook", "Clean Code"));
        library.addBook(BookFactory.createBook("historical", "The Great Gatsby"));

        User user1 = new User("John", false);
        User user2 = new User("Alice", true);

        System.out.println("Testing Borrowing:");
        library.borrowBook("Harry Potter", user1);

        System.out.println("\nTesting Premium Borrowing:");
        library.borrowBook("Clean Code", user2);

        System.out.println("\nTesting Unavailable Book:");
        library.borrowBook("Harry Potter", user2);

        System.out.println("\nReturning Book:");
        library.returnBook("Harry Potter");

        System.out.println("\nBorrowing again:");
        library.borrowBook("Harry Potter", user2);
    }
}
