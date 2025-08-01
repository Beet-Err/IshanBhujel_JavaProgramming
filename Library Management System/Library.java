import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private Set<String> borrowedBooks = new HashSet<>();
    private Map<String, List<String>> memberBorrowMap = new HashMap<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayAllBooks() {
        System.out.println("Available Books:");
        for (Book book : books) {
            System.out.println("- " + book);
        }
    }

    public void borrowBook(String memberId, String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                borrowedBooks.add(title);
                memberBorrowMap.putIfAbsent(memberId, new ArrayList<>());
                memberBorrowMap.get(memberId).add(title);
                System.out.println(memberId + " borrowed: " + title);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void displayBorrowedBooks() {
        System.out.println("\nBorrowed Books:");
        for (String book : borrowedBooks) {
            System.out.println("- " + book);
        }
    }

    
    public void displayMemberBorrows(Map<String, ? extends List<String>> map) {
        System.out.println("\nBorrowed Books by Members:");
        for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
            System.out.println("Member " + entry.getKey() + " borrowed: " + entry.getValue());
        }
    }

    
    public Map<String, List<String>> getMemberBorrowMap() {
        return memberBorrowMap;
    }
}
