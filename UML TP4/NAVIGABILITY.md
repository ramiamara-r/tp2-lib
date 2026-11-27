# Part B – Navigability decisions

| Association | Direction(s) | Needed by |
|---|---|---|
| Member–Loan | Bidirectional | `Member.getLoans()` / active-loan limit; each `Loan` knows its borrower. |
| Loan–Copy | Bidirectional | `Copy.getCurrentLoan()` and loan history; each `Loan` knows which copy it concerns. |
| Member–Reservation | Bidirectional | A member can list their reservations; each reservation identifies its member. |
| Reservation–Book | Bidirectional | `Book.firstReservation()` and ordered reservation list; each reservation identifies its book. |
| Book–Copy | Bidirectional | `Book.availableCopies()` and copy collection; each copy needs its owning book. |
| Book–Author | Bidirectional | `Book.getAuthors()` / `Book.addAuthor()` and `Author.getBooks()`. |

All associations are bidirectional because the specified use cases need navigation from both ends or the implementation must keep both ends consistent. In Java, both object references/collections are updated together by the owning methods/constructors.

## Operations selected
- `Member`: `maxLoans()`, `canBorrow()`, `borrow(Copy, LocalDate)`, `reserve(Book, LocalDate)`.
- `Copy`: `isAvailable()`, `getCurrentLoan()`, `markLost()`.
- `Loan`: `close(LocalDate)`, `isLate(LocalDate)`, `isClosed()`.
- `Book`: `addAuthor(Author)`, `availableCopies()`, `firstReservation()`.
- `StudentMember` / `TeacherMember`: `maxLoans()` (5 / 10).
