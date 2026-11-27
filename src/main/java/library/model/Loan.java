package library.model;
import java.time.LocalDate; import java.util.Objects;
public class Loan {
 private final Member member; private final Copy copy; private final LocalDate loanDate,dueDate; private LocalDate returnDate;
 // Package-private: loans are created through Member.borrow(), not by clients of the model.
 Loan(Member member,Copy copy,LocalDate loanDate){this.member=Objects.requireNonNull(member);this.copy=Objects.requireNonNull(copy);this.loanDate=Objects.requireNonNull(loanDate);this.dueDate=loanDate.plusDays(14);copy.markBorrowed();member.addLoan(this);copy.addLoan(this);}
 public Member getMember(){return member;} public Copy getCopy(){return copy;} public LocalDate getLoanDate(){return loanDate;} public LocalDate getDueDate(){return dueDate;} public LocalDate getReturnDate(){return returnDate;}
 public boolean isClosed(){return returnDate!=null;}
 public void close(LocalDate date){Objects.requireNonNull(date);if(isClosed())throw new IllegalStateException("Loan is already closed");if(date.isBefore(loanDate))throw new IllegalArgumentException("Return date cannot precede loan date");returnDate=date;copy.markAvailable();}
 public boolean isLate(LocalDate today){return !isClosed() && Objects.requireNonNull(today).isAfter(dueDate);}
}
