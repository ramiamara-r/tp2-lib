package library.model;
import java.util.*;
public class Author {
    private final String name;
    private final List<Book> books = new ArrayList<>();
    public Author(String name) { this.name = Objects.requireNonNull(name, "name"); if (name.isBlank()) throw new IllegalArgumentException("Author name cannot be blank"); }
    public String getName() { return name; }
    public List<Book> getBooks() { return Collections.unmodifiableList(books); }
    // Package visibility: Book is responsible for maintaining both ends.
    void addBook(Book book) { if (!books.contains(book)) books.add(book); }
}
