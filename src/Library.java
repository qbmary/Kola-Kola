import java.util.ArrayList;
import java.util.Arrays;

public class Library {
    // чет еще добавлено круто
    String name;
    ArrayList<Book> books = new ArrayList<Book>() {};
    public Library(String name, Book[] books) {
        this.name = name;
        for (Book book: books) {
            this.books.add(book);
        }
    }
    public String toString() {
        String s = name + "\n";
        for (int i = 0; i < books.size(); i++) {
            s += books.get(i).toString() + "\n";
        }
        return (s);
    }
    public void AddBook(Book book) {
        books.add(book);
    }
}
// 