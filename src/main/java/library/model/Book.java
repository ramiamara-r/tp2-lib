package library.model;
import java.util.*;
public class Book {
    private final String isbn; private final String title; private final int year;
    private final List<Author> authors = new ArrayList<>();
    private final List<Copy> copies = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    public Book(String isbn, String title, int year, Author firstAuthor) {
        this.isbn=Objects.requireNonNull(isbn,"isbn"); this.title=Objects.requireNonNull(title,"title");
        if (isbn.isBlank() || title.isBlank()) throw new IllegalArgumentException("ISBN and title are required");
        if (year <= 0) throw new IllegalArgumentException("Year must be positive");
        addAuthor(Objects.requireNonNull(firstAuthor,"A book must have at least one author")); this.year=year;
    }
    public String getIsbn(){return isbn;} public String getTitle(){return title;} public int getYear(){return year;}
    public List<Author> getAuthors(){return Collections.unmodifiableList(authors);}
    public List<Copy> getCopies(){return Collections.unmodifiableList(copies);}
    public List<Reservation> getReservations(){return Collections.unmodifiableList(reservations);}
    public void addAuthor(Author author){Objects.requireNonNull(author,"author"); if(!authors.contains(author)){authors.add(author);author.addBook(this);}}
    void addCopy(Copy copy){if(!copies.contains(copy)) copies.add(copy);}
    void addReservation(Reservation reservation){if(!reservations.contains(reservation)){reservations.add(reservation);reservations.sort(Comparator.comparing(Reservation::getDate));}}
    public int availableCopies(){return (int)copies.stream().filter(Copy::isAvailable).count();}
    public Reservation firstReservation(){return reservations.isEmpty()?null:reservations.get(0);}
}
