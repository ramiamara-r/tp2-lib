package library.model;
import java.time.LocalDate; import java.util.*;
public abstract class Member {
    private final String memberNumber,name,email;
    private final List<Loan> loans=new ArrayList<>(); private final List<Reservation> reservations=new ArrayList<>();
    protected Member(String memberNumber,String name,String email){this.memberNumber=Objects.requireNonNull(memberNumber);this.name=Objects.requireNonNull(name);this.email=Objects.requireNonNull(email);if(memberNumber.isBlank()||name.isBlank()||email.isBlank())throw new IllegalArgumentException("Member details are required");}
    public String getMemberNumber(){return memberNumber;} public String getName(){return name;} public String getEmail(){return email;}
    public abstract int maxLoans();
    public boolean canBorrow(){return activeLoanCount()<maxLoans();}
    private long activeLoanCount(){return loans.stream().filter(l->!l.isClosed()).count();}
    public List<Loan> getLoans(){return Collections.unmodifiableList(loans);} public List<Reservation> getReservations(){return Collections.unmodifiableList(reservations);}
    public Loan borrow(Copy copy,LocalDate startDate){Objects.requireNonNull(copy);Objects.requireNonNull(startDate);if(!canBorrow())throw new IllegalStateException("Maximum number of active loans reached");if(!copy.isAvailable())throw new IllegalStateException("Copy is not available");return new Loan(this,copy,startDate);}
    void addLoan(Loan loan){loans.add(loan);}
    public Reservation reserve(Book book,LocalDate date){return new Reservation(this,Objects.requireNonNull(book),Objects.requireNonNull(date));}
    void addReservation(Reservation reservation){if(!reservations.contains(reservation))reservations.add(reservation);}
}
