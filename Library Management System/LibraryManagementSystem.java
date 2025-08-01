import java.util.*;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("Java Programming", "James Gosling"));
        library.addBook(new Book("Data Structures", "Seymour Lipschutz"));
        library.addBook(new Book("Clean Code", "Robert C. Martin"));
        library.addBook(new Book("Design Patterns", "Erich Gamma"));

        library.displayAllBooks();

        library.borrowBook("M101", "Java Programming");
        library.borrowBook("M102", "Data Structures");
        library.borrowBook("M101", "Clean Code");

        library.displayBorrowedBooks();

        Map<String, List<String>> borrowedMap = library.getMemberBorrowMap();
        library.displayMemberBorrows(borrowedMap);
    }
}
